package raf.draft.dsw.view.gui.swing;

import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.controller.statemanager.StateManager;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.view.tree.model.DraftTreeItem;
import raf.draft.dsw.view.tree.view.DraftTreeView;

import javax.swing.*;
import java.awt.*;

public class ProjectView extends JPanel implements ISubscriber {
    private JLabel nameLabel;
    private JLabel authorLabel;
    private JLabel objectLabel;
    private JTabbedPane tabbedPane;
    private RoomTabManager tabManager;
    private StateManager stateManager;

    public ProjectView(JTabbedPane tabbedPane, RoomTabManager tabManager) {
        this.stateManager = new StateManager();
        this.tabbedPane = tabbedPane;
        this.tabManager = tabManager;
        setLayout(new BorderLayout());

        // kreiranje panela za labele
        JPanel labelPanel = new JPanel();
        labelPanel.setLayout(new BoxLayout(labelPanel, BoxLayout.Y_AXIS)); // Vertikalno poravnanje za labele

        // dodavanje labela
        nameLabel = new JLabel("Project: /");
        authorLabel = new JLabel("Author: /");
        objectLabel = new JLabel("Building: /");
        labelPanel.add(nameLabel);
        labelPanel.add(authorLabel);
        labelPanel.add(objectLabel);

        // rasporedjivanje komponenti
        add(labelPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);

        tabbedPane.addChangeListener(e -> updateObjectLabel()); // svaki put kada se selektuje tab poziva metodu
    }

    // updatuje ime i autora
    public void updateNameAndAuthor(Project project) {
        nameLabel.setText("Project: " + project.getName()); // postavljanje imena
        if (project.getAuthor() != null) { // ako postoji autor, azuriraj
            authorLabel.setText("Author: " + project.getAuthor());
        } else { // ako nismo postavili autora
            authorLabel.setText("Author: /");
        }
    }

    // azurira building label na osnovu selektovanog taba
    public void updateObjectLabel() {
        int selectedIndex = tabbedPane.getSelectedIndex();
        if (selectedIndex != -1) {
            Component selectedComponent = tabbedPane.getComponentAt(selectedIndex); // uzimanje selektovanog taba

            if (selectedComponent instanceof RoomView) {
                RoomView roomView = (RoomView) selectedComponent; // kastujemo u roomView
                DraftNode roomNode = roomView.getRoom(); // dohvatimo sobu
                DraftNode parentNode = roomNode.getParent(); // dohvatimo njenog parenta

                // proveravamo da li je roditelj sobe Building ili Project
                if (parentNode instanceof Building) {
                    // ako je building - azuriraj building label
                    Building building = (Building) parentNode;
                    objectLabel.setText("Building: " + building.getName());
                } else if (parentNode instanceof Project) {
                    // ako je project - znaci da nije u buildingu
                    objectLabel.setText("Building: /");
                }
            }
        }
    }

    // Metode koje koriste RoomTabManager
    public void update(Object data) {

        if (data instanceof String) {
            if (data.toString().contains("Project: ")) {
                nameLabel.setText(data.toString());
            } else if (data.toString().contains("Author: ")) {
                authorLabel.setText(data.toString());
            } else if (data.toString().contains("Building: ")) {
                objectLabel.setText(data.toString());
            }
        } else if (data instanceof DraftTreeItem) {
            DraftTreeItem newNode = (DraftTreeItem) data;

            if (newNode.getDraftNode().isToRemove()) {
                DraftNode draftNode = newNode.getDraftNode();

                if (draftNode instanceof Room) {
                    tabManager.removeTab((Room) draftNode);
                } else if (draftNode instanceof Building) {
                    Building building = (Building) draftNode;
                    for (DraftNode child : building.getChildren()) {
                        if (child instanceof Room) {
                            tabManager.removeTab((Room) child);
                        }
                    }
                } else if (draftNode instanceof Project) {
                    Project project = (Project) draftNode;

                    for (DraftNode child : project.getChildren()) {
                        if (child instanceof Building) {
                            Building building = (Building) child;
                            for (DraftNode grandChild : building.getChildren()) {
                                if (grandChild instanceof Room) {
                                    tabManager.removeTab((Room) grandChild);
                                }
                            }
                        } else if (child instanceof Room) {
                            tabManager.removeTab((Room) child);
                        }
                    }
                }
            } else {
                if (newNode.getDraftNode() instanceof Room) {
                    tabManager.addTabAndSetColor(newNode);
                }
            }
        }
    }

    public RoomTabManager getTabManager() {
        return tabManager;
    }

    public StateManager getStateManager() {
        return stateManager;
    }

    public void startAddState(){
        this.stateManager.setAddState();
    }
    public void startCopyState(){
        this.stateManager.setCopyState();
    }
    public void startEditState(){
        this.stateManager.setEditState();
    }
    public void startMoveState(){
        this.stateManager.setMoveState();
    }
    public void startPasteState(){
        this.stateManager.setPasteState();
    }
    public void startResizeState(){
        this.stateManager.setResizeState();
    }
    public void startRotateState(){
        this.stateManager.setRotateState();
    }
    public void startSelectState(){
        this.stateManager.setSelectState();
    }
    public void startZoomState(){
        this.stateManager.setZoomState();
    }
    public void startDeleteState(){this.stateManager.setDeleteState();}
    public void startEditRoomState() {this.stateManager.setEditRoomState();
    }
    public void startPaintState(){
        this.stateManager.setPaintState();
    }
    public JLabel getNameLabel() {
        return nameLabel;
    }

    public JLabel getAuthorLabel() {
        return authorLabel;
    }

    public JLabel getObjectLabel() {
        return objectLabel;
    }

    public JTabbedPane getTabbedPane() {
        return tabbedPane;
    }

    public void setTabbedPane(JTabbedPane tabbedPane) {
        this.tabbedPane = tabbedPane;
    }

    public void setNameLabel(String name) {
        this.nameLabel.setText(name);
    }
}

