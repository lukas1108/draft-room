package raf.draft.dsw.view.tree.controller;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.tree.model.DraftTreeItem;
import raf.draft.dsw.view.tree.model.DraftTreePublisher;

import javax.swing.*;
import javax.swing.tree.DefaultTreeCellEditor;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.DefaultTreeModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.util.EventObject;

public class DraftTreeCellEditor extends DefaultTreeCellEditor implements ActionListener {
    // klasa koja sluzi za uredjivanje imena cvorova kada se kliknu 3 puta
    private Object clickedOn = null;
    private JTextField edit = null;

    public DraftTreeCellEditor(JTree arg0, DefaultTreeCellRenderer arg1) {
        super(arg0, arg1);
    }

    // metoda za prikazivanje tekstualnog polja
    @Override
    public Component getTreeCellEditorComponent(JTree arg0, Object arg1, boolean arg2, boolean arg3, boolean arg4, int arg5) {
        clickedOn = arg1;                        // cuva referencu na kliknut cvor
        edit = new JTextField(arg1.toString());  // kreira novo tekstualno polje sa trenutnim imenom čvora
        edit.addActionListener(this);         // dodaje listener
        return edit;                            // vraca tekstualno polje za uredjivanje
    }

    // metoda proverava da li je klik na cvor bio trostruki klik
    @Override
    public boolean isCellEditable(EventObject arg0) {
        if (arg0 instanceof MouseEvent) {
            if (((MouseEvent) arg0).getClickCount() == 3) {  // ako je broj klikova 3 vraca true
                return true;
            }
        }
        return false;
    }

    // azurira ime cvora na osnovu unetog teksta
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!(clickedOn instanceof DraftTreeItem)) {
            return;
        }

        DraftTreeItem clicked = (DraftTreeItem) clickedOn;  // kastuje kliknuti objekat
        String newName = e.getActionCommand();  // uzima novo ime

        // azurira ako je novo ime razlicito od postojeceg imena
        if (!newName.equals(clicked.getDraftNode().getName())) {

            // proverava da li na toj putanji postoji cvor sa istim imenom i ispisuje gresku ako treba
            DraftNode parentNode = clicked.getDraftNode().getParent();
            if (parentNode instanceof DraftNodeComposite) {
                DraftNodeComposite parentComposite = (DraftNodeComposite) parentNode;
                for (DraftNode existingChild : parentComposite.getChildren()) {
                    if (existingChild.getName().equals(newName)) {
                        ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                                "Čvor sa imenom \"" + newName + "\" već postoji u ovom direktorijumu. Molimo izaberite drugo ime.",
                                MessageType.UPOZORENJE
                        );
                        return; // prekida se akcija ako postoji dijete sa istim imenom
                    }
                }
            }

            clicked.setName(newName); // postavljanje u tree-u
            clicked.getDraftNode().setName(newName); // postavljanje u modelu
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Naziv cvora uspesno promenjen.", MessageType.OBAVESTENJE);

            // azuriranje labela nakon menjanja imena
            if (clicked.getDraftNode() instanceof Project) {
                MainFrame.getInstance().getProjectView().getNameLabel().setText("Project: " + newName);
            } else if (clicked.getDraftNode() instanceof Building || clicked.getDraftNode() instanceof Room) {
                MainFrame.getInstance().getProjectView().updateObjectLabel();
            }

        }
    }
}