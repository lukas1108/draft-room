package raf.draft.dsw.view.userdialog;

import raf.draft.dsw.model.messages.MessageType;

import javax.swing.*;
import java.awt.*;

public class UserDialog {
    // klasa koja sluzi za interakcije sa korisnikom preko option pane-ova prilikom dodavanja elemenata

    /// confirm dijalog
    public static int showConfirmDialog(Component component, Object textFieldOrMessage, String title, UserDialogType type) {
        int optionType;
        switch (type) {
            case CONFIRM: optionType = JOptionPane.OK_CANCEL_OPTION; break;
            case YESNO: optionType = JOptionPane.YES_NO_OPTION; break;
            default: optionType = JOptionPane.DEFAULT_OPTION; break;
        }
        return JOptionPane.showConfirmDialog(component, textFieldOrMessage, title, optionType);
    }
    // option dijalog
    public static int showOptionDialog(String message, String title, String[] options){
        return JOptionPane.showOptionDialog(null, message, title, JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
    }

    /// dijalog sa porukom - koristi se za MessageGenerator
    public static void showMessageDialog(String message, String title, MessageType messageType) {
        int messageTypeInt;
        switch (messageType) {
            case GRESKA: messageTypeInt = JOptionPane.ERROR_MESSAGE;break;
            case UPOZORENJE: messageTypeInt = JOptionPane.WARNING_MESSAGE;break;
            case OBAVESTENJE:
            default: messageTypeInt = JOptionPane.INFORMATION_MESSAGE;break;
        }
        JOptionPane.showMessageDialog(null, message, title, messageTypeInt);
    }

    public static double getUserInput(String message, double defaultValue) {
        String input = JOptionPane.showInputDialog(message);
        if (input != null && !input.isEmpty()) {
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid input, using default value.");
            }
        }
        return defaultValue;
    }

    // dijalog za dimenzije elemenata
    public static Dimension getElementDimensions(String title) {
        JTextField widthField = new JTextField(5);
        widthField.setText("50"); // defaultni tekst da bude 50
        JTextField heightField = new JTextField(5);
        heightField.setText("50"); // defaultni tekst da bude 50
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Širina (cm):"));
        inputPanel.add(widthField);
        inputPanel.add(Box.createHorizontalStrut(15)); // Da opcije budu odvojene
        inputPanel.add(new JLabel("Visina (cm):"));
        inputPanel.add(heightField);

        int result = JOptionPane.showConfirmDialog(null, inputPanel, title, JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                int width = Integer.parseInt(widthField.getText());
                int height = Integer.parseInt(heightField.getText());
                if (width <= 0 || height <= 0) {
                    throw new NumberFormatException("Dimenzije moraju biti pozitivne.");
                }
                return new Dimension(width, height);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Molimo unesite validne pozitivne brojeve za dimenzije.", "Greška", JOptionPane.ERROR_MESSAGE);
            }
        }
        return null;
    }

}
