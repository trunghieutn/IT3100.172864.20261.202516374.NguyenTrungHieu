
package hust.soict.computerengineering.aims.screen.manager;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import hust.soict.computerengineering.aims.exception.PlayerException;
import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.media.Playable;

public class MediaStore extends JPanel {
    private Media media;

    public MediaStore(Media media) {
        this.media = media;

        setLayout(new BorderLayout());
        setBorder(javax.swing.BorderFactory.createTitledBorder(media.getTitle()));

        JPanel information = new JPanel(new GridLayout(0, 1));

        information.add(new JLabel("Title: " + media.getTitle()));
        information.add(new JLabel("Category: " + media.getCategory()));
        information.add(new JLabel("Cost: " + media.getCost()));

        add(information, BorderLayout.CENTER);

        if (media instanceof Playable) {
            JButton playButton = new JButton("Play");

            playButton.addActionListener(e -> {
                JOptionPane.showMessageDialog(
                    this,
                    "Playing: " + media.getTitle(),
                    "Play Media",
                    JOptionPane.INFORMATION_MESSAGE
                );

                try {
                    ((Playable) media).play();

                } catch (PlayerException e1) {
                    e1.printStackTrace();
                }            });

            add(playButton, BorderLayout.SOUTH);
        }
    }
}
