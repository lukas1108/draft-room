package raf.draft.dsw.controller.actions.actionmanager;

import raf.draft.dsw.controller.actions.elementactions.*;
import raf.draft.dsw.controller.actions.other.*;
import raf.draft.dsw.controller.actions.stateactions.*;
import raf.draft.dsw.view.tree.controller.DraftTree;

public class ActionManager {
    /// sadrzi instance svih akcija koje aplikacija koristi
    private NewNodeAction newNodeAction;
    private RenameAction renameAction;
    private SetAuthorAction setAuthorAction;
    private SetPathAction setPathAction;
    private RemoveNodeAction removeNodeAction;
    private ExitAction exitAction;
    private AboutUsAction aboutUsAction;
    private AddAction addAction;
    private SelectAction selectAction;
    private ResizeAction resizeAction;
    private RotateAction rotateAction;
    private CopyAction copyAction;
    private PasteAction pasteAction;
    private MoveAction moveAction;
    private ZoomAction zoomAction;
    private EditAction editAction;
    private EditRoomAction editRoomAction;
    private DeleteAction deleteAction;
    private PaintAction paintAction;
    private BedAction bedAction;
    private BathAction bathAction;
    private BoilerAction boilerAction;
    private DoorAction doorAction;
    private SinkAction sinkAction;
    private TableAction tableAction;
    private ToiletAction toiletAction;
    private ClosetAction closetAction;
    private WashingMachineAction washingMachineAction;


    // inicijalizacija u konstruktoru
    public ActionManager(DraftTree draftTree) {
        this.newNodeAction = new NewNodeAction();
        this.renameAction = new RenameAction(draftTree);
        this.setAuthorAction = new SetAuthorAction(draftTree);
        this.setPathAction = new SetPathAction(draftTree);
        this.removeNodeAction = new RemoveNodeAction();
        this.exitAction = new ExitAction();
        this.aboutUsAction = new AboutUsAction();

        this.editRoomAction = new EditRoomAction();
        this.addAction = new AddAction();
        this.selectAction = new SelectAction();
        this.resizeAction = new ResizeAction();
        this.rotateAction = new RotateAction();
        this.copyAction = new CopyAction();
        this.pasteAction = new PasteAction();
        this.moveAction = new MoveAction();
        this.zoomAction = new ZoomAction();
        this.editAction = new EditAction();
        this.deleteAction = new DeleteAction();
        this.paintAction = new PaintAction();

        this.bedAction = new BedAction();
        this.bathAction = new BathAction();
        this.boilerAction = new BoilerAction();
        this.doorAction = new DoorAction();
        this.sinkAction = new SinkAction();
        this.tableAction = new TableAction();
        this.toiletAction = new ToiletAction();
        this.closetAction = new ClosetAction();
        this.washingMachineAction = new WashingMachineAction();
    }

    public NewNodeAction getNewNodeAction() {
        return newNodeAction;
    }

    public RenameAction getRenameAction() {
        return renameAction;
    }

    public SetAuthorAction getSetAuthorAction() {
        return setAuthorAction;
    }

    public SetPathAction getSetPathAction() {
        return setPathAction;
    }

    public RemoveNodeAction getRemoveNodeAction() {
        return removeNodeAction;
    }

    public ExitAction getExitAction() {
        return exitAction;
    }

    public AboutUsAction getAboutUsAction() {
        return aboutUsAction;
    }

    public EditRoomAction getEditRoomAction() {
        return editRoomAction;
    }

    public AddAction getAddAction() {
        return addAction;
    }

    public SelectAction getSelectAction() {
        return selectAction;
    }

    public ResizeAction getResizeAction() {
        return resizeAction;
    }

    public RotateAction getRotateAction() {
        return rotateAction;
    }

    public CopyAction getCopyAction() {
        return copyAction;
    }

    public PasteAction getPasteAction() {
        return pasteAction;
    }

    public MoveAction getMoveAction() {
        return moveAction;
    }

    public ZoomAction getZoomAction() {
        return zoomAction;
    }

    public EditAction getEditAction() {
        return editAction;
    }

    public DeleteAction getDeleteAction() {
        return deleteAction;
    }
    public BedAction getBedAction() {
        return bedAction;
    }

    public BathAction getBathAction() {
        return bathAction;
    }

    public BoilerAction getBoilerAction() {
        return boilerAction;
    }

    public DoorAction getDoorAction() {
        return doorAction;
    }

    public SinkAction getSinkAction() {
        return sinkAction;
    }

    public TableAction getTableAction() {
        return tableAction;
    }

    public ToiletAction getToiletAction() {
        return toiletAction;
    }

    public ClosetAction getWardrobeAction() {
        return closetAction;
    }

    public WashingMachineAction getWashingMachineAction() {
        return washingMachineAction;
    }

    public PaintAction getPaintAction() {
        return paintAction;
    }
}

