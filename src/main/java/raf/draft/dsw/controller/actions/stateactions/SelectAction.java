package raf.draft.dsw.controller.actions.stateactions;

import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.view.gui.swing.MainFrame;

import java.awt.event.ActionEvent;

public class SelectAction extends AbstractRoomAction {

    public SelectAction() {
        putValue(SMALL_ICON, loadIcon("/images/choice.png"));
        putValue(NAME, "Select");
        putValue(SHORT_DESCRIPTION, "Select");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getProjectView().startSelectState();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
