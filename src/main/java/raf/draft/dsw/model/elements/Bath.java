package raf.draft.dsw.model.elements;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.prototype.Prototype;

import java.awt.*;

public class Bath extends RoomElement implements Prototype {


    public Bath(DraftNode parent, String name, Point position, Dimension size, int rotateRatio) {
        super(parent, name, position, size, rotateRatio);
    }

    public Bath clone() {
        return new Bath(this.getParent(), this.getName(), new Point(this.getPosition()), new Dimension(super.getSize()), this.getRotateRatio());
    }

}
