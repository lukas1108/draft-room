package raf.draft.dsw.controller.actions.stateactions;
import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.view.gui.swing.MainFrame;

import java.awt.event.ActionEvent;

public class AddAction extends AbstractRoomAction {

    public AddAction() {
        putValue(SMALL_ICON, loadIcon("/images/add2.png"));
        putValue(NAME, "Add");
        putValue(SHORT_DESCRIPTION, "Add");
    }

    @Override
        public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getProjectView().startAddState();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
