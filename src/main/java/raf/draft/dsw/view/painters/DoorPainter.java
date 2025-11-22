package raf.draft.dsw.view.painters;

import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.gui.swing.RoomView;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class DoorPainter extends ElementPainter {

    public DoorPainter(RoomElement element) {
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
        int x = position.x - width/2;
        int y = position.y;

        // prilagodjavanje pozicije
        if (element.getRotateRatio() == 1 || element.getRotateRatio() == 3) { // 90° ili 270°
            // Zamenjujemo širinu i visinu
            width = element.getSize().height;
            height = element.getSize().width;
            // preracunavanje pozicije
            x = centerX - width;
            y = centerY - height / 2;
        }

        g.setColor(getBaseColor()); // Smeđa boja za vrata
        g.fillRect(x + width / 2 - width / 20, y, width / 10, height); // Pravougaonik sa širinom width / 10

        // Crtanje luka za otvaranje vrata
        int arcX = x + width/2;  // X koordinata centra luka
        int arcY = y + height;  // Y koordinata centra luka
        drawArc(g, arcX, arcY, height, 0, 90);

        g.setTransform(originalTransform);
    }

    //pomocna metoda za crtanje luka od vrata
    private void drawArc(Graphics2D g, int centerX, int centerY, int radius, int startAngle, int arcAngle) {
        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(1));
        g.drawArc(centerX - radius, centerY - radius, radius * 2, radius * 2, startAngle, arcAngle);
    }

    @Override
    public void rotate(Graphics2D g) {
        RoomElement element = getElement();
        if (element == null) {
            return;
        }

        // Uzimanje centra elementa za pivot rotaciju
        int centerX = element.getPosition().x;
        int centerY = element.getPosition().y + element.getSize().height / 2;

        // Primenjuje rotaciju na osnovu rotateRatio
        g.rotate(Math.toRadians(element.getRotateRatio() * 90), centerX, centerY);
    }

    @Override
    public void scale(Graphics2D g) {
        // TODO: Implementirati po potrebi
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