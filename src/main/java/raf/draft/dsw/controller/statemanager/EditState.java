package raf.draft.dsw.controller.statemanager;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.controller.messagegenerator.MessageGenerator;
import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.gui.swing.RoomView;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public class EditState implements State {

    @Override
    public void misKliknut(MouseEvent e, RoomView roomView) {

        if(!roomView.isDrawn()){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Please use Edit Room to draw the room rectangle before performing other operations", MessageType.GRESKA);
            return;
        }

        if (roomView.getSelectedElements().isEmpty()) {
            // Ako nema selektovanih elemenata, prikazujemo poruku i izlazimo iz metode
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                    "Select the element you want to edit", MessageType.OBAVESTENJE);
            return;
        }

        // transformisanje pozicije misa u odnosu na zoom
        Point transformedPoint = roomView.translateMouseToScene(e.getPoint());
        System.out.println("Transformisana tačka: " + transformedPoint);

        // prolazi kroz elemente i gleda da li je kliknuto na element
        for (RoomElement element : roomView.getSelectedElements()) {
            Rectangle elementBounds = new Rectangle(
                    element.getPosition().x,
                    element.getPosition().y,
                    element.getSize().width,
                    element.getSize().height
            );
            if (elementBounds.contains(transformedPoint)) {
                openEditDialog(element, roomView);
                return;
            }
        }
    }

    private void openEditDialog(RoomElement element, RoomView roomView) {

        //pravljenje prozora
        JDialog dialog = new JDialog((Frame) null, "Edit Element", true);
        dialog.setSize(300, 175);
        dialog.setLayout(new BorderLayout(0, 0));
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // text fieldovi
        JTextField nameField = new JTextField(element.getName(), 15);
        JTextField widthField = new JTextField(String.valueOf(unscaleValue(element.getSize().width, roomView.getRoomScale())), 15);
        JTextField heightField = new JTextField(String.valueOf(unscaleValue(element.getSize().height, roomView.getRoomScale())), 15);

        // labeli
        inputPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        inputPanel.add(nameField, gbc);
        gbc.gridx = 0;
        gbc.gridy++;
        inputPanel.add(new JLabel("Width:"), gbc);
        gbc.gridx = 1;
        inputPanel.add(widthField, gbc);
        gbc.gridx = 0;
        gbc.gridy++;
        inputPanel.add(new JLabel("Height:"), gbc);
        gbc.gridx = 1;
        inputPanel.add(heightField, gbc);

        // button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0)); // No horizontal or vertical space

        // dugme za rotaciju u levo
        JButton rotateLeftButton = new JButton("Rotate Left");
        rotateLeftButton.addActionListener(e -> {
            rotateSelectedElement(roomView, -1, element); // Rotate left
        });

        // dugme za rotaciju u desno
        JButton rotateRightButton = new JButton("Rotate Right");
        rotateRightButton.addActionListener(e -> {
            rotateSelectedElement(roomView, 1, element); // Rotate right
        });

        // dodavanje na button panel
        buttonPanel.add(rotateLeftButton);
        buttonPanel.add(rotateRightButton);

        // OK dugme
        JPanel okButtonPanel = new JPanel();
        okButtonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0)); // No horizontal or vertical space
        JButton okButton = new JButton("OK");

        // sta sve treba da radi OK dugme
        okButton.addActionListener(e -> {

            // promena imena
            String newName = nameField.getText();
            if (!newName.equals(element.getName())) {
                element.setName(newName);
            }

            // promena sirine
            try {
                int inputWidth = Integer.parseInt(widthField.getText());
                int scaledWidth = scaleValue(inputWidth, roomView.getRoomScale());

                Point currentPosition = element.getPosition();
                Dimension currentSize = element.getSize();
                Dimension newSize = new Dimension(scaledWidth, currentSize.height);

                boolean outOfBounds = isOutOfBounds(currentPosition, newSize, roomView);

                // da li se preklapa sa drugim elementima ili prozorom
                boolean overlap = false;
                for (DraftNode dn : roomView.getRoom().getChildren()) {
                    RoomElement otherElement = (RoomElement) dn;
                    if (otherElement != element && isOverlapping(currentPosition, newSize, otherElement)) {
                        overlap = true;
                        break;
                    }
                }

                if (outOfBounds || overlap) {
                    String message = overlap
                            ? "The element overlaps with another element after changing the width."
                            : "The element goes out of the room bounds after changing the width.";
                    ApplicationFramework.getInstance().getMessageGenerator().generateMessage(message, MessageType.GRESKA);
                } else {
                    element.setSize(newSize);
                    roomView.repaint();
                }
            } catch (NumberFormatException ex) {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Invalid width entry", MessageType.GRESKA);
            }

            // promena visine
            try {
                int inputHeight = Integer.parseInt(heightField.getText());
                int scaledHeight = scaleValue(inputHeight, roomView.getRoomScale());

                Point currentPosition = element.getPosition();
                Dimension currentSize = element.getSize();
                Dimension newSize = new Dimension(currentSize.width, scaledHeight);

                boolean outOfBounds = isOutOfBounds(currentPosition, newSize, roomView);

                boolean overlap = false;
                for (DraftNode dn : roomView.getRoom().getChildren()) {
                    RoomElement otherElement = (RoomElement) dn;
                    if (otherElement != element && isOverlapping(currentPosition, newSize, otherElement)) {
                        overlap = true;
                        break;
                    }
                }

                if (outOfBounds || overlap) {
                    String message = overlap
                            ? "Element overlaps another element after height change."
                            : "Element goes outside the room boundaries after height change.";
                    ApplicationFramework.getInstance().getMessageGenerator().generateMessage(message, MessageType.GRESKA);
                } else {
                    element.setSize(newSize);
                    roomView.repaint();
                }
            } catch (NumberFormatException ex) {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Invalid height entry.", MessageType.GRESKA);
            }

            roomView.repaint();
            MainFrame.getInstance().getDraftTree().refreshTree();
            dialog.dispose();
        });

        okButtonPanel.add(okButton);

        dialog.add(inputPanel, BorderLayout.NORTH);
        dialog.add(buttonPanel, BorderLayout.CENTER);
        dialog.add(okButtonPanel, BorderLayout.SOUTH);

        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);

    }

    private void rotateSelectedElement(RoomView roomView, int direction, RoomElement element) {

        int currentRotation = element.getRotateRatio();


        int newRotation = (currentRotation + direction) % 4;
        if (newRotation < 0) {
            newRotation += 4;
        }

        // Dimenzije pre i posle rotacije
        Dimension originalSize = element.getSize();
        Dimension rotatedSize = new Dimension(originalSize.height, originalSize.width);

        // Preračunavanje pozicije kako bi element ostao centriran
        Point originalPosition = element.getPosition();
        Point rotatedPosition = new Point(
                originalPosition.x + (originalSize.width - rotatedSize.width) / 2,
                originalPosition.y + (originalSize.height - rotatedSize.height) / 2
        );

        // Provera da li je rotirani element unutar granica sobe
        if (isOutOfBounds(rotatedPosition, rotatedSize, roomView)) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                    "Element goes outside the room boundaries after rotation.",
                    MessageType.GRESKA
            );
            return;
        }

        // Provera preklapanja sa drugim elementima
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
            return;
        }

        // Ako nema problema, primeni novu rotaciju, dimenzije i poziciju
        element.setSize(rotatedSize);
        element.setPosition(rotatedPosition);
        element.setRotateRatio(newRotation);
        ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Selected element successfuly rotated", MessageType.OBAVESTENJE);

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

        return thisRect.intersects(otherRect);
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

    public static int scaleValue(double value, double scale) {
        int scaledValue = (int) (value * RoomView.CM_TO_PIXEL * scale);
        return scaledValue;
    }

    // obrnuto skaliranje - koristi se za placeholder za dimenzije u dijalogu
    public static int unscaleValue(int scaledValue, double scale) {
        double originalValue = scaledValue / (RoomView.CM_TO_PIXEL * scale);
        return (int) Math.ceil(originalValue);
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