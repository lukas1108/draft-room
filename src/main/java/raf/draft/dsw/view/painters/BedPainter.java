package raf.draft.dsw.view.painters;

import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.gui.swing.RoomView;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class BedPainter extends ElementPainter {
    public BedPainter(RoomElement element) {
        super(element);
        setBaseColor(new Color(139, 0, 0));
    }

    @Override
    public void paint(Graphics2D g) {
        // uzima element koji se nalazi u painteru
        RoomElement element = getElement();
        RoomView roomView = MainFrame.getInstance().getTabManager().getSelectedTab();
        if (roomView == null || element == null) {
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

        // crtanje kreveta (crveni deo)
        g.setColor(getBaseColor());
        g.fillRect(x, y, width, height);

        // crtanje jastuka (beli deo)
        int pillowHeight = height / 4; // četvrtina kreveta
        g.setColor(Color.WHITE);
        g.fillRect(x, y, width, pillowHeight);

        // borderi
        g.setColor(Color.BLACK);
        g.drawRect(x, y, width, height);
        g.drawRect(x, y, width, pillowHeight);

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