package raf.draft.dsw.controller.statemanager;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.controller.statemanager.State;
import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.view.gui.swing.RoomView;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public class RotateState implements State {
    private boolean rotateLeft = false; // Indikator za rotaciju ulijevo
    private boolean rotateRight = false; // Indikator za rotaciju udesno

    @Override
    public void misKliknut(MouseEvent e, RoomView roomView) {

        if(!roomView.isDrawn()){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Please use Edit Room to draw the room rectangle before performing other operations", MessageType.GRESKA);
            return;
        }

        if (roomView.getSelectedElements().isEmpty()) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                    "Select the elements you want to rotate",
                    MessageType.OBAVESTENJE
            );
            return;
        }

        // biranje smera rotacije
        String[] options = {"Rotate Left", "Rotate Right"};
        int choice = JOptionPane.showOptionDialog(null, "Choose rotation direction:", "Rotate Element", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

        if (choice == 0) {
            rotateLeft = true;
        } else if (choice == 1) {
            rotateRight = true;
        }

        if (rotateLeft) {
            rotateSelectedElements(roomView, -1);
        } else if (rotateRight) {
            rotateSelectedElements(roomView, 1);
        }

        // resetuje boolean vrednosti
        rotateLeft = false;
        rotateRight = false;
    }

    private void rotateSelectedElements(RoomView roomView, int direction) {
        for (RoomElement element : roomView.getSelectedElements()) {

            int currentRotation = element.getRotateRatio();

            // azuriranje rotacije (-1 za levo, 1 za desno)
            int newRotation = (currentRotation + direction) % 4; // ogranicenje 0-3
            if (newRotation < 0) {
                newRotation += 4;
            }

            // Dimenzije pre i posle rotacije
            Dimension originalSize = element.getSize();
            Dimension rotatedSize = new Dimension(originalSize.height, originalSize.width);

            int newWidth = originalSize.height;
            int newHeight = originalSize.width;

            // preracunavanje pozicije da bi element ostao rotiran
            Point originalPosition = element.getPosition();
            Point rotatedPosition = new Point(
                    originalPosition.x + (originalSize.width - rotatedSize.width) / 2,
                    originalPosition.y + (originalSize.height - rotatedSize.height) / 2
            );

            // provera da li je rotirani element unutar granica sobe
            if (isOutOfBounds(rotatedPosition, rotatedSize, roomView)) {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                        "Element goes outside the room boundaries after rotation.",
                        MessageType.GRESKA
                );
                continue;
            }

            // provera preklapanja
            boolean overlap = false;
            for (DraftNode dn : roomView.getRoom().getChildren()) {
                RoomElement otherElement = (RoomElement) dn;
                if (otherElement != element && isOverlapping(rotatedPosition, rotatedSize, otherElement)) {
                    overlap = true;
                    break;
                }
            }

            if (overlap) {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                        "Element overlaps another element after rotation.",
                        MessageType.GRESKA
                );
                continue;
            }

            element.setSize(rotatedSize);
            element.setPosition(rotatedPosition);
            element.setRotateRatio(newRotation);
        }

        roomView.repaint();
    }

    private boolean isOverlapping(Point position, Dimension size, RoomElement otherElement) {
        Rectangle thisRect = new Rectangle(position.x, position.y, size.width, size.height);
        Rectangle otherRect = new Rectangle(
                otherElement.getPosition().x,
                otherElement.getPosition().y,
                otherElement.getSize().width,
                otherElement.getSize().height
        );

        return thisRect.intersects(otherRect); // Vraća true ako se preklapaju
    }

    private boolean isOutOfBounds(Point position, Dimension size, RoomView roomView) {
        Rectangle roomBounds = new Rectangle(
                roomView.getXcoord(),
                roomView.getYcoord(),
                roomView.getDimensions().width,
                roomView.getDimensions().height
        );

        Rectangle elementBounds = new Rectangle(position.x, position.y, size.width, size.height);

        return !roomBounds.contains(elementBounds);
    }

    @Override
    public void misOtpusten(MouseEvent e, RoomView roomView) {}

    @Override
    public void misZadrzan(MouseEvent e, RoomView roomView) {}

    @Override
    public void misPrevucen(MouseEvent e, RoomView roomView) {}

    @Override
    public void misZakotrljan(MouseWheelEvent e, RoomView roomView) {}
}
