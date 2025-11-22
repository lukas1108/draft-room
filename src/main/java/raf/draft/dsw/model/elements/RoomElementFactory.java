package raf.draft.dsw.model.elements;

import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.view.gui.swing.RoomView;

import java.awt.*;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class RoomElementFactory {
    private static final Set<String> usedNames = new HashSet<>();

    public RoomElement createElement(Room room, Point position, Dimension dimension, ElementType type, RoomView roomView) {
        Random random = new Random();
        String baseName = type.name();
        String name;

        do {
            name = baseName + random.nextInt(100);
        } while (!usedNames.add(name));

        // Kreiraj element sa jedinstvenim imenom
        return switch (type) {
            case Bed -> new Bed(room, name, position, dimension, 0);
            case Bath -> new Bath(room, name, position, dimension, 0);
            case Boiler -> new Boiler(room, name, position, dimension, 0);
            case Closet -> new Closet(room, name, position, dimension, 0);
            case Door -> new Door(room, name, position, dimension, 0);
            case Sink -> new Sink(room, name, position, dimension, 0);
            case Table -> new Table(room, name, position, dimension, 0);
            case Toilet -> new Toilet(room, name, position, dimension, 0);
            case WashingMachine -> new WashingMachine(room, name, position, dimension, 0);
        };
    }

}