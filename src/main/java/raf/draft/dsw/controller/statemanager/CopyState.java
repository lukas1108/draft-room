package raf.draft.dsw.controller.statemanager;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.controller.messagegenerator.MessageGenerator;
import raf.draft.dsw.controller.statemanager.State;
import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.view.gui.swing.RoomView;

import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.util.ArrayList;
import java.util.List;

public class CopyState implements State {

    @Override
    public void misKliknut(MouseEvent e, RoomView roomView) {

        if(!roomView.isDrawn()){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Please use Edit Room to draw the room rectangle before performing other operations", MessageType.GRESKA);
            return;
        }

        if (roomView.getSelectedElements().isEmpty()) {
            // Ako nema selektovanih elemenata, prikazujemo poruku i izlazimo iz metode
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                    "Select the elements you want to copy", MessageType.OBAVESTENJE);
            return;
        }

        List<RoomElement> newClipboard = new ArrayList<>(); // prazna lista za clipboard

        // prolazak kroz selektovane elemente i stavljanje u novi clipboard
        for (RoomElement element : roomView.getSelectedElements()) {
            newClipboard.add(element.clone());
        }

        if(newClipboard.isEmpty()){
            roomView.clearClipboard(); // brisanje prethodnog clipboarda u roomView
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Select the elements you want to copy", MessageType.GRESKA);
        }
        else{
            roomView.setClipboard(newClipboard);
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Selected elements successfully copied to clipboard", MessageType.OBAVESTENJE);
        }
    }

    @Override
    public void misOtpusten(MouseEvent e, RoomView roomView) {

    }

    @Override
    public void misZadrzan(MouseEvent e, RoomView roomView) {

    }

    @Override
    public void misPrevucen(MouseEvent e, RoomView roomView) {

    }

    @Override
    public void misZakotrljan(MouseWheelEvent e, RoomView roomView) {

    }
}
