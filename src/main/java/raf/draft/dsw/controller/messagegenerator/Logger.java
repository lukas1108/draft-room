package raf.draft.dsw.controller.messagegenerator;

import raf.draft.dsw.controller.observer.ISubscriber;

public abstract class Logger implements ISubscriber {
    // logger je subscriber, postoje dve vrste loggera: Console i File

    // promenili smo da logger ne bude interfejs nego apstraktna klasa, da bi oba loggera mogla da nasledjuju type
    protected String type;

    public String getType() {
        return type;
    }
}
