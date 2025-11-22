package raf.draft.dsw.controller.statemanager;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.controller.statemanager.State;
import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.view.gui.swing.RoomView;
import raf.draft.dsw.view.painters.ElementPainter;

import java.awt.*;
import java.awt.event.MouseEvent;

import java.awt.event.MouseWheelEvent;
import java.util.ArrayList;
import java.util.List;

public class SelectState implements State {

    @Override
    public void misKliknut(MouseEvent e, RoomView roomView) {

        if(!roomView.isDrawn()){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Please use Edit Room to draw the room rectangle before performing other operations", MessageType.GRESKA);
            return;
        }

        // transformisanje tacke klika
        Point transformedPoint = roomView.translateMouseToScene(e.getPoint());
        System.out.println("Klik u scene koordinatama: " + transformedPoint);

        Room room = roomView.getRoom();
        if (room == null) return;

        List<RoomElement> selected = new ArrayList<>();

        // proverava da li je klik unutar granica nekog elementa
        for (DraftNode dn : room.getChildren()) {
            RoomElement element = (RoomElement) dn;

            // Kreiramo pravougaonik granica elementa u scene koordinatama
            Rectangle elementBounds = new Rectangle(element.getPosition(), element.getSize());
            if (elementBounds.contains(transformedPoint)) {
                element.setSelected(true);
                selected.add(element);
            } else {
                element.setSelected(false);
            }
        }

        roomView.setSelectedElements(selected);
        roomView.repaint();
    }

    @Override
    public void misZadrzan(MouseEvent e, RoomView roomView) {
        if(!roomView.isDrawn()){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Please use Edit Room to draw the room rectangle before performing other operations", MessageType.GRESKA);
        }
    }

    @Override
    public void misPrevucen(MouseEvent e, RoomView roomView) {
        if (roomView.getDragStart() != null) {

            Point dragStart = roomView.translateMouseToScene(roomView.getDragStart());
            Point dragEnd = roomView.translateMouseToScene(e.getPoint());

            // kreiranje pravougaonika selekcije
            int rectX = Math.min(dragStart.x, dragEnd.x);
            int rectY = Math.min(dragStart.y, dragEnd.y);
            int rectWidth = Math.abs(dragStart.x - dragEnd.x);
            int rectHeight = Math.abs(dragStart.y - dragEnd.y);
            roomView.setSelectionRectangle(new Rectangle(rectX, rectY, rectWidth, rectHeight));

            List<RoomElement> selected = new ArrayList<>();

            // prolazi kroz sve elemente i proverava da li se preklapaju sa selekcionim pravougaonikom
            for (DraftNode dn : roomView.getRoom().getChildren()) {
                RoomElement element = (RoomElement) dn;
                Rectangle elementBounds = new Rectangle(element.getPosition(), element.getSize());

                if (roomView.getSelectionRectangle().intersects(elementBounds)) {
                    element.setSelected(true);
                    selected.add(element);
                } else {
                    element.setSelected(false);
                }
            }

            roomView.setSelectedElements(selected);
            roomView.repaint();
        }
    }

    @Override
    public void misOtpusten(MouseEvent e, RoomView roomView) {
        // brise plavi selekcioni pravougaonik
        roomView.setSelectionRectangle(null);
        roomView.repaint();
    }

    @Override
    public void misZakotrljan(MouseWheelEvent e, RoomView roomView) {
    }
}
