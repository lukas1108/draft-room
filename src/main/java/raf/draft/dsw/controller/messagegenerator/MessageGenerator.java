package raf.draft.dsw.controller.messagegenerator;

import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.messages.Message;
import raf.draft.dsw.model.messages.MessageType;
import raf.draft.dsw.view.gui.swing.MainFrame;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class MessageGenerator implements IPublisher {
    // MessageGenerator je publisher za loggere
    private List<Logger> loggeri;

    public MessageGenerator() {
        this.loggeri = new ArrayList<>();
    }

    public void generateMessage(String text, MessageType type){
        // uzima trenutno vreme i castuje ga u string:
        LocalDateTime currentTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy. HH:mm:ss");
        String formattedTime = currentTime.format(formatter);

        // pravi novu poruku i salje je subscriberima (tj. loggerima):
        Message m = new Message(text, formattedTime, type);
        this.notifySubscribers(m);
    }


    public List<Logger> getLoggeri() {
        return loggeri;
    }

    @Override
    public void addSubscriber(ISubscriber subscriber) {
        if (subscriber instanceof Logger logger) {
            if (!this.loggeri.contains(logger)) {
                this.loggeri.add(logger);
            }
        }
    }

    @Override
    public void removeSubscriber(ISubscriber subscriber) {
        if (subscriber instanceof Logger) {
            Logger logger = (Logger) subscriber;
            if(this.loggeri.contains(logger)){
            this.loggeri.remove(logger);
            }
        }
    }

    @Override
    public void notifySubscribers(Object data) {
        if (data instanceof Message message) {
            for (Logger logger : loggeri) {
                logger.update(message);
            }
            MainFrame.getInstance().update(message);
        }
    }
}

