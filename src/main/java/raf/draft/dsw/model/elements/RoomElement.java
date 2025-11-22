package raf.draft.dsw.model.elements;

import java.awt.*;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.prototype.Prototype;

public abstract class RoomElement extends DraftNode implements Prototype {
    private Point position;
    private Dimension size;
    private int rotateRatio;
    private boolean selected;

    public RoomElement(DraftNode parent, String name, Point position, Dimension size, int rotateRatio) {
        super(parent, name);
        this.position = position;
        this.size = size;
        this.rotateRatio = rotateRatio;
        this.selected = false;
    }

    public Point getPosition() {
        return position;
    }

    public void setPosition(Point position) {
        this.position = position;
    }

    public Dimension getSize() {
        return size;
    }

    public void setSize(Dimension size) {
        this.size = size;
    }

    public int getRotateRatio() {
        return rotateRatio;
    }

    public void setRotateRatio(int rotateRatio) {
        this.rotateRatio = rotateRatio;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    public abstract RoomElement clone();
}
