
package hust.soict.computerengineering.aims.screen.manager;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.store.Store;

public abstract class AddItemToStoreScreen extends JFrame {
    protected Store store;

    private JTextField titleField;
    private JTextField categoryField;
    private JTextField costField;

    protected JTextField[] extraFields;

    public AddItemToStoreScreen(Store store, String screenTitle,
                                String[] extraLabels) {
        this.store = store;

        setTitle(screenTitle);
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(createMenuBar(), BorderLayout.NORTH);
        add(createForm(extraLabels), BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu options = new JMenu("Options");
        JMenu viewStore = new JMenu("View Store");
        JMenu updateStore = new JMenu("Update Store");

        JMenuItem view = new JMenuItem("View Store");
        view.addActionListener(e -> {
            dispose();
            new StoreManagerScreen(store);
        });

        JMenuItem addBook = new JMenuItem("Add Book");
        addBook.addActionListener(e -> {
            dispose();
            new AddBookToStoreScreen(store);
        });

        JMenuItem addCD = new JMenuItem("Add CD");
        addCD.addActionListener(e -> {
            dispose();
            new AddCompactDiscToStoreScreen(store);
        });

        JMenuItem addDVD = new JMenuItem("Add DVD");
        addDVD.addActionListener(e -> {
            dispose();
            new AddDigitalVideoDiscToStoreScreen(store);
        });

        viewStore.add(view);
        updateStore.add(addBook);
        updateStore.add(addCD);
        updateStore.add(addDVD);

        options.add(viewStore);
        options.add(updateStore);

        menuBar.add(options);

        return menuBar;
    }

    private JPanel createForm(String[] extraLabels) {
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

        titleField = new JTextField();
        categoryField = new JTextField();
        costField = new JTextField();

        panel.add(new JLabel("Title:"));
        panel.add(titleField);

        panel.add(new JLabel("Category:"));
        panel.add(categoryField);

        panel.add(new JLabel("Cost:"));
        panel.add(costField);

        extraFields = new JTextField[extraLabels.length];

        for (int i = 0; i < extraLabels.length; i++) {
            extraFields[i] = new JTextField();

            panel.add(new JLabel(extraLabels[i] + ":"));
            panel.add(extraFields[i]);
        }

        JButton addButton = new JButton("Add Media");

        addButton.addActionListener(e -> addMedia());

        panel.add(addButton);

        return panel;
    }

    private void addMedia() {
        try {
            String title = titleField.getText();
            String category = categoryField.getText();
            float cost = Float.parseFloat(costField.getText());

            Media media = createMedia(title, category, cost);

            store.addMedia(media);

            JOptionPane.showMessageDialog(
                this,
                "Media added successfully!"
            );

            dispose();
            new StoreManagerScreen(store);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                this,
                "Please check the information you entered!"
            );
        }
    }

    protected abstract Media createMedia(
        String title, String category, float cost
    );

    protected int generateId() {
        int maxId = 0;

        ArrayList<Media> items = store.getItemsInStore();

        for (Media media : items) {
            if (media.getId() > maxId) {
                maxId = media.getId();
            }
        }

        return maxId + 1;
    }
}
