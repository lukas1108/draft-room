package raf.draft.dsw.view.gui.swing;

import javax.swing.*;

public class PaletteBar extends JToolBar {
    public PaletteBar(MainFrame mainFrame){
        super(VERTICAL);
        setFloatable(false);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(mainFrame.getActionManager().getBedAction());
        add(mainFrame.getActionManager().getTableAction());
        add(mainFrame.getActionManager().getWardrobeAction());
        add(mainFrame.getActionManager().getBathAction());
        add(mainFrame.getActionManager().getToiletAction());
        add(mainFrame.getActionManager().getSinkAction());
        add(mainFrame.getActionManager().getBoilerAction());
        add(mainFrame.getActionManager().getWashingMachineAction());
        add(mainFrame.getActionManager().getDoorAction());

    }
}
