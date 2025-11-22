package raf.draft.dsw.controller.statemanager;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.view.gui.swing.RoomView;
import raf.draft.dsw.view.painters.ElementPainter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public class PaintState implements State {
    // bonus feature! :)
    @Override
    public void misKliknut(MouseEvent e, RoomView roomView) {

        if(!roomView.isDrawn()){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Please use Edit Room to draw the room rectangle before performing other operations", MessageType.GRESKA);
            return;
        }

        // nazivi i boje
        String[] colorNames = {"Red", "Orange", "Yellow", "Green", "Light Blue", "Blue", "Dark Blue", "Purple", "Pink", "Brown", "Light Gray", "Dark Gray", "White"};
        Color[] colors = {
                new Color(139, 0, 0),
                new Color(168, 88, 10),
                new Color(204, 204, 0),
                new Color(46, 154, 46),
                new Color(30, 134, 199),
                new Color(37, 37, 150),
                new Color(0, 0, 102),
                new Color(99, 28, 143),
                new Color(199, 63, 127),
                new Color(160, 82, 45),
                new Color(153, 153, 153),
                new Color(96, 96, 96),
                Color.WHITE
        };

        // prozor za dijalog
        JDialog dialog = new JDialog();
        dialog.setTitle("Choose a Color");
        dialog.setSize(300, 85);
        dialog.setLayout(new FlowLayout());
        dialog.setModal(true);

        JLabel label = new JLabel("Select a color:");
        JComboBox<String> comboBox = new JComboBox<>(colorNames);

        JButton applyButton = new JButton("Apply");

        applyButton.addActionListener(actionEvent -> {
            int selectedIndex = comboBox.getSelectedIndex();
            if (selectedIndex != -1) {
                if(roomView.getSelectedElements().isEmpty()){
                    roomView.setBaseColor(colors[selectedIndex]);
                }
                else {
                    for (ElementPainter painters : roomView.getPainters()) {
                        if (painters.getElement().isSelected()) {
                            painters.setBaseColor(colors[selectedIndex]);
                        }
                    }
                }
            }
            dialog.dispose();
        });

        dialog.add(label);
        dialog.add(comboBox);
        dialog.add(applyButton);
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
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
