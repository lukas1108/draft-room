package raf.draft.dsw.view.gui.swing;

import javax.swing.*;
import java.awt.event.KeyEvent;


public class MyMenuBar extends JMenuBar {
    /// menu bar je skroz na vrhu, kada se klikne File
    // dobija mainframe u konstruktoru kako bi mogao da pristupi akcijama u okviru actionmanagera

    public MyMenuBar(MainFrame mainFrame){
        JMenu treeMenu = new JMenu("Main Menu");
        treeMenu.setMnemonic(KeyEvent.VK_F);
        treeMenu.add(mainFrame.getActionManager().getNewNodeAction());
        treeMenu.add(mainFrame.getActionManager().getRenameAction());
        treeMenu.add(mainFrame.getActionManager().getSetAuthorAction());
        treeMenu.add(mainFrame.getActionManager().getSetPathAction());
        treeMenu.add(mainFrame.getActionManager().getRemoveNodeAction());
        treeMenu.add(mainFrame.getActionManager().getAboutUsAction());
        treeMenu.add(mainFrame.getActionManager().getExitAction());

        JMenu stateMenu = new JMenu("State Menu");
        stateMenu.add(mainFrame.getActionManager().getEditRoomAction());
        stateMenu.add(mainFrame.getActionManager().getAddAction());
        stateMenu.add(mainFrame.getActionManager().getSelectAction());
        stateMenu.add(mainFrame.getActionManager().getMoveAction());
        stateMenu.add(mainFrame.getActionManager().getResizeAction());
        stateMenu.add(mainFrame.getActionManager().getRotateAction());
        stateMenu.add(mainFrame.getActionManager().getCopyAction());
        stateMenu.add(mainFrame.getActionManager().getPasteAction());
        stateMenu.add(mainFrame.getActionManager().getZoomAction());
        stateMenu.add(mainFrame.getActionManager().getEditAction());
        stateMenu.add(mainFrame.getActionManager().getDeleteAction());
        stateMenu.add(mainFrame.getActionManager().getPaintAction());

        JMenu elementMenu = new JMenu("Element Menu");
        elementMenu.add(mainFrame.getActionManager().getBedAction());
        elementMenu.add(mainFrame.getActionManager().getTableAction());
        elementMenu.add(mainFrame.getActionManager().getWardrobeAction());
        elementMenu.add(mainFrame.getActionManager().getBathAction());
        elementMenu.add(mainFrame.getActionManager().getToiletAction());
        elementMenu.add(mainFrame.getActionManager().getSinkAction());
        elementMenu.add(mainFrame.getActionManager().getBoilerAction());
        elementMenu.add(mainFrame.getActionManager().getWashingMachineAction());
        elementMenu.add(mainFrame.getActionManager().getDoorAction());

        add(treeMenu);
        add(stateMenu);
        add(elementMenu);
    }
}
