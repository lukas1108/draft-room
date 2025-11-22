package raf.draft.dsw.controller.actions.elementactions;

import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.controller.statemanager.AddState;

import java.awt.event.ActionEvent;

public class SinkAction extends AbstractRoomAction {
    public SinkAction() {
        putValue(SMALL_ICON, loadIcon("/images/sink.png"));
        putValue(NAME, "Sink");
        putValue(SHORT_DESCRIPTION, "Sink");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        AddState.setSink();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
