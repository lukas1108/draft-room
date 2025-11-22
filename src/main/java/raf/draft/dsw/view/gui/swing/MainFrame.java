package raf.draft.dsw.view.gui.swing;

import raf.draft.dsw.controller.actions.actionmanager.ActionManager;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.appcore.ApplicationFramework;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.view.tree.controller.DraftTree;
import raf.draft.dsw.view.tree.controller.DraftTreeImplementation;
import raf.draft.dsw.view.tree.view.DraftTreeView;
import raf.draft.dsw.model.messages.Message;
import raf.draft.dsw.view.userdialog.UserDialog;

import javax.swing.*;
import java.awt.*;


public class MainFrame extends JFrame implements ISubscriber {
    // glavni prozor aplikacije, singleton pattern jer nam treba samo jedna instanca
    // sadrzi instancu action managera da bi imao pristup svim akcijama u aplikaciji

    private ActionManager actionManager;
    private DraftTreeImplementation draftTree;
    private ProjectView projectView;
    private RoomTabManager tabManager;


    private static MainFrame instance; // singleton

    private MainFrame(){
        this.draftTree = new DraftTreeImplementation(this);
        this.actionManager = new ActionManager(draftTree); // prosledjujemo mu draftTree zbog akcija kojima treba
        initialize();
    }

    public static MainFrame getInstance(){
        if(instance==null){
            instance = new MainFrame();
        }
        return instance;
    }

    private void initialize(){
        Toolkit kit = Toolkit.getDefaultToolkit();

        // podesavanja dimenzija
        Dimension screenSize = kit.getScreenSize();
        int screenHeight = screenSize.height;
        int screenWidth = screenSize.width;
        setSize(screenWidth * 5/8, screenHeight * 5/8);

        // podesavanja prozora
        setLocationRelativeTo(null); // centrira da prozor bude na sredini ekrana kad se otvori
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Draft Room");

        // dodavanje menu bara
        MyMenuBar menu = new MyMenuBar(this);
        setJMenuBar(menu);

        // dodavanje tool bara
        MyToolBar toolBar = new MyToolBar(this);
        add(toolBar, BorderLayout.NORTH);

        // dodavanje palete s desne strane
        PaletteBar palette = new PaletteBar(this);
        add(palette, BorderLayout.EAST);


        // dodavanje tree
        DraftTreeView projectExplorer = draftTree.generateTree(ApplicationFramework.getInstance().getDraftExplorerImplementation().getRoot());
            // ^ pri svakom pokretanju, u okviru mainframe-a automatski se pravi ProjectExplorer

        // dodavanje project view dela sa tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();
        tabManager = new RoomTabManager(tabbedPane); // Inicijalizacija TabManager-a sa tabbedPane
        projectView = new ProjectView(tabbedPane, tabManager);

        // podesavanja levog i desnog dela prozora
        JScrollPane scroll = new JScrollPane(projectExplorer); // levi deo prozora
        scroll.setMinimumSize(new Dimension(200, 150));
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scroll, projectView);
        split.setDividerLocation(250);
        split.setOneTouchExpandable(true);
        getContentPane().add(split, BorderLayout.CENTER);

        setVisible(true);
        setResizable(true);
    }

    public void update(Object data) {
        if (data instanceof Message) {
            Message message = (Message) data;
            MessageType messageType = message.getType();

            UserDialog.showMessageDialog(message.toString(), "Poruka", messageType);
        }
    }


    public ActionManager getActionManager() {
        return actionManager;
    }

    public DraftTree getDraftTree() {
        return draftTree;
    }

    public RoomTabManager getTabManager() {
        return tabManager;
    }

    public ProjectView getProjectView() {
        return projectView;
    }
}
