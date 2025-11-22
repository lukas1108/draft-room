package raf.draft.dsw.view.tree.model;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class DraftTreeFactory {
    private Set<String> usedNames = new HashSet<>();

    public DraftNode createNode(DraftNode parent, String nodeType) {
        if (!(parent instanceof DraftNodeComposite)) {
            return null;
        }

        Random random = new Random();
        String name = null;

        // Generišemo jedinstveno ime
        switch (nodeType) {
            case "Project":
                name = generateUniqueName("Project", random);
                return new Project(parent, name);
            case "Building":
                name = generateUniqueName("Building", random);
                return new Building(parent, name);
            case "Room":
                name = generateUniqueName("Room", random);
                return new Room(parent, name);
            default:
                return null;
        }
    }

    public String generateUniqueName(String prefix, Random random) {
        String name;
        do {
            name = prefix + random.nextInt(100);
        } while (usedNames.contains(name)); // Proveravamo da li ime već postoji

        usedNames.add(name);
        return name;
    }
}