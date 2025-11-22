package raf.draft.dsw.controller.actions.stateactions;

import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.view.gui.swing.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class RotateAction extends AbstractRoomAction {
    public RotateAction() {
        putValue(SMALL_ICON, loadIcon("/images/rotate.png"));
        putValue(NAME, "Rotate");
        putValue(SHORT_DESCRIPTION, "Rotate");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getProjectView().startRotateState();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
