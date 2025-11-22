package raf.draft.dsw.controller.statemanager;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.controller.statemanager.State;
import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.gui.swing.RoomView;
import raf.draft.dsw.view.painters.ElementPainter;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.util.ArrayList;
import java.util.List;

public class DeleteState implements State {

    @Override
    public void misKliknut(MouseEvent e, RoomView roomView) {

        if(!roomView.isDrawn()){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Please use Edit Room to draw the room rectangle before performing other operations", MessageType.GRESKA);
            return;
        }

        Room room = roomView.getRoom();
        List<RoomElement> selectedElements = roomView.getSelectedElements();

        // ako nema selektovanih elemenata - return
        if (roomView.getSelectedElements().isEmpty()) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                    "Select the elements you want to delete", MessageType.OBAVESTENJE);
            return;
        }

        // ako postoje selektovani elementi, brise sve selektovane, ako ne postoje brise jedan, konkretni, element
        if (!selectedElements.isEmpty()) {
            deleteSelectedElements(roomView, room, selectedElements);
        } else {
            Point clickPoint = e.getPoint();
            RoomElement elementToDelete = getElementUnderClick(clickPoint, room);
            if (elementToDelete != null) {
                deleteElement(roomView, room, elementToDelete);
            }
        }

        roomView.repaint();

        // Refresh za stablo
        MainFrame.getInstance().getDraftTree().getTreeView().updateUI();
    }

    private void deleteSelectedElements(RoomView roomView, Room room, List<RoomElement> selectedElements) {

        for (RoomElement element : selectedElements) {
            // Maknemo element iz modela
            room.removeChild(element);
            roomView.removePainter(element);

            // Maknemo element iz JTree-ja
            MainFrame.getInstance().getDraftTree().removeRoomElementFromTree(room, element);
        }

        // Resetuje se selekcija
        roomView.setSelectedElements(new ArrayList<>());
        roomView.repaint();
    }

    // Pronalazi i vraća konkretni element koji se nalazi na poziciji gde je korisnik kliknuo
    private RoomElement getElementUnderClick(Point clickPoint, Room room) {
        for (DraftNode dn : room.getChildren()) {
            RoomElement element = (RoomElement) dn;
            Rectangle bounds = new Rectangle(element.getPosition(), element.getSize());
            if (bounds.contains(clickPoint)) {
                return element;
            }
        }
        return null;
    }

    private void deleteElement(RoomView roomView, Room room, RoomElement elementToDelete) {
        room.removeChild(elementToDelete);
        roomView.removePainter(elementToDelete);

        roomView.setSelectedElements(new ArrayList<>());
        roomView.repaint();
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