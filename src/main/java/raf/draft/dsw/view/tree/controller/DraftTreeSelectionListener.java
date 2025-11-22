package raf.draft.dsw.view.tree.controller;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.view.gui.swing.RoomView;
import raf.draft.dsw.view.gui.swing.RoomTabManager;
import raf.draft.dsw.view.tree.model.DraftTreeItem;

import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.TreePath;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.tree.view.DraftTreeView;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.AffineTransform;
import java.util.Random;


public class DraftTreeSelectionListener extends MouseAdapter implements TreeSelectionListener {
    // reaguje kada korisnik izabere čvor u stablu
    private MainFrame mainFrame;
    private RoomTabManager tabManager;


    // Konstruktor koji uzima MainFrame kao parametar
    public DraftTreeSelectionListener(MainFrame mainFrame, RoomTabManager tabManager) {
        this.mainFrame = mainFrame;
        this.tabManager = tabManager;
    }

    @Override
    public void valueChanged(TreeSelectionEvent e) {
        TreePath path = e.getPath(); // dobija putanju selektovanog čvora
        DraftTreeItem treeItemSelected = (DraftTreeItem) path.getLastPathComponent(); // dobija selektovani čvor

        //System.out.println("Selected node: " + treeItemSelected.getDraftNode().getName());
        //System.out.println("Path: " + e.getPath() + "\n");
    }

    public void mouseClicked(MouseEvent e) {
        if (e.getClickCount() == 1) {
            // otvaranje podstabala u tree-u
            DraftTreeView treeView = (DraftTreeView) e.getSource();
            int row = treeView.getClosestRowForLocation(e.getX(), e.getY());
            if (row >= 0) {
                DraftTreeItem selectedItem = (DraftTreeItem) treeView.getPathForRow(row).getLastPathComponent();

                DraftNode selectedNode = selectedItem.getDraftNode();
                Project project = null;

                if(selectedNode instanceof ProjectExplorer){
                    mainFrame.getProjectView().setNameLabel("Project: /");
                    return;
                }
                else if (selectedNode instanceof Project) {
                    project = (Project) selectedNode;
                } else if (selectedNode instanceof Building) {
                    project = (Project) ((Building) selectedNode).getParent();
                } else if (selectedNode instanceof Room) {
                    DraftNode parentNode = ((Room) selectedNode).getParent();
                    project = (parentNode instanceof Building) ? (Project) parentNode.getParent() : (Project) parentNode;
                }

                if (project != null) {
                    treeView.expandPath(treeView.getSelectionPath());
                    mainFrame.getProjectView().updateNameAndAuthor(project);
                    openRoomTabs(project);
                }
            }
        }
    }

    private void openRoomTabs(Project project) {
        mainFrame.getTabManager().removeAllTabs();

        for (Building building : project.getBuildings()) {
            for (Room room : building.getRooms()) {
                mainFrame.getTabManager().addTab(room.getName(), room);
                int tabIndex = mainFrame.getTabManager().getTabbedPane().getTabCount() - 1;
                mainFrame.getTabManager().getTabbedPane().setBackgroundAt(tabIndex, building.getColor());
            }
        }

        for (Room room : project.getRooms()) {
            mainFrame.getTabManager().addTab(room.getName(), room);
            int tabIndex = mainFrame.getTabManager().getTabbedPane().getTabCount() - 1;

            if (!room.isColorSet()) {
                Color newColor = generateRandomColor();
                room.setColor(newColor);
                mainFrame.getTabManager().getTabbedPane().setBackgroundAt(tabIndex, newColor);
            } else {
                mainFrame.getTabManager().getTabbedPane().setBackgroundAt(tabIndex, room.getColor());
            }
        }
    }

    public Color generateRandomColor() {
        Random rand = new Random();
        return new Color(127 + rand.nextInt(128), 127 + rand.nextInt(128), 127 + rand.nextInt(128));
    }

}