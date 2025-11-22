package raf.draft.dsw.controller.messagegenerator;

public class LoggerFactory {

    public static Logger createLogger(String type) {

        if (type.equalsIgnoreCase("console")) {
            return new ConsoleLogger();
        } else if (type.equalsIgnoreCase("file")) {
            return new FileLogger();
        } else{
            System.out.println("Greska\n");
            return null;
        }
    }


}
