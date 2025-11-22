package raf.draft.dsw.model.elements;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.prototype.Prototype;

import java.awt.*;

public class Door extends RoomElement implements Prototype {

    public Door(DraftNode parent, String name, Point position, Dimension size, int rotateRatio) {
        super(parent, name, position, size,  rotateRatio);
    }

    public Door clone() {
        return new Door(this.getParent(), this.getName(), new Point(this.getPosition()), new Dimension(super.getSize()), this.getRotateRatio());
    }
}
