package raf.draft.dsw.controller.actions.stateactions;

import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.view.gui.swing.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class DeleteAction extends AbstractRoomAction {
    public DeleteAction() {
        putValue(SMALL_ICON, loadIcon("/images/delete.png"));
        putValue(NAME, "Delete");
        putValue(SHORT_DESCRIPTION, "Delete");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getProjectView().startDeleteState();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
