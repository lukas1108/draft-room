package raf.draft.dsw.controller.messagegenerator;

import raf.draft.dsw.model.messages.Message;

public class ConsoleLogger extends Logger {

    public ConsoleLogger() {
        this.type = "console";
    }

    @Override
    public void update(Object data){
        if(data instanceof Message){
            Message message = (Message) data;
            System.out.println(message);
        }
    }

}
