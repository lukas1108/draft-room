package raf.draft.dsw.view.painters;

import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.gui.swing.RoomView;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class SinkPainter extends ElementPainter {

    public SinkPainter(RoomElement element) {
        super(element);
        setBaseColor(Color.WHITE);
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
        int centerXr = element.getPosition().x + element.getSize().width / 2;
        int centerYr = element.getPosition().y + element.getSize().height / 2;

        // Primeni rotaciju na osnovu rotateRatio
        g.rotate(Math.toRadians(element.getRotateRatio() * 90), centerXr, centerYr);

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
            x = centerXr - width / 2;
            y = centerYr - height / 2;
        }

        // Crtanje lavaboa kao obrnuti trougao
        int centerX = x + width / 2;
        int baseY = y + height;
        int[] xPoints = {x, centerX, x + width};
        int[] yPoints = {y, baseY, y};

        // Crtanje lavaboa
        g.setColor(getBaseColor());
        g.fillPolygon(xPoints, yPoints, 3);

        // Crni outline za trougao
        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(1));
        g.drawPolygon(xPoints, yPoints, 3);

        // Crtanje tačke u sredini
        int dotRadius = 3;
        g.fillOval(centerX - dotRadius, y + height / 2 - dotRadius, dotRadius * 2, dotRadius * 2);

        g.setTransform(originalTransform);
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
    public boolean elementAt(Point point){
        RoomView roomView = MainFrame.getInstance().getTabManager().getSelectedTab();
        if (roomView == null) {
            return false;
        }
        Rectangle bounds = getBoundsInPixels(roomView);
        return bounds.contains(point);
    }*/
}
