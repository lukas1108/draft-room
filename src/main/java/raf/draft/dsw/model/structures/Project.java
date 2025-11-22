package raf.draft.dsw.model.structures;

import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.util.ArrayList;
import java.util.List;

public class Project extends DraftNodeComposite implements IPublisher {
    private String projectName;
    private String author;
    private String path;
    private List<ISubscriber> subscribers = new ArrayList<>();

    public Project(DraftNode parent, String name) {
        super(parent, name);
    }

    @Override
    public void addChild(DraftNode child) {
        //moze da ima building i room
        if(child != null && child instanceof Building){
            Building b = (Building) child;

            if(!this.getChildren().contains(b)){
                this.getChildren().add(b);
            }
        }

        if(child != null && child instanceof Room){
            Room r = (Room) child;

            if(!this.getChildren().contains(r)){
                this.getChildren().add(r);
            }
        }
    }

    public List<Room> getRooms() {
        List<Room> rooms = new ArrayList<>();
        for (DraftNode child : this.getChildren()) {
            if (child instanceof Room) {
                rooms.add((Room) child);
            }
        }
        return rooms;
    }

    public List<Building> getBuildings() {
        List<Building> buildings = new ArrayList<>();
        for (DraftNode child : this.getChildren()) {
            if (child instanceof Building) {
                buildings.add((Building) child);
            }
        }
        return buildings;
    }
    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getAuthor() {
        return author;
    }

    public String getPath() {
        return path;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPath(String path) {
        this.path = path;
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
