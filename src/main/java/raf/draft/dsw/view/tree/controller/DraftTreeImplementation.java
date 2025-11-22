package raf.draft.dsw.view.tree.controller;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.view.userdialog.UserDialog;
import raf.draft.dsw.view.tree.model.DraftTreeFactory;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.tree.model.DraftTreeItem;
import raf.draft.dsw.view.tree.model.DraftTreePublisher;
import raf.draft.dsw.view.tree.view.DraftTreeView;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.ProjectExplorer;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;
import java.util.Random;

public class DraftTreeImplementation implements DraftTree {
    // implementacija logike za generisanje i ažuriranje stabla
    private DraftTreeView treeView;
    private DefaultTreeModel treeModel;
    private DraftTreeSelectionListener selectionListener;
    private MainFrame mainFrame;
    private DraftTreeFactory factory;
    private DraftTreePublisher publisher;

    public DraftTreeImplementation(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        this.factory = ApplicationFramework.getInstance().getDraftExplorerImplementation().getFactory();
        this.publisher = new DraftTreePublisher();
    }

    @Override
    public DraftTreeView generateTree(ProjectExplorer projectExplorer) {
        DraftTreeItem root = new DraftTreeItem(projectExplorer); // kreira korenski čvor za stablo
        treeModel = new DefaultTreeModel(root);                  // kreira model stabla sa korenskim čvorom
        treeView = new DraftTreeView(treeModel);                 // kreira prikaz stabla koristeći model

        // podešavanje listenera:
        selectionListener = new DraftTreeSelectionListener(mainFrame, mainFrame.getTabManager());
        treeView.addTreeSelectionListener(selectionListener); // za selection evente
        treeView.addMouseListener(selectionListener);         // za mouse evente
        return treeView;
    }


