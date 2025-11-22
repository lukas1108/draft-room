package raf.draft.dsw.controller.statemanager;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.view.gui.swing.RoomView;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public class EditRoomState implements State {

    @Override
    public void misKliknut(MouseEvent e, RoomView roomView) {

        if(roomView.isDrawn()){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("You already set up the room dimensions", MessageType.GRESKA);
        }

        else {

            // panel za unos dimenzija
            JPanel panel = new JPanel(new GridLayout(2, 2));
            panel.add(new JLabel("Enter width in cm:"));
            JTextField widthField = new JTextField("400");  // Podrazumevana širina 400
            panel.add(widthField);
            panel.add(new JLabel("Enter height in cm:"));
            JTextField heightField = new JTextField("300");  // Podrazumevana visina 300
            panel.add(heightField);
            int option = JOptionPane.showConfirmDialog(null, panel, "Enter Room Dimensions", JOptionPane.OK_CANCEL_OPTION);

            if (option == JOptionPane.OK_OPTION) {
                try {

                    // podesavanje dimenzija i pozicije sobe
                    double width = Double.parseDouble(widthField.getText());
                    double height = Double.parseDouble(heightField.getText());

                    roomView.getRoom().setWidthCm(width);
                    roomView.getRoom().setHeightCm(height);

                    Dimension dimensions = roomView.getScaledDimensions();
                    int x = (roomView.getWidth() - dimensions.width) / 2;
                    int y = (roomView.getHeight() - dimensions.height) / 2;
                    x = Math.max(x, 0); // ako su dobijene dimenzije manje, stavice ga na 0
                    y = Math.max(y, 0); // da ne bi otislo izvan view-a

                    roomView.setXcoord(x);
                    roomView.setYcoord(y);
                    roomView.setDimensions(dimensions);

                    roomView.setDrawn(true);
                    roomView.repaint();

                } catch (Exception ex) {
                    ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Invalid input", MessageType.UPOZORENJE);
                }
            }
        }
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
