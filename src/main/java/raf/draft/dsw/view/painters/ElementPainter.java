package raf.draft.dsw.view.painters;

import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.gui.swing.RoomView;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;

public abstract class ElementPainter {

    private RoomElement element;
    private Color baseColor;
    public static final double CM_TO_PIXEL = 37.8;
    boolean painted; // da li je painter vec nacrtao nesto? koristi se da korisnik ne bi spamovao isti element

    public ElementPainter(RoomElement element) {
        this.element = element;
        this.painted = false;
        this.baseColor = Color.WHITE;
    }

    public static int cmToPixels(double cm) {
        return (int) (cm * CM_TO_PIXEL);
    }

    public static Dimension getScaledDimensions(double originalWidth, double originalHeight, int panelWidth, int panelHeight) {
        int roomWidthPixels = cmToPixels(originalWidth);
        int roomHeightPixels = cmToPixels(originalHeight);

        double scale = Math.min((double) panelWidth / roomWidthPixels, (double) panelHeight / roomHeightPixels);

        int scaledWidth = (int) (roomWidthPixels * scale);
        int scaledHeight = (int) (roomHeightPixels * scale);

        return new Dimension(scaledWidth, scaledHeight);
    }

    public static int scaleValue(double value, double scale) {
        return (int) (value * CM_TO_PIXEL * scale);
    }

    public void setElement(RoomElement element) {
        this.element = element;
    }

    public RoomElement getElement() {
        return element;
    }

    public boolean isPainted() {
        return painted;
    }

    public void setPainted(boolean painted) {
        this.painted = painted;
    }

    public abstract void paint(Graphics2D g);

    public void rotate(Graphics2D g) {
        RoomElement element = getElement();
        if (element == null || !element.isSelected()) { // Crtanje samo selektovanih elemenata
            return;
        }

        AffineTransform originalTransform = g.getTransform();

        int centerX = element.getPosition().x + element.getSize().width / 2;
        int centerY = element.getPosition().y + element.getSize().height / 2;

        g.rotate(Math.toRadians(element.getRotateRatio() * 90), centerX, centerY);

        paint(g);

        g.setTransform(originalTransform);
    }

    public void scale(Graphics2D g) {
    }

    public void setBaseColor(Color baseColor) {
        this.baseColor = baseColor;
    }

    public Color getBaseColor() {
        return baseColor;
    }
}