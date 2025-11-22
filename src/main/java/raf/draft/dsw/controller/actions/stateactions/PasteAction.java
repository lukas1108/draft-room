package raf.draft.dsw.controller.actions.stateactions;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.view.gui.swing.MainFrame;

import java.awt.event.ActionEvent;

public class PasteAction extends AbstractRoomAction {
    public PasteAction() {
        putValue(SMALL_ICON, loadIcon("/images/paste.png"));
        putValue(NAME, "Paste");
        putValue(SHORT_DESCRIPTION, "Paste");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getProjectView().startPasteState();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
