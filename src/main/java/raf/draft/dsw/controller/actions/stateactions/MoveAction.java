package raf.draft.dsw.controller.actions.stateactions;

import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.view.gui.swing.MainFrame;

import java.awt.event.ActionEvent;

public class MoveAction extends AbstractRoomAction {
    public MoveAction() {
        putValue(SMALL_ICON, loadIcon("/images/move.png"));
        putValue(NAME, "Move");
        putValue(SHORT_DESCRIPTION, "Move");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getProjectView().startMoveState();

    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
