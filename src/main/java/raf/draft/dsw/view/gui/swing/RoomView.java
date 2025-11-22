package raf.draft.dsw.view.gui.swing;

import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.view.painters.ElementPainter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.util.List;
import java.util.ArrayList;

public class RoomView extends JPanel implements ISubscriber {
    private Room room; // soba za koju je vezan
    private String buildingName; // u kom buildingu se nalazi
    private RoomViewListener roomListener; // svaki room imace svoj room listener koji ce slusati promene na njemu
    private int x; // pozicija X sobe
    private int y; // pozicija Y sobe
    private Dimension dimensions; // dimenzije sobe
    public static final double CM_TO_PIXEL = 37.7952755906; // za konvertovanje
    private boolean isScaled = false; // flag - da li je soba vec skalirana
    private boolean drawn = false; // flag - da li je soba nacrtana
    private Point dragStart; // za select
    private Rectangle selectionRectangle; // za select
    private List<ElementPainter> painters; // lista paintera
    private List<RoomElement> selectedElements; // lista selektovanih itema
    private List<RoomElement> clipboard; // lista kopiranih itema
    private AffineTransform affineTransform; // matrica transformacije
    private double currentScale = 1.0;
    private Color baseColor;

    public RoomView(Room room, AffineTransform affineTransform) {
        this.buildingName = room.getParent().getName();
        this.room = room;
        this.affineTransform = affineTransform;
        setLayout(new BorderLayout());

        painters = new ArrayList<>();
        selectedElements = new ArrayList<>();
        clipboard = new ArrayList<>();
        baseColor = new Color(207, 216, 221);

        // dodavanje listenera:
        this.roomListener = new RoomViewListener(this);
        this.addMouseListener(this.roomListener);
        this.addMouseMotionListener(this.roomListener);
        this.addMouseWheelListener(this.roomListener);

        room.addSubscriber(this);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.transform(affineTransform);

        if(!isDrawn()){
            return;
        }

        // crtanje pravougaonika za sobu
        g2d.setColor(baseColor);
        g2d.fillRect(x, y, dimensions.width, dimensions.height);
        g2d.setColor(Color.BLACK);
        g2d.drawRect(x, y, dimensions.width, dimensions.height);
        g2d.drawString((int) room.getWidthCm() + "cm  x " + (int) room.getHeightCm() + "cm", x + 10, y + 20);

        // crtanje pomocu svih paintera
        for (ElementPainter painter : this.getPainters()) {
            painter.paint(g2d);
        }

        // crtanje okvira za sve selektovane elemente
        for (RoomElement element : selectedElements) {
            int width = element.getSize().width;
            int height = element.getSize().height;
            int elementX = element.getPosition().x;
            int elementY = element.getPosition().y;

            g2d.setColor(new Color(51, 153, 255));
            g2d.setStroke(new BasicStroke(2));
            g2d.drawRect(elementX, elementY, width, height);
            g2d.setStroke(new BasicStroke(1));
        }

        // crtanje prevucenog prozirnog pravougaonika kad se povuce mis
        if (selectionRectangle != null) {
            g2d.setColor(new Color(51, 153, 255, 50));
            g2d.fill(selectionRectangle);
            g2d.setColor(new Color(51, 153, 255));
            g2d.setStroke(new BasicStroke(2));
            g2d.draw(selectionRectangle);
            g2d.setStroke(new BasicStroke(1));
        }
    }

    public Point translateMouseToScene(Point mousePoint) {
        try {
            Point2D transformedPoint = affineTransform.inverseTransform(mousePoint, null);
            return new Point((int) transformedPoint.getX(), (int) transformedPoint.getY());
        } catch (Exception ex) {
            ex.printStackTrace();
            return mousePoint; // Ako transformacija ne uspe, koristi originalnu tačku
        }
    }

