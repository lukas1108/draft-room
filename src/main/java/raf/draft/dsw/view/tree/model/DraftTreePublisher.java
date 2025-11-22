package raf.draft.dsw.view.tree.model;

import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;

import java.util.ArrayList;
import java.util.List;

public class DraftTreePublisher implements IPublisher {
    // preko njega se publishuju sve promene koje se dese na tree-u
    private List<ISubscriber> subscribers = new ArrayList<>();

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

    public List<ISubscriber> getSubscribers() {
        return subscribers;
    }
}