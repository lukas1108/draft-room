package raf.draft.dsw.controller.statemanager;

import java.awt.*;

public class StateManager {

    private State currentState;

    private EditRoomState editRoomState;
    private AddState addState;
    private CopyState copyState;
    private EditState editState;
    private MoveState moveState;
    private PasteState pasteState;
    private ResizeState resizeState;
    private RotateState rotateState;
    private SelectState selectState;
    private ZoomState zoomState;
    private DeleteState deleteState;
    private PaintState paintState;


    public StateManager() {
        initStates();
    }

    //inicijlizuje stanja:
    public void initStates(){
        editRoomState = new EditRoomState();
        addState = new AddState();
        copyState = new CopyState();
        editState = new EditState();
        moveState = new MoveState();
        pasteState = new PasteState();
        resizeState = new ResizeState();
        rotateState = new RotateState();
        selectState = new SelectState();
        zoomState = new ZoomState();
        deleteState = new DeleteState();
        paintState = new PaintState();
        currentState = editRoomState;
    }


    public State getCurrentState(){
        return currentState;
    }

    public void setAddState(){
        currentState = addState;
    }

    public void setCopyState(){
        currentState = copyState;
    }

    public void setEditState(){
        currentState = editState;
    }

    public void setMoveState(){
        currentState = moveState;
    }

    public void setPasteState(){
        currentState = pasteState;
    }

    public void setResizeState(){
        currentState = resizeState;
    }

    public void setRotateState(){
        currentState = rotateState;
    }

    public void setSelectState(){
        currentState = selectState;
    }

    public void setZoomState(){
        currentState = zoomState;
    }

    public void setDeleteState() {
        currentState = deleteState;
    }

    public void setEditRoomState() { currentState = editRoomState;
    }
    public void setPaintState() { currentState = paintState; }

}
