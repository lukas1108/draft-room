package raf.draft.dsw.view.gui.swing;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.util.HashMap;
import java.util.Map;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.view.tree.model.DraftTreeItem;

public class RoomTabManager {
    private JTabbedPane tabbedPane;

    private Map<Room, RoomView> roomViewCache;

    public RoomTabManager(JTabbedPane tabbedPane) {
        this.tabbedPane = tabbedPane;
        this.roomViewCache = new HashMap<>();
    }

    public void addTab(String title, Room room) {
        if (room == null || title == null || title.isEmpty()) {
            System.err.println("Greška: Pokušaj dodavanja taba za null sobu ili sa praznim imenom.");
            return;
        }

        if (!isTabOpen(room)) {
            RoomView roomView = roomViewCache.computeIfAbsent(room, r -> new RoomView(r, new AffineTransform()));
            tabbedPane.addTab(title, roomView);
            tabbedPane.setSelectedComponent(roomView);
            tabbedPane.revalidate();
            tabbedPane.repaint();
        } else {
            System.out.println("Tab za sobu '" + room.getName() + "' je već otvoren.");
        }
    }

    private boolean isTabOpen(Room room) {
        int tabCount = tabbedPane.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            Component tab = tabbedPane.getComponentAt(i);
            if (tab instanceof RoomView && ((RoomView) tab).getRoom().equals(room)) {
                return true;
            }
        }
        return false;
    }

    public void removeTab(Room room) {
        int tabCount = tabbedPane.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            Component tab = tabbedPane.getComponentAt(i);
            if (tab instanceof RoomView && ((RoomView) tab).getRoom().equals(room)) {
                tabbedPane.removeTabAt(i);
                break;
            }
        }
    }

    public void removeAllTabs() {
        tabbedPane.removeAll();
    }

    public void restoreTab(Room room) {
        RoomView roomView = roomViewCache.get(room);
        if (roomView != null && !isTabOpen(room)) {
            tabbedPane.addTab(room.getName(), roomView);
            tabbedPane.revalidate();
            tabbedPane.repaint();
        }
    }

    public void addTabAndSetColor(DraftTreeItem roomItem) {
        DraftNode roomNode = roomItem.getDraftNode();
        if (roomNode instanceof Room) {
            Room room = (Room) roomNode;
            addTab(room.getName(), room);
            int tabIndex = tabbedPane.getTabCount() - 1;

            DraftNode parentNode = room.getParent();
            if (parentNode instanceof Building) {
                Building building = (Building) parentNode;
                tabbedPane.setBackgroundAt(tabIndex, building.getColor());
            } else if (parentNode instanceof Project) {
                if (room.isColorSet()) {
                    tabbedPane.setBackgroundAt(tabIndex, room.getColor());
                } else {
                    Color color = MainFrame.getInstance().getDraftTree().getSelectionListener().generateRandomColor();
                    room.setColor(color);
                    tabbedPane.setBackgroundAt(tabIndex, color);
                }
            }

            tabbedPane.revalidate();
            tabbedPane.repaint();
        }
    }

    public RoomView getSelectedTab() {
        Component selectedComponent = tabbedPane.getSelectedComponent();
        if (selectedComponent instanceof RoomView) {
            return (RoomView) selectedComponent;
        }
        return null;
    }

    public JTabbedPane getTabbedPane() {
        return tabbedPane;
    }
}
