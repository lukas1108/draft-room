package raf.draft.dsw.model.repository;

import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.view.tree.model.DraftTreeFactory;

public class DraftExplorerImplementation implements DraftRepository{
    // sluzi za dohvatanje roota od stabla i instanciranje factory

    private ProjectExplorer projectExplorer;
    private DraftTreeFactory factory;

    public DraftExplorerImplementation() {
        this.projectExplorer = new ProjectExplorer("My Project Explorer");
        this.factory = new DraftTreeFactory();
    }

    @Override
    public ProjectExplorer getRoot() {
        return projectExplorer;
    }

    public DraftTreeFactory getFactory() {
        return factory;
    }
}
