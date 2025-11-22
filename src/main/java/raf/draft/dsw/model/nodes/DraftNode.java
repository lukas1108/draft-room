package raf.draft.dsw.model.nodes;

import raf.draft.dsw.controller.observer.IPublisher;

import java.util.Objects;

public abstract class DraftNode{
    // cvorovi u nasem stablu
    private DraftNode parent;
    private String name;
    private boolean toRemove = false; // sluzi da bi ProjectView znao da li treba da ukloni prosledjeni cvor

    public DraftNode(DraftNode parent, String name) {
        this.parent = parent;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public DraftNode getParent() {
        return parent;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DraftNode draftNode = (DraftNode) o;
        return Objects.equals(parent, draftNode.parent) && Objects.equals(name, draftNode.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(parent, name);
    }

    public boolean isToRemove() {
        return toRemove;
    }

    public void setToRemove(boolean toRemove) {
        this.toRemove = toRemove;
    }
}