package raf.draft.dsw.view.painters;

import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.gui.swing.RoomView;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class TablePainter extends ElementPainter {

    public TablePainter(RoomElement element) {
        super(element);
        setBaseColor(new Color(139, 69, 19));
    }

    @Override
    public void paint(Graphics2D g) {
        RoomElement element = getElement();
        if (element == null) {
            System.out.println("Greška: Element nije postavljen.");
            return;
        }

        RoomView roomView = MainFrame.getInstance().getTabManager().getSelectedTab();
        if (roomView == null) {
            return;
        }

        // Sačuvaj originalni transform
        AffineTransform originalTransform = g.getTransform();

        // Uzimanje centra elementa za pivot rotaciju
        int centerX = element.getPosition().x + element.getSize().width / 2;
        int centerY = element.getPosition().y + element.getSize().height / 2;

        // Primeni rotaciju na osnovu rotateRatio
        g.rotate(Math.toRadians(element.getRotateRatio() * 90), centerX, centerY);

        // uzimanje pozicija i dimenzija
        Point position = element.getPosition();
        int width = element.getSize().width;
        int height = element.getSize().height;
        int x = position.x;
        int y = position.y;

        // prilagodjavanje pozicije
        if (element.getRotateRatio() == 1 || element.getRotateRatio() == 3) { // 90° ili 270°
            // Zamenjujemo širinu i visinu
            width = element.getSize().height;
            height = element.getSize().width;
            // preracunavanje pozicije
            x = centerX - width / 2;
            y = centerY - height / 2;
        }

        // Crtanje stola
        g.setColor(getBaseColor()); // Braon boja
        g.fillRect(x, y, width, height);

        // Kontura stola
        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(1));
        g.drawRect(x, y, width, height);

        // Crtanje nogu stola
        drawLegs(g, x, y, width, height);
        g.setTransform(originalTransform);

    }

    private void drawLegs(Graphics2D g, int x, int y, int width, int height) {
        int legRadius = 4;
        int legDiameter = legRadius * 2;
        int legOffset = 10;

        g.fillOval(x + legOffset - legRadius, y + legOffset - legRadius, legDiameter, legDiameter); // Gornja leva
        g.fillOval(x + width - legOffset - legRadius, y + legOffset - legRadius, legDiameter, legDiameter); // Gornja desna
        g.fillOval(x + legOffset - legRadius, y + height - legOffset - legRadius, legDiameter, legDiameter); // Donja leva
        g.fillOval(x + width - legOffset - legRadius, y + height - legOffset - legRadius, legDiameter, legDiameter); // Donja desna
    }

    @Override
    public void rotate(Graphics2D g) {
        RoomElement element = getElement();
        if (element == null) {
            return;
        }

        // Uzimanje centra elementa za pivot rotaciju
        int centerX = element.getPosition().x + element.getSize().width / 2;
        int centerY = element.getPosition().y + element.getSize().height / 2;

        // Primenjuje rotaciju na osnovu rotateRatio
        g.rotate(Math.toRadians(element.getRotateRatio() * 90), centerX, centerY);
    }

    @Override
    public void scale(Graphics2D g) {
        // Implementirati skaliranje po potrebi
    }

    /*@Override
    public boolean elementAt(Point point) {
        RoomView roomView = MainFrame.getInstance().getTabManager().getSelectedTab();
        if (roomView == null) {
            return false;
        }
        Rectangle bounds = getBoundsInPixels(roomView);
        return bounds.contains(point);
    }*/


}
