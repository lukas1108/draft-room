package raf.draft.dsw.controller.statemanager;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.controller.statemanager.State;
import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.gui.swing.RoomView;
import raf.draft.dsw.view.painters.PainterFactory;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.util.ArrayList;
import java.util.List;

public class PasteState implements State {
    private PainterFactory painterFactory;
    private static final int offset = 20;
    public PasteState() {
        painterFactory = new PainterFactory();
    }

    @Override
    public void misKliknut(MouseEvent e, RoomView roomView) {

        if(!roomView.isDrawn()){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Please use Edit Room to draw the room rectangle before performing other operations", MessageType.GRESKA);
            return;
        }

        if (roomView.getClipboard().isEmpty()) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                    "No elements in clipboard", MessageType.OBAVESTENJE);
        }

        List<RoomElement> pastedItems = new ArrayList<>();

        // prolazi kroz sve elemente u clipboardu i klonira ih
        for (RoomElement element : roomView.getClipboard()) {
            RoomElement clonedElement = (RoomElement) element.clone();

            // povecava poziciju za offset
            clonedElement.setPosition(new Point(
                    clonedElement.getPosition().x + offset,
                    clonedElement.getPosition().y + offset
            ));

            clonedElement.setName(clonedElement.getName() + " - Copy");
            roomView.getRoom().addChild(clonedElement);
            roomView.addPainter(painterFactory.createPainter(clonedElement));

            MainFrame.getInstance().getDraftTree().addRoomElementToTree(roomView.getRoom(), clonedElement);
            pastedItems.add(clonedElement);
        }

        MainFrame.getInstance().getDraftTree().getTreeView().updateUI();
        roomView.clearSelectedElements();
        roomView.setSelectedElements(pastedItems);
        roomView.clearClipboard();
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
