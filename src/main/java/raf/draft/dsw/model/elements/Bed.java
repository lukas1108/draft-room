package raf.draft.dsw.model.elements;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.prototype.Prototype;
import raf.draft.dsw.model.structures.Room;

import java.awt.*;

public class Bed extends RoomElement implements Prototype{


    public Bed(DraftNode parent, String name, Point position, Dimension size, int rotateRatio) {
        super(parent, name, position, size, rotateRatio);
    }

    @Override
    public Bed clone() {
        return new Bed(this.getParent(), this.getName(), new Point(this.getPosition()), new Dimension(super.getSize()), this.getRotateRatio());
    }
}
