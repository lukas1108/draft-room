package raf.draft.dsw.controller.statemanager;

import raf.draft.dsw.view.gui.swing.RoomView;

import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public interface State {

    void misKliknut(MouseEvent e, RoomView roomView); // mouseClicked
    void misOtpusten(MouseEvent e, RoomView roomView); // mouseReleased
    void misZadrzan(MouseEvent e, RoomView roomView); // mousePressed
    void misPrevucen(MouseEvent e, RoomView roomView); // mouseDragged
    void misZakotrljan(MouseWheelEvent e, RoomView roomView); // mouseWheelMoved

}
