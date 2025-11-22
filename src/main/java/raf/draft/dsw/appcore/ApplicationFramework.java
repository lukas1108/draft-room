package raf.draft.dsw.appcore;

import raf.draft.dsw.controller.messagegenerator.*;
import raf.draft.dsw.model.repository.DraftExplorerImplementation;
import raf.draft.dsw.view.gui.swing.MainFrame;

public class ApplicationFramework {
    //singleton pattern jer nam treba samo jedna instanca
    //polja za model celog projekta

    private MessageGenerator messageGenerator;
    private ConsoleLogger consoleLogger;
    private FileLogger fileLogger;
    private DraftExplorerImplementation draftExplorerImplementation;


    private static ApplicationFramework instance;

    private ApplicationFramework() {
        this.draftExplorerImplementation = new DraftExplorerImplementation();
    }

    public static ApplicationFramework getInstance() {
        if (instance == null) {
            instance = new ApplicationFramework(); // pravi se novi objekat frameworka
            instance.initialize(); // pozivamo funkciju koja vrsi inicijalizaciju mainframe-a i polja
        }
        return instance;
    }

    public void initialize(){
        // inicijalizacija mainframe-a
        MainFrame mainFrame = MainFrame.getInstance();
        mainFrame.setVisible(true);

        // podesavanje message generatora i loggera
        this.messageGenerator = new MessageGenerator();
        this.consoleLogger = (ConsoleLogger) LoggerFactory.createLogger("console");
        this.fileLogger = (FileLogger) LoggerFactory.createLogger("file");

        messageGenerator.addSubscriber(consoleLogger);
        messageGenerator.addSubscriber(fileLogger);
        messageGenerator.addSubscriber(mainFrame);
    }

   public DraftExplorerImplementation getDraftExplorerImplementation() {
        return draftExplorerImplementation;
    }

    public MessageGenerator getMessageGenerator() {
        return messageGenerator;
    }

}
