package raf.draft.dsw.view.painters;

import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.gui.swing.RoomView;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class ClosetPainter extends ElementPainter {

    public ClosetPainter(RoomElement element) {
        super(element);
        setBaseColor(new Color(160, 82, 45));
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

        // Crtanje pozadine ormana
        g.setColor(getBaseColor()); // Boja ormana
        g.fillRect(x, y, width, height);

        // Outline
        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(1));
        g.drawRect(x, y, width, height);

        // Linija u sredini
        int midX = x + width / 2;
        g.drawLine(midX, y, midX, y + height);

        // Kvake
        int handleRadius = 3;
        int handleOffset = 10;
        int handleY = y + height / 2;

        int leftHandleX = midX - handleOffset - handleRadius; // Leva kvaka
        int rightHandleX = midX + handleOffset - handleRadius; // Desna kvaka

        g.fillOval(leftHandleX, handleY - handleRadius, handleRadius * 2, handleRadius * 2);
        g.fillOval(rightHandleX, handleY - handleRadius, handleRadius * 2, handleRadius * 2);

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
        // Implementacija za skaliranje, ako je potrebno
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
