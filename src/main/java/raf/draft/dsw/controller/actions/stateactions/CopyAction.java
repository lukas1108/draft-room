package raf.draft.dsw.controller.actions.stateactions;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.gui.swing.ProjectView;
import raf.draft.dsw.view.gui.swing.RoomView;

import java.awt.event.ActionEvent;

public class CopyAction extends AbstractRoomAction {
    public CopyAction() {
        putValue(SMALL_ICON, loadIcon("/images/copy.png"));
        putValue(NAME, "Copy");
        putValue(SHORT_DESCRIPTION, "Copy");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getProjectView().startCopyState();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
