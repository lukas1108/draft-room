package raf.draft.dsw.model.structures;

import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Building extends DraftNodeComposite implements IPublisher {

    private Color color; // sluzi za bojenje tabova svih soba koje se nalaze u njemu
    private List<ISubscriber> subscribers = new ArrayList<>();


    public Building(DraftNode parent, String name) {
        super(parent, name);
        this.color = generateRandomColor(); // postavljamo random boju
    }

    public Building(DraftNode parent, String name, List<DraftNode> children) {
        super(parent, name, children);
        this.color = generateRandomColor();
    }

    private Color generateRandomColor() {
        Random rand = new Random();
        // stavio sam da daje boju izmedju 128-256 da bi bilo svetlije da moze uvek da se vidi tekst
        return new Color(127 + rand.nextInt(128), 127 + rand.nextInt(128), 127 + rand.nextInt(128));
    }

    @Override
    public void addChild(DraftNode child) {
        if(child != null && child instanceof Room){
            Room r = (Room) child;

            if(!this.getChildren().contains(r)){
                this.getChildren().add(r);
            }
        }
    }

    public List<Room> getRooms() {
        // vraca listu svih soba
        List<Room> rooms = new ArrayList<>();

        for (DraftNode child : getChildren()) {
            if (child instanceof Room) {
                rooms.add((Room) child);
            }

            else if (child instanceof Building) {
                rooms.addAll(((Building) child).getRooms()); // rekurzivno uzima roomove iz buildinga
            }
        }
        return rooms;
    }

    public Color getColor() {
        return color;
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
            subscriber.update(data.toString());
        }
    }
    @Override
    public void setName(String name){
        super.setName(name);
        notifySubscribers(name);
    }

}
