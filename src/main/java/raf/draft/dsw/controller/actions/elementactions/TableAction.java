package raf.draft.dsw.controller.actions.elementactions;

import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.controller.statemanager.AddState;

import java.awt.event.ActionEvent;

public class TableAction extends AbstractRoomAction {
    public TableAction() {
        putValue(SMALL_ICON, loadIcon("/images/table.png"));
        putValue(NAME, "Table");
        putValue(SHORT_DESCRIPTION, "Table");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        AddState.setTable();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
