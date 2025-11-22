package raf.draft.dsw.view.painters;

import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.gui.swing.RoomView;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class ToiletPainter extends ElementPainter{

    public ToiletPainter(RoomElement element) {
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

        int rectY = y + height/5;

        g.setColor(getBaseColor());
        g.fillRect(x, y, width, height/5);
        g.fillArc(x, rectY-height, width, height*2-height/5, 180, 180);

        g.setColor(new Color(135, 206, 250));
        g.fillArc(x+width/5, y-height/5, 3*width/5, height, 180, 180);

        g.setColor(Color.BLACK);
        g.drawArc(x, rectY-height, width, height*2-height/5, 180, 180);
        g.drawArc(x+width/5, y-height/5, 3*width/5, height, 180, 180);
        g.drawLine(x+width/5, y-height/5 + height/2, x+width-width/5, y-height/5 + height/2);
        g.drawRect(x, y, width, height/5);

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

    }

}
