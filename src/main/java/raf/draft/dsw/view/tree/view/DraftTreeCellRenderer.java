package raf.draft.dsw.view.tree.view;

import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.view.tree.model.DraftTreeItem;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.ProjectExplorer;

import javax.swing.*;
import javax.swing.tree.DefaultTreeCellRenderer;
import java.awt.*;
import java.net.URL;


public class DraftTreeCellRenderer extends DefaultTreeCellRenderer {
    // sluzi za postavljanje ikonica za razlicite strukture u stablu

    @Override
    public Component getTreeCellRendererComponent(JTree tree, Object value, boolean sel, boolean expanded, boolean leaf, int row, boolean hasFocus) {
        super.getTreeCellRendererComponent(tree, value, sel, expanded, leaf, row, hasFocus); // poziva osnovnu metodu
        URL imageURL = null; // inicijalizuje URL ikone na null

        // postavljanje ikonica za svaki tip strukture
        if (((DraftTreeItem) value).getDraftNode() instanceof ProjectExplorer) {
            imageURL = getClass().getResource("/images/tprojectexplorer.png");
        } else if (((DraftTreeItem) value).getDraftNode() instanceof Project) {
            imageURL = getClass().getResource("/images/tproject.png");
        } else if (((DraftTreeItem) value).getDraftNode() instanceof Building) {
            imageURL = getClass().getResource("/images/tbuilding.png");
        } else if (((DraftTreeItem) value).getDraftNode() instanceof Room) {
            imageURL = getClass().getResource("/images/troom.png");
        } else if (((DraftTreeItem) value).getDraftNode() instanceof RoomElement) {
            imageURL = getClass().getResource("/images/telement.png");
        }

        Icon icon = imageURL != null ? new ImageIcon(imageURL) : null; // kreira ikonu ako je URL različit od null
        setIcon(icon); // postavlja ikonu
        return this; // vraća komponentu sa ikonom
    }
}