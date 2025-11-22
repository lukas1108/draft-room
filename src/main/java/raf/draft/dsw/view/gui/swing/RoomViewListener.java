package raf.draft.dsw.view.gui.swing;

import com.sun.tools.javac.Main;

import java.awt.*;
import java.awt.event.*;

public class RoomViewListener implements MouseListener, MouseMotionListener, MouseWheelListener {
    private RoomView roomView;
    public RoomViewListener(RoomView roomView) {
        this.roomView = roomView;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        MainFrame.getInstance().getProjectView().getStateManager().getCurrentState().misKliknut(e, this.roomView);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        roomView.setDragStart(e.getPoint());
        MainFrame.getInstance().getProjectView().getStateManager().getCurrentState().misZadrzan(e, this.roomView);

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        roomView.setDragStart(null);
        roomView.setSelectionRectangle(null); // Brisanje pravougaonika
        MainFrame.getInstance().getProjectView().getStateManager().getCurrentState().misOtpusten(e, this.roomView);
    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    @Override
    public void mouseDragged(MouseEvent e) {
        MainFrame.getInstance().getProjectView().getStateManager().getCurrentState().misPrevucen(e, roomView);
    }

    @Override
    public void mouseMoved(MouseEvent e) {

    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        MainFrame.getInstance().getProjectView().getStateManager().getCurrentState().misZakotrljan(e, this.roomView);

    }
}
