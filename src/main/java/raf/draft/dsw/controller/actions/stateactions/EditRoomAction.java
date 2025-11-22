package raf.draft.dsw.controller.actions.stateactions;

import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.view.gui.swing.MainFrame;

import java.awt.event.ActionEvent;

public class EditRoomAction extends AbstractRoomAction {
    public EditRoomAction() {
        putValue(SMALL_ICON, loadIcon("/images/editroom.png"));
        putValue(NAME, "Edit Room");
        putValue(SHORT_DESCRIPTION, "Edit Room");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getProjectView().startEditRoomState();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
