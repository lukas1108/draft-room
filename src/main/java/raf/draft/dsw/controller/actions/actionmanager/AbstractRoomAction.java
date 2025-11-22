package raf.draft.dsw.controller.actions.actionmanager;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public abstract class AbstractRoomAction extends AbstractAction {
    // sve akcije nasledjuju ovu klasu i ona im pruza zajednicku metodu za ucitavanje ikonica

    public Icon loadIcon(String path){
        Icon icon = null;
        URL ImageURL = getClass().getResource(path); // preuzima URL slike iz resursa

        if(ImageURL != null) {
            Image img = new ImageIcon(ImageURL).getImage(); // kreira sliku iz URL-a
            Image newImg = img.getScaledInstance(32, 32, Image.SCALE_DEFAULT); /// skaliranje
            icon = new ImageIcon(newImg); // pravi ikonicu na osnovu skalirane slike
        }
        else {
            System.err.println("File " + path + " not found"); // ispisuje gresku ako slika nije pronadjena
        }
        return icon;
    }

}