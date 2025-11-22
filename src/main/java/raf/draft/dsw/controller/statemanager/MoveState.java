package raf.draft.dsw.controller.statemanager;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.controller.statemanager.State;
import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.view.gui.swing.RoomView;
import raf.draft.dsw.view.painters.ElementPainter;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.util.HashMap;
import java.util.Map;

public class MoveState implements State {

    private boolean isDragging = false;
    private Map<RoomElement, Point> originalPositions = new HashMap<>(); // originalne pozicije
    private boolean hasOutOfBoundsError = false;
    private boolean hasOverlapError = false;

    @Override
    public void misKliknut(MouseEvent e, RoomView roomView) {
        if(!roomView.isDrawn()){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Please use Edit Room to draw the room rectangle before performing other operations", MessageType.GRESKA);
            return;
        }

        roomView.setDragStart(roomView.translateMouseToScene(e.getPoint())); // pocetak prevlacenja
    }

    @Override
    public void misPrevucen(MouseEvent e, RoomView roomView) {
        Point dragEndScene = roomView.translateMouseToScene(e.getPoint()); // skaliranje misa u odnosu na zoom

        if (!isDragging) {
            isDragging = true;
            roomView.setDragStart(dragEndScene);

            // cuvanje originalnih pozicija elemenata
            if (!roomView.getSelectedElements().isEmpty() && originalPositions.isEmpty()) {
                for (RoomElement element : roomView.getSelectedElements()) {
                    originalPositions.put(element, new Point(element.getPosition()));
                }
            }
        }

        // izracunavanje pomeraja
        int dx = dragEndScene.x - roomView.getDragStart().x;
        int dy = dragEndScene.y - roomView.getDragStart().y;

        if (!roomView.getSelectedElements().isEmpty()) {
            // Pomeranje selektovanih elemenata
            for (RoomElement element : roomView.getSelectedElements()) {
                Point newPosition = new Point(element.getPosition().x + dx, element.getPosition().y + dy);
                element.setPosition(newPosition);
            }
        } else {
            // Ako nema selektovanih elemenata, pomera se cela soba
            int newX = roomView.getXcoord() + dx;
            int newY = roomView.getYcoord() + dy;

            roomView.setXcoord(newX);
            roomView.setYcoord(newY);

            for (DraftNode dn : roomView.getRoom().getChildren()) {
                RoomElement element = (RoomElement) dn;
                Point newPosition = new Point(element.getPosition().x + dx, element.getPosition().y + dy);
                element.setPosition(newPosition);
            }
        }

        // azuriranje pocetne tacke
        roomView.setDragStart(dragEndScene);
        roomView.repaint();
    }

    @Override
    public void misOtpusten(MouseEvent e, RoomView roomView) {
        isDragging = false;
        roomView.setDragStart(null);

        if (!roomView.getSelectedElements().isEmpty()) {

            Rectangle roomBounds = new Rectangle(
                    roomView.getXcoord(),
                    roomView.getYcoord(),
                    roomView.getDimensions().width,
                    roomView.getDimensions().height
            );

            hasOutOfBoundsError = false;
            hasOverlapError = false;

            // proverava da li elementi nakon pomeranja izlaze iz sobe ili idu jedni preko drugih

            for (RoomElement element : roomView.getSelectedElements()) {
                Rectangle elementBounds = new Rectangle(element.getPosition(), element.getSize());

                if (!roomBounds.contains(elementBounds)) {
                    hasOutOfBoundsError = true;
                }

                for (ElementPainter painter : roomView.getPainters()) {
                    RoomElement otherElement = painter.getElement();
                    if (otherElement != null && otherElement != element) {
                        Rectangle otherBounds = new Rectangle(otherElement.getPosition(), otherElement.getSize());
                        if (elementBounds.intersects(otherBounds)) {
                            hasOverlapError = true;
                            break;
                        }
                    }
                }

                if (hasOutOfBoundsError || hasOverlapError) {
                    break;
                }
            }

            // ako postoji greska
            if (hasOutOfBoundsError || hasOverlapError) {
                if (hasOutOfBoundsError) {
                    ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                            "You cannot place elements outside the room boundaries.", MessageType.GRESKA);
                }
                if (hasOverlapError) {
                    ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                            "You cannot place elements over existing elements.", MessageType.GRESKA);
                }

                // vracanje svih selektovanih elemenata na originalne pozicije
                for (RoomElement element : roomView.getSelectedElements()) {
                    Point originalPosition = originalPositions.get(element);
                    if (originalPosition != null) {
                        element.setPosition(originalPosition);
                    }
                }
            } else {
                // lepljenje elemenata za ivice - ako nema greske
                for (RoomElement element : roomView.getSelectedElements()) {
                    roomView.snapToEdge(element);
                }
            }

            // praznjenje mape originalnih pozicija
            originalPositions.clear();
            roomView.repaint();
        }
    }

    @Override
    public void misZadrzan(MouseEvent e, RoomView roomView) {
        if(!roomView.isDrawn()){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Please use Edit Room to draw the room rectangle before performing other operations", MessageType.GRESKA);
        }
    }

    @Override
    public void misZakotrljan(MouseWheelEvent e, RoomView roomView) {
    }
}
