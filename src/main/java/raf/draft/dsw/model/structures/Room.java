package raf.draft.dsw.model.structures;

import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.elements.RoomElement;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.view.painters.ElementPainter;

import java.awt.Color; // Import za Color
import java.util.ArrayList;
import java.util.List;

import static raf.draft.dsw.view.gui.swing.RoomView.CM_TO_PIXEL;

public class Room extends DraftNodeComposite implements IPublisher {
    private Color color; // polje za boju, koriste ga sobe koje nisu deo buildinga jer iz njega ne nasledjuju boju
    private boolean colorSet; // indikator za to da li je boja postavljena
    private double widthCm; // Sirina u centrimetrima
    private double heightCm; // Visina u centrimetrima
    private List<ISubscriber> subscribers = new ArrayList<>();

    public Room(DraftNode parent, String name) {
        super(parent, name);
        this.colorSet = false; // incijalno false
    }
    @Override
    public void addSubscriber(ISubscriber subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void removeSubscriber(ISubscriber subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers(Object data) {
        for (ISubscriber subscriber : subscribers) {
            subscriber.update(data);
        }
    }

    @Override
    public void addChild(DraftNode child) {
        if(child != null){
            // dodavanje u children
            if(!this.getChildren().contains(child)) {
                this.getChildren().add(child);
            }
        }
    }
    public void removeChild(RoomElement element) {
        getChildren().remove(element);
    }

    @Override
    public void setName(String name) {
        super.setName(name);
        notifySubscribers(name); // obavestava subscribere (RoomViews) da je ime promenjeno
    }

    public double getWidthCm() {
        return widthCm;
    }

    public double getHeightCm() {
        return heightCm;
    }
    public int getWidthInPixels() {
        return (int) (widthCm * CM_TO_PIXEL);
    }

    public int getHeightInPixels() {
        return (int) (heightCm * CM_TO_PIXEL);
    }

    public Color getColor() {
        return color;
    }

    public void setWidthCm(double widthCm) {
        this.widthCm = widthCm;
    }

    public void setHeightCm(double heightCm) {
        this.heightCm = heightCm;
    }

    public void setColor(Color color) {
        this.color = color;
        this.colorSet = true; // obeležava da je boja postavljena
    }

    public boolean isColorSet() {
        return colorSet;
    }


}
