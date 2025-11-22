package raf.draft.dsw.controller.actions.other;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.tree.model.DraftTreeItem;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class RemoveNodeAction extends AbstractRoomAction {
    public RemoveNodeAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_M, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/remove.png"));
        putValue(NAME, "Remove Node");
        putValue(SHORT_DESCRIPTION, "Remove Node");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selected = MainFrame.getInstance().getDraftTree().getSelectedNode();

        if (selected == null) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Select the node you want to remove!", MessageType.OBAVESTENJE);
            return;
        }
        else if(selected.getDraftNode() instanceof RoomElement){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("You cannot delete an element from the tree.", MessageType.GRESKA);
            return;
        }
        else if (selected.getDraftNode() instanceof ProjectExplorer) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("You cannot remove ProjectExplorer!", MessageType.GRESKA);
            return;
        }

        MainFrame.getInstance().getDraftTree().removeChild(selected);
    }
}
