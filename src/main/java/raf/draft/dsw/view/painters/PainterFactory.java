package raf.draft.dsw.view.painters;

import raf.draft.dsw.model.elements.*;

public class PainterFactory {

    public ElementPainter createPainter(RoomElement element) {
        // Use instanceof to check the specific type of RoomElement
        if (element instanceof Bath) {
            return new BathPainter(element);
        } else if (element instanceof Bed) {
            return new BedPainter(element);
        } else if (element instanceof Boiler) {
            return new BoilerPainter(element);
        } else if (element instanceof Closet) {
            return new ClosetPainter(element);
        } else if (element instanceof Door) {
            return new DoorPainter(element);
        } else if (element instanceof Sink) {
            return new SinkPainter(element);
        } else if (element instanceof Table) {
            return new TablePainter(element);
        } else if (element instanceof Toilet) {
            return new ToiletPainter(element);
        } else if (element instanceof WashingMachine) {
            return new WashingMachinePainter(element);
        } else {
            throw new IllegalArgumentException("Unknown element type: " + element.getClass().getName());
        }
    }
}