    public void updateTransform(double scaleFactor, Point focusPoint) {
        try {
            // Transformacija fokusa u scene koordinate pre zumiranja
            Point2D focusInScene = affineTransform.inverseTransform(focusPoint, null);

            // ogranicavanje zooma
            double skala = currentScale * scaleFactor;
            if(skala<0.2 || skala>5){
                return;
            }
            currentScale = currentScale * scaleFactor;

            // Ažuriranje skaliranja i translacije
            affineTransform.translate(focusInScene.getX(), focusInScene.getY());
            affineTransform.scale(scaleFactor, scaleFactor);
            affineTransform.translate(-focusInScene.getX(), -focusInScene.getY());

            repaint(); // Ponovno iscrtavanje panela
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public Point getTransformedPosition(Point originalPosition) {
        Point transformedPosition = new Point();
        affineTransform.transform(originalPosition, transformedPosition);
        return transformedPosition;
    }

    public Dimension getScaledDimensions() {
        if (!isScaled) { // ako dimenzije nisu skalirane, zove metodu
            isScaled = true;
            return ElementPainter.getScaledDimensions(room.getWidthCm(), room.getHeightCm(), getWidth(), getHeight());
        } else {
            /// ako jesu - samo ce vratiti dimenzije bez skaliranja
            return new Dimension((int) room.getWidthCm(), (int) room.getHeightCm());
        }
    }

    public double getRoomScale() {
        // skaliranje sobe
        int roomWidthPixels = ElementPainter.cmToPixels(room.getWidthCm());
        int roomHeightPixels = ElementPainter.cmToPixels(room.getHeightCm());

        int panelWidth = getWidth();
        int panelHeight = getHeight();

        double scale = Math.min((double) panelWidth / roomWidthPixels, (double) panelHeight / roomHeightPixels);

        // Ako je skaliranje veće od 1, smanjiti ga na 1 kako bi se sprečilo prekomerno uvećanje
        if (scale > 1) {
            scale = 1;
        }

        return scale;
    }

    public void addPainter(ElementPainter painter) {
        if (painter.getElement() != null) {
            painters.add(painter);
            repaint();
        }
    }

    public void removePainter(RoomElement element){
        painters.removeIf(p -> p.getElement() == element);
    }

    public List<ElementPainter> getPainters() {
        return painters;
    }


    public void snapToEdge(RoomElement element) {
        // Pozicija i veličina elementa
        Point position = element.getPosition();
        Dimension size = element.getSize();

        // Dimenzije sobe
        int roomLeft = x;
        int roomTop = y;
        int roomRight = x + dimensions.width;
        int roomBottom = y + dimensions.height;

        // Proveri lepljenje uz leve i desne ivice
        if (Math.abs(position.x - roomLeft) < 10) {
            position.x = roomLeft; // Leva ivica
        } else if (Math.abs((position.x + size.width) - roomRight) < 10) {
            position.x = roomRight - size.width; // Desna ivica
        }

        // Proveri lepljenje uz gornje i donje ivice
        if (Math.abs(position.y - roomTop) < 10) {
            position.y = roomTop; // Gornja ivica
        } else if (Math.abs((position.y + size.height) - roomBottom) < 10) {
            position.y = roomBottom - size.height; // Donja ivica
        }

        // Postavljanje ažurirane pozicije
        element.setPosition(position);
    }

    @Override
    public void update(Object data) {

        // ovo sluzi za updatovanje imena taba
        if (data instanceof String) {
            if (!data.toString().equals(room.getName())) {
                return; // Ako podaci nisu promena imena, prekini izvršavanje
            }
            JTabbedPane pane = MainFrame.getInstance().getProjectView().getTabbedPane();
            if (pane != null) {
                int index = pane.indexOfComponent(this);
                if (index != -1) {
                    pane.setTitleAt(index, data.toString());
                }
            }
        }
    }

    public Room getRoom() {
        return room;
    }

    public Point getDragStart() {
        return dragStart;
    }

    public void setDragStart(Point dragStart) {
        this.dragStart = dragStart;
    }

    public Rectangle getSelectionRectangle() {
        return selectionRectangle;
    }

    public void setSelectionRectangle(Rectangle selectionRectangle) {
        this.selectionRectangle = selectionRectangle;
    }

    public List<RoomElement> getSelectedElements() {
        return selectedElements;
    }

    public void setSelectedElements(List<RoomElement> selectedElements) {
        this.selectedElements = selectedElements;
        repaint();
    }
    public void clearSelectedElements(){
        this.selectedElements.clear();
    }
    public Dimension getDimensions() {
        return dimensions;
    }

    public int getXcoord() {
        return x;
    }

    public int getYcoord() {
        return y;
    }

    public List<RoomElement> getClipboard() {
        return clipboard;
    }

    public void clearClipboard() {
        this.clipboard.clear();
    }

    public void setClipboard(List<RoomElement> clipboard) {
        this.clipboard = clipboard;
    }

    public void setXcoord(int x) {
        this.x = x;
    }

    public void setYcoord(int y) {
        this.y = y;
    }

    public AffineTransform getAffineTransform() {
        return affineTransform;
    }

    public void setTransform(AffineTransform transform) {
        this.affineTransform = transform;
    }

    public void setDimensions(Dimension dimensions) {
        this.dimensions = dimensions;
    }

    public boolean isDrawn() {
        return drawn;
    }

    public void setDrawn(boolean drawn) {
        this.drawn = drawn;
    }

    public Color getBaseColor() {
        return baseColor;
    }

    public void setBaseColor(Color baseColor) {
        this.baseColor = baseColor;
    }
}
