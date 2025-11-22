package raf.draft.dsw.controller.actions.other;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.tree.model.DraftTreeItem;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class NewNodeAction extends AbstractRoomAction {

    public NewNodeAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/add.png"));
        putValue(NAME, "New Node");
        putValue(SHORT_DESCRIPTION, "New Node");
    }

    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selected = MainFrame.getInstance().getDraftTree().getSelectedNode();

        if (selected == null) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                    "Morate da izaberete čvor na koji želite da dodate novi čvor!",
                    MessageType.UPOZORENJE);
            return;
        }

        try {
            MainFrame.getInstance().getDraftTree().addChild(selected);
        } catch (Exception ex) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                    "Došlo je do greške prilikom dodavanja novog čvora: " + ex.getMessage(),
                    MessageType.GRESKA);
            ex.printStackTrace(); // Log error for debugging
        }
    }
}
