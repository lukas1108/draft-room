package raf.draft.dsw.controller.statemanager;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.controller.statemanager.State;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.view.gui.swing.RoomView;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public class ZoomState implements State {

    @Override
    public void misZakotrljan(MouseWheelEvent e, RoomView roomView) {

        if(!roomView.isDrawn()){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Please use Edit Room to draw the room rectangle before performing other operations", MessageType.GRESKA);
            return;
        }

        double scaleFactor = (e.getWheelRotation() < 0) ? 1.1 : 0.9;
        Point mousePoint = e.getPoint();

        roomView.updateTransform(scaleFactor, mousePoint);
    }

    @Override
    public void misKliknut(MouseEvent e, RoomView roomView) {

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


}
