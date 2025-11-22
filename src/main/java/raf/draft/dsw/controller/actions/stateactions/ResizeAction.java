package raf.draft.dsw.controller.actions.stateactions;

import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.view.gui.swing.MainFrame;

import java.awt.event.ActionEvent;

public class ResizeAction extends AbstractRoomAction {

    public ResizeAction() {
        putValue(SMALL_ICON, loadIcon("/images/resize.png"));
        putValue(NAME, "Resize");
        putValue(SHORT_DESCRIPTION, "Resize");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getProjectView().startResizeState();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
