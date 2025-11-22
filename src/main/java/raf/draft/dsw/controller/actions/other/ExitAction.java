package raf.draft.dsw.controller.actions.other;

import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.view.userdialog.UserDialog;
import raf.draft.dsw.view.userdialog.UserDialogType;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class ExitAction extends AbstractRoomAction {
    public ExitAction(){
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_F4, ActionEvent.ALT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/exit.png"));
        putValue(NAME, "Exit");
        putValue(SHORT_DESCRIPTION, "Exit");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        int response = UserDialog.showConfirmDialog(null,"Are you sure you want to exit the application?", "Exit", UserDialogType.YESNO);

        if (response == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
