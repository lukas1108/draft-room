package raf.draft.dsw.view.tree.controller;

import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.view.tree.controller.DraftTreeSelectionListener;
import raf.draft.dsw.view.tree.model.DraftTreeItem;
import raf.draft.dsw.view.tree.model.DraftTreePublisher;
import raf.draft.dsw.view.tree.view.DraftTreeView;
import raf.draft.dsw.model.structures.ProjectExplorer;

public interface DraftTree {
    // interfejs koji definiše osnovne metode za rad sa stablom
    DraftTreeView generateTree(ProjectExplorer projectExplorer);
    void addChild(DraftTreeItem parent);
    void removeChild(DraftTreeItem child);
    DraftTreeItem getSelectedNode();
    DraftTreeView getTreeView();
    DraftTreeSelectionListener getSelectionListener();
    DraftTreePublisher getPublisher();
    void addRoomElementToTree(Room room, RoomElement element);
    void removeRoomElementFromTree(Room room, RoomElement element);
    void refreshTree();
}