package raf.draft.dsw.controller.actions.other;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.view.userdialog.UserDialog;
import raf.draft.dsw.view.userdialog.UserDialogType;
import raf.draft.dsw.view.tree.controller.DraftTree;
import raf.draft.dsw.view.tree.model.DraftTreeItem;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class SetPathAction extends AbstractRoomAction{
    private DraftTree tree;

    public SetPathAction(DraftTree tree){
        this.tree = tree;

        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_P, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/path.png"));
        putValue(NAME, "Set Project Path");
        putValue(SHORT_DESCRIPTION, "Set Project Path");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selectedNode = tree.getSelectedNode();

        if(selectedNode==null){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Select the project for which you want to set the path.", MessageType.UPOZORENJE);
            return;
        }
        else if (!(selectedNode.getDraftNode() instanceof Project)) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("The path can only be set for the Project, not for other structures.", MessageType.GRESKA);
            return; // mozemo da postavimo samo za project, ne za druge tipove
        }

        Project selectedProject = (Project) selectedNode.getDraftNode(); // castujemo u project

        // prozorcic sa text fieldom:
        JTextField textField = new JTextField(((Project) selectedNode.getDraftNode()).getPath());
        int option = UserDialog.showConfirmDialog(null, textField, "Set Path", UserDialogType.CONFIRM);

        // ako je korisnik kliknuo OK:
        if (option == JOptionPane.OK_OPTION) {
            String newName = textField.getText(); // uzimamo novo ime
            selectedProject.setPath(newName);   // menjamo i podatak u cvoru

            //obavjestenje da se dobro promjenila poruka
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Project path " + selectedProject.getName() + " successfully changed to: " + newName, MessageType.OBAVESTENJE);
        }
    }
}
