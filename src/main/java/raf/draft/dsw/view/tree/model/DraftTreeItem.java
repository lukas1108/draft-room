package raf.draft.dsw.view.tree.model;

import raf.draft.dsw.model.nodes.DraftNode;

import javax.swing.tree.DefaultMutableTreeNode;


public class DraftTreeItem extends DefaultMutableTreeNode {
    // klasa za vizuelni prikaz čvora u stablu
    private DraftNode draftNode;

    public DraftTreeItem(DraftNode nodeModel) {
        this.draftNode = nodeModel;
    }

    // metoda vraća ime čvora za prikaz u stablu
    @Override
    public String toString() {
        return draftNode.getName();
    }

    // metoda za ažuriranje imena čvora
    public void setName(String name) {
        this.draftNode.setName(name);
    }

    // metoda za dohvatanje tog čvora
    public DraftNode getDraftNode() {
        return draftNode;
    }
}