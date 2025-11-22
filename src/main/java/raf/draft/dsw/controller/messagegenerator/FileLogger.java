package raf.draft.dsw.controller.messagegenerator;

import raf.draft.dsw.model.messages.Message;

import java.io.FileWriter;
import java.io.IOException;

public class FileLogger extends Logger {
    private String path;

    public FileLogger() {
        // stavili smo da defaultni path bude fajl log.txt
        this.type = "file";
        this.path = "src/main/resources/files/log.txt";
    }

    @Override
    public void update(Object data) {
        if (data instanceof Message) {
            Message message = (Message) data;

            try (FileWriter fw = new FileWriter(path, true)) {
                fw.write(message + "\n");
            } catch (IOException e) {
                System.err.println("Error writing to file: " + e.getMessage());
            }
        }
    }

    public String getType() {
        return type;
    }

    public String getPath() {
        return path;
    }
}
