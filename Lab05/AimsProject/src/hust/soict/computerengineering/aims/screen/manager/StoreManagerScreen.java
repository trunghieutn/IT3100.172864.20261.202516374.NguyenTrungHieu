
package hust.soict.computerengineering.aims.screen.manager;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.store.Store;

public class StoreManagerScreen extends JFrame {
    private Store store;

    public StoreManagerScreen(Store store) {
        this.store = store;

        setTitle("Store Manager");
        setSize(1024, 768);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(createNorth(), BorderLayout.NORTH);
        add(createCenter(), BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createNorth() {
        JPanel north = new JPanel(new BorderLayout());

        north.add(createMenuBar(), BorderLayout.NORTH);
        north.add(createHeader(), BorderLayout.CENTER);

        return north;
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menu = new JMenu("Options");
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

        menu.add(viewStore);
        menu.add(updateStore);

        menuBar.add(menu);

        return menuBar;
    }

    private JPanel createHeader() {
        JPanel header = new JPanel();

        JLabel title = new JLabel("AIMS STORE");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(30.0f));

        header.add(title);

        return header;
    }

    private JScrollPane createCenter() {
        JPanel panel = new JPanel(new GridLayout(0, 3, 10, 10));

        ArrayList<Media> items = store.getItemsInStore();

        if (items.isEmpty()) {
            panel.add(new JLabel("The store is empty."));
        } else {
            for (Media media : items) {
                panel.add(new MediaStore(media));
            }
        }

        return new JScrollPane(panel);
    }

    public static void main(String[] args) {
        Store store = new Store();
        new StoreManagerScreen(store);
    }
}
