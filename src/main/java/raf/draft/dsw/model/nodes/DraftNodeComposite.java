package raf.draft.dsw.model.nodes;

import java.util.ArrayList;
import java.util.List;

public abstract class DraftNodeComposite extends DraftNode {
    // nasledjuje DraftNode i ima njegova polja
    // tip cvora koji moze imati decu (svi osim Room-a jer je on leaf)
    private List<DraftNode> children;

    public DraftNodeComposite(DraftNode parent, String name) {
        super(parent, name);
        children = new ArrayList<>();
    }

    public DraftNodeComposite(DraftNode parent, String name, List<DraftNode> children){
        super(parent, name);
        this.children = children;
    }

    //ne znam gdje ovo getChildByName da stavimo al pominjano je
    //na vjezbama u subotu 26. oktobra
    public DraftNode getChildByName(String name){
        for(DraftNode child : this.children){
            if(name.equals(child.getName())){
                return child;
            }
        }
        return null;
    }

    // metoda koju mora da implementira svako ko nasledjuje ovu klasu:
    public abstract void addChild(DraftNode child);

    // nema potrebne da ovo bude apstraktna jer je svuda ista
    public void removeChild(DraftNode child) {
        if(children.contains(child)) {
            children.remove(child);
        }  // uklanja čvor iz liste dece
    }


    public List<DraftNode> getChildren() {
        return children;
    }

}