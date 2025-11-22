package raf.draft.dsw.controller.actions.stateactions;

import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.view.gui.swing.MainFrame;

import java.awt.event.ActionEvent;

public class PaintAction extends AbstractRoomAction {
    public PaintAction() {
        putValue(SMALL_ICON, loadIcon("/images/paint.png"));
        putValue(NAME, "Paint");
        putValue(SHORT_DESCRIPTION, "BONUS: Paint");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getProjectView().startPaintState();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
