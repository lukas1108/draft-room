package raf.draft.dsw.view.painters;

import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.gui.swing.RoomView;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class BathPainter extends ElementPainter{

    public BathPainter(RoomElement element) {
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

        // Crtanje pozadine kade
        g.setColor(getBaseColor());
        g.fillRect(x, y, width, height);

        // Za ovalni oblik unutar kade, kao voda
        g.setColor(new Color(135, 206, 250));
        // Menjanje dimenzija da bi elipsa bila vertikalna
        int ovalWidth = (int) (width * 0.6); // Smanjena širina
        int ovalHeight = (int) (height * 0.8); // Povećana visina
        int ovalX = x + (width - ovalWidth) / 2;
        int ovalY = y + (height - ovalHeight) / 2;
        g.fillOval(ovalX, ovalY, ovalWidth, ovalHeight);

        // Crtanje okvira kade
        g.setColor(Color.BLACK);
        g.drawRect(x, y, width, height);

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
        // TODO: Implementirati po potrebi
    }
}
