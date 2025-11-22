package raf.draft.dsw.view.tree.view;

import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.tree.controller.DraftTree;
import raf.draft.dsw.view.tree.controller.DraftTreeCellEditor;
import raf.draft.dsw.view.tree.controller.DraftTreeSelectionListener;
import raf.draft.dsw.view.tree.model.DraftTreePublisher;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;

// klasa koja definiše prikaz stabla
public class DraftTreeView extends JTree {

    public DraftTreeView(DefaultTreeModel defaultTreeModel) {
        setModel(defaultTreeModel);
        DraftTreeCellRenderer treeCellRenderer = new DraftTreeCellRenderer();
        addTreeSelectionListener(new DraftTreeSelectionListener(null, null)); // Or implement another handling logic
        this.cellEditor = new DraftTreeCellEditor(this, treeCellRenderer);
        setCellEditor(cellEditor);
        setCellRenderer(treeCellRenderer);
        setEditable(true);
    }
}