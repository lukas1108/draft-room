package raf.draft.dsw.model.structures;

import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

public class ProjectExplorer extends DraftNodeComposite {

    public ProjectExplorer(String name) {
        // on je na vrhu hijerarhije, stoga stavljamo da nema parenta
        super(null, name);
    }

    @Override
    public void addChild(DraftNode child) {
        if(child != null && child instanceof Project){
            Project p = (Project) child;

            if(!this.getChildren().contains(p)){
                this.getChildren().add(p);
            }
        }
    }
}
