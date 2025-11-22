package raf.draft.dsw.controller.statemanager;

import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.model.elements.*;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.view.gui.swing.MainFrame;
import raf.draft.dsw.view.gui.swing.RoomView;
import raf.draft.dsw.view.painters.*;
import raf.draft.dsw.view.userdialog.UserDialog;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;

public class AddState implements State {

    private static ElementType type;
    private RoomElementFactory elementFactory;
    private PainterFactory painterFactory;

    public AddState() {
        this.elementFactory = new RoomElementFactory();
        this.painterFactory = new PainterFactory();
    }

    @Override
    public void misKliknut(MouseEvent e, RoomView roomView) {
        if(!roomView.isDrawn()){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Please use Edit Room to draw the room rectangle before performing other operations", MessageType.GRESKA);
            return;
        }

        Room room = roomView.getRoom();
        if (room == null) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                    "Select the room you want to add the element to.",
                    MessageType.GRESKA
            );
            return;
        }

        if (type == null) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                    "Select the element you want to add.",
                    MessageType.GRESKA
            );
            return;
        }

        // transformisanje misa u koordinate (u slucaju zumiranja)
        Point transformedPoint = roomView.translateMouseToScene(e.getPoint());

        // ako klik nije unutar sobe - greska
        if (!isPointInsideRoom(transformedPoint, roomView)) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                    "The element must be within the room boundaries.",
                    MessageType.GRESKA
            );
            return;
        }


        Dimension elementSize = UserDialog.getElementDimensions("Select element dimensions");
        if (elementSize == null) {
            return;
        }

        // skaliranje dimenzija
        double roomScale = roomView.getRoomScale();
        Dimension scaledDimension = new Dimension(
                (int) (elementSize.width * RoomView.CM_TO_PIXEL * roomScale),
                (int) (elementSize.height * RoomView.CM_TO_PIXEL * roomScale)
        );

        // Provera da li element ostaje unutar sobe
        if (!isInsideRoom(transformedPoint, scaledDimension, roomView)) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                    "The dimensions you entered for the new element go beyond the room's boundaries.",
                    MessageType.GRESKA
            );
            return;
        }

        // Provera preklapanja sa postojećim elementima
        for (DraftNode existingElement : room.getChildren()) {
            if (isOverlapping((RoomElement) existingElement, transformedPoint, scaledDimension)) {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                        "The dimensions you entered for the new element overlap with the existing element.",
                        MessageType.GRESKA
                );
                return;
            }
        }

        // Kreiraj element i painter
        RoomElement element = elementFactory.createElement(room, transformedPoint, scaledDimension, type, roomView);
        ElementPainter painter = painterFactory.createPainter(element);

        // Dodaj element u sobu i painter u RoomView
        room.addChild(element);
        roomView.addPainter(painter);
        MainFrame.getInstance().getDraftTree().addRoomElementToTree(room, element);

        painter.setElement(element);
        painter.setPainted(true);
        roomView.repaint();
    }

    private boolean isOverlapping(RoomElement existingElement, Point position, Dimension dimension) {
        // proverava da li se unesene dimenzije preklapaju sa nekim elementom
        Rectangle existingBounds = new Rectangle(existingElement.getPosition(), existingElement.getSize());
        Rectangle newBounds = new Rectangle(position, dimension);
        return existingBounds.intersects(newBounds);
    }

    private boolean isPointInsideRoom(Point point, RoomView roomView) {
        // Granice sobe
        Rectangle roomBounds = new Rectangle(
                roomView.getXcoord(),
                roomView.getYcoord(),
                roomView.getDimensions().width,
                roomView.getDimensions().height
        );

        return roomBounds.contains(point);
    }

    private boolean isInsideRoom(Point position, Dimension dimension, RoomView roomView) {
        // Granice sobe
        Rectangle roomBounds = new Rectangle(
                roomView.getXcoord(),
                roomView.getYcoord(),
                roomView.getDimensions().width,
                roomView.getDimensions().height
        );

        // Okvir novog elementa
        Rectangle elementBounds = new Rectangle(
                position.x,
                position.y,
                dimension.width,
                dimension.height
        );

        return roomBounds.contains(elementBounds);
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


    // metode koje sluze da bismo znali koji element dodajemo (na osnovu kliknutog paintera)

    public static void setBed() {
        type = ElementType.Bed;
    }

    public static void setBath() {
        type = ElementType.Bath;
    }

    public static void setBoiler() {
        type = ElementType.Boiler;
    }

    public static void setCloset() {
        type = ElementType.Closet;
    }

    public static void setDoor() {
        type = ElementType.Door;
    }

    public static void setSink() {
        type = ElementType.Sink;
    }

    public static void setTable() {
        type = ElementType.Table;
    }

    public static void setToilet() {
        type = ElementType.Toilet;
    }

    public static void setWashingMachine() {
        type = ElementType.WashingMachine;
    }

}
