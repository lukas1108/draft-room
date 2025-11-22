package raf.draft.dsw.controller.actions.stateactions;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.view.gui.swing.MainFrame;

import java.awt.event.ActionEvent;

public class EditAction extends AbstractRoomAction {
    public EditAction() {
        putValue(SMALL_ICON, loadIcon("/images/edit.png"));
        putValue(NAME, "Edit");
        putValue(SHORT_DESCRIPTION, "Edit");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getProjectView().startEditState();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
