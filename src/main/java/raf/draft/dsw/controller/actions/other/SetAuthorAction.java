package raf.draft.dsw.controller.actions.other;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.userdialog.UserDialog;
import raf.draft.dsw.view.userdialog.UserDialogType;
import raf.draft.dsw.view.tree.controller.DraftTree;
import raf.draft.dsw.view.tree.model.DraftTreeItem;
import raf.draft.dsw.view.tree.model.DraftTreePublisher;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class SetAuthorAction extends AbstractRoomAction {
    private DraftTree tree;
    private DraftTreePublisher publisher; // publishuje promene ProjectView-u

    public SetAuthorAction(DraftTree tree) {
        this.tree = tree;
        this.publisher = tree.getPublisher();

        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/author.png"));
        putValue(NAME, "Set Project Author");
        putValue(SHORT_DESCRIPTION, "Set Project Author");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selectedNode = tree.getSelectedNode();

        if(selectedNode==null){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Select the project for which you want to set the author.", MessageType.UPOZORENJE);
            return;
        }
        else if (!(selectedNode.getDraftNode() instanceof Project)) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("The name of the author can only be set from the project", MessageType.UPOZORENJE);
            return;
        }

        Project selectedProject = (Project) selectedNode.getDraftNode();

        // otvara prozorcic za dijalog
        JTextField textField = new JTextField(selectedProject.getAuthor());
        int option = UserDialog.showConfirmDialog(null, textField, "Set Author", UserDialogType.CONFIRM);

        if (option == JOptionPane.OK_OPTION) {
            String newName = textField.getText();
            selectedProject.setAuthor(newName);

            // obavestavanje subscribera koji ce updatovati autor label
            if (!publisher.getSubscribers().contains(MainFrame.getInstance().getProjectView())) {
                publisher.addSubscriber(MainFrame.getInstance().getProjectView());
            }
            publisher.notifySubscribers("Author: " + newName);

            // poruka da je korisnik uspjesno promjenio ime autora
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Project author changed successfully to: " + newName, MessageType.OBAVESTENJE);
        }
    }
}
