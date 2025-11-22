package raf.draft.dsw.controller.actions.other;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Building;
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

public class RenameAction extends AbstractRoomAction {

    private DraftTree tree;

    private DraftTreePublisher publisher;
    // klasa koja publishuje promene ProjectView-u, posto po MVC arhitekturi kontroleri ne bi trebalo da budu publisheri

    public RenameAction(DraftTree tree) {
        this.tree = tree;
        this.publisher = tree.getPublisher();

        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_R, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/rename.png"));
        putValue(NAME, "Rename Node");
        putValue(SHORT_DESCRIPTION, "Rename Node");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selectedNode = tree.getSelectedNode(); // uzima selektovani node

        if(selectedNode==null){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Select the node you want to rename.", MessageType.UPOZORENJE);
            return;
        }

        // otvara prozorcic
        JTextField textField = new JTextField(selectedNode.getDraftNode().getName());
        int option = UserDialog.showConfirmDialog(null, textField, "Rename Node",UserDialogType.CONFIRM);

        // ako korisnik pritisne OK vrsi akcije
        if (option == JOptionPane.OK_OPTION) {
            String newName = textField.getText();

            //ako su na istoj putanji ne mogu imati isto ime
            DraftNode parentNode = selectedNode.getDraftNode().getParent();
            if (parentNode != null && parentNode instanceof DraftNodeComposite) {
                DraftNodeComposite parentComposite = (DraftNodeComposite) parentNode;
                for (DraftNode existingChild : parentComposite.getChildren()) {
                    if (existingChild.getName().equals(newName)) {
                        ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                                "Node with the name \"" + newName + "\" already exists in this directory. Please choose a different name.",
                                MessageType.UPOZORENJE
                        );
                        return; // prekida se akcija ako postoji dijete sa istim imenom
                    }
                }
            }

            selectedNode.setName(newName); // podesavanje u tree-u
            selectedNode.getDraftNode().setName(newName); // podesavanje u modelu
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Node name changed successfully.", MessageType.OBAVESTENJE);

            // dodavanje subscribera koji ce vrsiti promene u labelima
            if (!publisher.getSubscribers().contains(MainFrame.getInstance().getProjectView())) {
                publisher.addSubscriber(MainFrame.getInstance().getProjectView());
            }

            // prosledjivanje novog imena u zavisnosti od tipa (ne stavljamo room jer on nema label)
            if (selectedNode.getDraftNode() instanceof Project) {
                publisher.notifySubscribers("Project: " + newName);
            }
            else if (selectedNode.getDraftNode() instanceof Building) {
                publisher.notifySubscribers("Building: " + newName);
            }
        }

        SwingUtilities.updateComponentTreeUI(tree.getTreeView());
    }
}