    @Override
    public void addChild(DraftTreeItem parent) {
        if (!(parent.getDraftNode() instanceof DraftNodeComposite)) {
            return;
        }

        String selectedType = chooseNodeType(parent.getDraftNode());
        if (selectedType == null) return;

        try {
            DraftNodeComposite parentNode = (DraftNodeComposite) parent.getDraftNode();
            DraftTreeItem childItem = null;

            DraftNode child = factory.createNode(parentNode, selectedType);
            if (child != null) {
                childItem = new DraftTreeItem(child);
                parent.add(childItem);
                parentNode.addChild(child);
                if(!(publisher.getSubscribers().contains(MainFrame.getInstance().getProjectView()))){
                    publisher.addSubscriber(MainFrame.getInstance().getProjectView());
                }
                publisher.notifySubscribers(childItem); // Emituj događaj za ažuriranje stabla
            }
            refreshTree();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "An error occurred while adding the node: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    // Provera da li čvor već postoji
    // Provera da li čvor već postoji
    private boolean nodeExists(DraftNode parentNode, String nodeName) {
        if (!(parentNode instanceof DraftNodeComposite)) {
            return false;
        }

        for (DraftNode child : ((DraftNodeComposite) parentNode).getChildren()) {
            if (child.getName().equals(nodeName)) {
                return true;
            }
        }
        return false;
    }

    // Odabir tipa čvora (Project, Building, Room)
    private String chooseNodeType(DraftNode parent) {
        String selectedType = null;
        if (parent instanceof ProjectExplorer) { /// ako je project explorer, vratice project
            selectedType = "Project";
        } else if (parent instanceof Building) { /// ako je building, vratice room
            selectedType = "Room";
        } else if (parent instanceof Project) { /// ako je project
            String[] options = {"Building", "Room"};
            int choice = UserDialog.showOptionDialog("Select the type of node to add:", "Add Node", options);
            if (choice >= 0) selectedType = options[choice];
        }
        return selectedType;
    }

    // Kreiranje novog čvora
    private DraftNode createNode(DraftNode parent, String nodeType) {
        if (parent == null || nodeType == null || nodeType.isEmpty()) {
            return null;
        }

        // Generisanje jedinstvenog imena za novi čvor
        String uniqueName = factory.generateUniqueName(nodeType, new Random());

        if (nodeExists(parent, uniqueName)) {// Rekurzivno kreiranje novog imena ako postoji
        }

        return factory.createNode(parent, nodeType); // Kreiranje čvora preko factory-a
    }

    @Override
    public void refreshTree() {
        for (int i = 0; i < treeView.getRowCount(); i++) {
            treeView.expandRow(i);
        }
        SwingUtilities.updateComponentTreeUI(treeView);
    }

    @Override
    public void removeChild(DraftTreeItem child) {
        DraftTreeItem parent = (DraftTreeItem) child.getParent();
        if (parent == null) return;

        ((DraftNodeComposite) parent.getDraftNode()).removeChild(child.getDraftNode());
        parent.remove(child);
        refreshTree();

        if (!publisher.getSubscribers().contains(MainFrame.getInstance().getProjectView())) {
            publisher.addSubscriber(MainFrame.getInstance().getProjectView());
        }

        child.getDraftNode().setToRemove(true);
        publisher.notifySubscribers(child);
    }

    @Override
    public DraftTreeItem getSelectedNode() {
        return (DraftTreeItem) treeView.getLastSelectedPathComponent();
    }

    @Override
    public DraftTreeView getTreeView() {
        return treeView;
    }

    @Override
    public DraftTreeSelectionListener getSelectionListener() {
        return selectionListener;
    }

    @Override
    public DraftTreePublisher getPublisher() {
        return publisher;
    }

    // METODE KOJE SE KORISTE ZA TRAZENJE ROOM-A I UPDATOVANJE ELEMENTA
    @Override
    public void addRoomElementToTree(Room room, RoomElement roomElement) {
        DraftTreeItem roomItem = findTreeItemByRoom(room);

        if (roomItem != null) {
            DraftTreeItem elementItem = new DraftTreeItem(roomElement);
            roomItem.add(elementItem);
            refreshTree();
        } else {
            JOptionPane.showMessageDialog(null, "Room not found in the tree.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    @Override
    public void removeRoomElementFromTree(Room room, RoomElement roomElement) {
        // Pronađi čvor koji predstavlja sobu u stablu
        DraftTreeItem roomItem = findTreeItemByRoom(room);

        if (roomItem != null) {
            // Pronađi čvor koji predstavlja element unutar sobe
            DraftTreeItem elementItem = findChildTreeItemByNode(roomItem, roomElement);

            if (elementItem != null) {
                // Ukloni čvor iz stabla i iz modela
                roomItem.remove(elementItem);
                ((DraftNodeComposite) room).removeChild(roomElement);
                refreshTree(); // Osvježi prikaz stabla
            } else {
                JOptionPane.showMessageDialog(null, "Element not found in the tree.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Room not found in the tree.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public DraftTreeItem findTreeItemByRoom(Room room) {
        return findTreeItemByRoomRecursive(treeView.getModel().getRoot(), room);
    }

    private DraftTreeItem findTreeItemByRoomRecursive(Object node, Room room) {
        if (node instanceof DraftTreeItem) {
            DraftTreeItem treeItem = (DraftTreeItem) node;
            DraftNode draftNode = treeItem.getDraftNode();

            if (draftNode instanceof Room && draftNode.equals(room)) {
                return treeItem;
            }

            if (draftNode instanceof DraftNodeComposite) {
                for (DraftNode child : ((DraftNodeComposite) draftNode).getChildren()) {
                    DraftTreeItem childItem = findChildTreeItemByNode(treeItem, child);
                    DraftTreeItem result = findTreeItemByRoomRecursive(childItem, room);
                    if (result != null) {
                        return result;
                    }
                }
            }
        }
        return null;
    }

    private DraftTreeItem findChildTreeItemByNode(DraftTreeItem parentItem, DraftNode childNode) {
        for (int i = 0; i < parentItem.getChildCount(); i++) {
            DraftTreeItem childItem = (DraftTreeItem) parentItem.getChildAt(i);
            if (childItem.getDraftNode().equals(childNode)) {
                return childItem;
            }
        }
        return null;
    }
}