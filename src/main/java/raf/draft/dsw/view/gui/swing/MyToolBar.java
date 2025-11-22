package raf.draft.dsw.view.gui.swing;

import raf.draft.dsw.controller.statemanager.StateManager;

import javax.swing.*;
import java.awt.*;

public class MyToolBar extends JToolBar {
    /// tool bar su horizontalno poredjane ikonice
    // dobija main u konstruktoru kako bi mogao da pristupi akcijama u okviru actionmanagera
    private StateManager stateManager;

    public MyToolBar(MainFrame mainFrame){
        super(HORIZONTAL);
        setFloatable(false);

        // dodavanje elemenata koristeci actionmanager:
        add(mainFrame.getActionManager().getNewNodeAction());
        add(mainFrame.getActionManager().getRenameAction());
        add(mainFrame.getActionManager().getSetAuthorAction());
        add(mainFrame.getActionManager().getSetPathAction());
        add(mainFrame.getActionManager().getRemoveNodeAction());
        add(mainFrame.getActionManager().getAboutUsAction());
        add(mainFrame.getActionManager().getExitAction());
        add(Box.createHorizontalGlue());
        add(mainFrame.getActionManager().getEditRoomAction());
        add(mainFrame.getActionManager().getAddAction());
        add(mainFrame.getActionManager().getSelectAction());
        add(mainFrame.getActionManager().getMoveAction());
        add(mainFrame.getActionManager().getResizeAction());
        add(mainFrame.getActionManager().getRotateAction());
        add(mainFrame.getActionManager().getCopyAction());
        add(mainFrame.getActionManager().getPasteAction());
        add(mainFrame.getActionManager().getZoomAction());
        add(mainFrame.getActionManager().getEditAction());
        add(mainFrame.getActionManager().getDeleteAction());
        add(mainFrame.getActionManager().getPaintAction());
        add(Box.createRigidArea(new Dimension(42, 0)));

    }
}

