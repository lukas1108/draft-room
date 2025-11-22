package raf.draft.dsw.view.gui.swing;

import javax.swing.*;
import java.awt.*;

public class AboutUsView extends JFrame {
    public AboutUsView() {

        // podesavanja prozora:
        setTitle("About Us");
        setSize(600,400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); //isključi nam samo taj prozor
        setLocationRelativeTo(null); // centrira da prozor bude na sredini ekrana kad se otvori

        // dodavanje ikonice:
        ImageIcon image = new ImageIcon("/images/aboutus.png"); // kreira image icon
        setIconImage(image.getImage());// mjenja image icon kad se otvori prozor
        this.getContentPane().setBackground(new Color(0xadc178)); // mjenja boju pozadine

        // rasporedjivanje u panelu:
        JPanel mainPanel = new JPanel(new GridBagLayout()); // kreira panel sa grid layoutom
        mainPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; // postavljanje inicijalne kolone
        gbc.gridy = 0; // isto
        gbc.insets = new Insets(10, 10, 10, 10); // margina od 10px
        gbc.anchor = GridBagConstraints.CENTER; // centrira sve komponente

        // kreiranje i podesavanje studenata:
        JLabel student1 = new JLabel("Luka Stoiljković SI 116/2024");
        JLabel student2 = new JLabel("Anja Aprcović SI 70/2024"); //labels za nasa imena
        student1.setFont(new Font("Tahoma", Font.BOLD, 15));
        student1.setForeground(Color.WHITE);
        student2.setFont(new Font("Tahoma", Font.BOLD, 15)); //font da bude lijepse
        student2.setForeground(Color.WHITE);

        // dodavanje studenata na panel:
        mainPanel.add(student1, gbc);
        gbc.gridx = 1; // prebacuje se u kolonu 1
        mainPanel.add(student2, gbc);
        gbc.gridy = 1; // prebacuje se u red 1
        gbc.gridx = 0; // vraca se u kolonu 1

        // kreiranje i podesavanje slika:
        ImageIcon image1 = new ImageIcon("src/main/resources/images/profilna.jpg");
        ImageIcon image2 = new ImageIcon("src/main/resources/images/profilna2.jpg");
        JLabel imageLabel1 = new JLabel(image1);
        JLabel imageLabel2 = new JLabel(image2);
        imageLabel1.setPreferredSize(new Dimension(193, 257));
        imageLabel2.setPreferredSize(new Dimension(193, 257));

        // dodavanje slika:
        mainPanel.add(imageLabel1, gbc);
        gbc.gridx = 1; // da se pomjeri u drugu kolonu za drugu sliku
        mainPanel.add(imageLabel2, gbc);

        /// dodavanje panela na frame:
        add(mainPanel, BorderLayout.CENTER); // da doda main panel na frame
        setVisible(true); //da frame bude vidljiv !!!
        setResizable(true);

    }
}
