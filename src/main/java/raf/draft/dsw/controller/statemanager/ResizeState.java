package raf.draft.dsw.controller.statemanager;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.controller.statemanager.State;
import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.view.gui.swing.RoomView;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.util.HashMap;
import java.util.Map;

public class ResizeState implements State {

    private RoomElement resizingElement = null;
    private Point initialMousePosition = null;
    private Map<RoomElement, Dimension> originalSizes = new HashMap<>();

    @Override
    public void misKliknut(MouseEvent e, RoomView roomView) {

        if(!roomView.isDrawn()){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Please use Edit Room to draw the room rectangle before performing other operations", MessageType.GRESKA);
            return;
        }
        if (roomView.getSelectedElements().isEmpty()) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                    "Select the element that you want to resize", MessageType.OBAVESTENJE);
        }
    }

    @Override
    public void misPrevucen(MouseEvent e, RoomView roomView) {
        Point dragPointScene = roomView.translateMouseToScene(e.getPoint());

        if (resizingElement == null) {
            // Proveravamo da li je korisnik počeo prevlačenje iz donjeg desnog ugla nekog elementa
            for (RoomElement element : roomView.getSelectedElements()) {
                Rectangle resizeArea = new Rectangle(
                        element.getPosition().x + element.getSize().width - 15,
                        element.getPosition().y + element.getSize().height - 15,
                        15, 15
                );

                if (resizeArea.contains(dragPointScene)) {
                    resizingElement = element;
                    initialMousePosition = dragPointScene;
                    originalSizes.put(element, new Dimension(element.getSize()));
                    break;
                }
            }
        }

        if (resizingElement != null && initialMousePosition != null) {
            // racunanje pomeraja misa i novih dimenzija
            int dx = dragPointScene.x - initialMousePosition.x;
            int dy = dragPointScene.y - initialMousePosition.y;
            int newWidth = resizingElement.getSize().width + dx;
            int newHeight = resizingElement.getSize().height + dy;

            // podesavanje minimalne velicine
            newWidth = Math.max(10, newWidth);
            newHeight = Math.max(10, newHeight);

            // granice sobe
            Rectangle roomBounds = new Rectangle(
                    roomView.getXcoord(),
                    roomView.getYcoord(),
                    roomView.getDimensions().width,
                    roomView.getDimensions().height
            );

            // ogranicenje da elementi ne smeju da se povecaju van sobe
            newWidth = Math.min(newWidth, roomBounds.width - (resizingElement.getPosition().x - roomBounds.x));
            newHeight = Math.min(newHeight, roomBounds.height - (resizingElement.getPosition().y - roomBounds.y));

            // azuriranje dimenzije elemenata
            resizingElement.setSize(new Dimension(newWidth, newHeight));

            // postavljanje nove pocetne tacke
            initialMousePosition = dragPointScene;

            roomView.repaint();
        }
    }

    @Override
    public void misOtpusten(MouseEvent e, RoomView roomView) {
        if (resizingElement != null) {
            boolean overlapDetected = false;

            // provera preklapanja
            Rectangle resizingBounds = new Rectangle(
                    resizingElement.getPosition().x,
                    resizingElement.getPosition().y,
                    resizingElement.getSize().width,
                    resizingElement.getSize().height
            );

            for (DraftNode node : roomView.getRoom().getChildren()) {
                if (node instanceof RoomElement) {
                    RoomElement otherElement = (RoomElement) node;

                    if (otherElement != resizingElement) {
                        Rectangle otherBounds = new Rectangle(
                                otherElement.getPosition().x,
                                otherElement.getPosition().y,
                                otherElement.getSize().width,
                                otherElement.getSize().height
                        );

                        if (resizingBounds.intersects(otherBounds)) {
                            overlapDetected = true;
                            break;
                        }
                    }
                }
            }

            if (overlapDetected) {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                        "The size of an element cannot cause it to overlap another element.", MessageType.GRESKA);
                Dimension originalSize = originalSizes.get(resizingElement);
                if (originalSize != null) {
                    resizingElement.setSize(originalSize);
                }
            }

            resizingElement = null;
            originalSizes.clear();
            initialMousePosition = null;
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
