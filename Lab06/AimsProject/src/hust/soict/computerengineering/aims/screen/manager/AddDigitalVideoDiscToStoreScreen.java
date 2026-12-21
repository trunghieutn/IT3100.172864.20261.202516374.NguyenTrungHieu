
package hust.soict.computerengineering.aims.screen.manager;

import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.store.Store;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {

    public AddDigitalVideoDiscToStoreScreen(Store store) {
        super(store, "Add DVD", new String[]{"Director", "Length"});
    }

    @Override
    protected Media createMedia(String title, String category, float cost) {
        String director = extraFields[0].getText();
        int length = Integer.parseInt(extraFields[1].getText());

        return new DigitalVideoDisc(
            title, category, director, length, cost
        );
    }
}

