
package hust.soict.computerengineering.aims.screen.manager;

import hust.soict.computerengineering.aims.media.CompactDisc;
import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.media.Track;
import hust.soict.computerengineering.aims.store.Store;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {

    public AddCompactDiscToStoreScreen(Store store) {
        super(store, "Add Compact Disc",
            new String[]{"Length", "Director", "Artist",
                         "Track Title", "Track Length"});
    }

    @Override
    protected Media createMedia(String title, String category, float cost) {
        int length = Integer.parseInt(extraFields[0].getText());
        String director = extraFields[1].getText();
        String artist = extraFields[2].getText();

        CompactDisc cd = new CompactDisc(
            generateId(), title, category, cost,
            length, director, artist
        );

        String trackTitle = extraFields[3].getText();
        String trackLengthText = extraFields[4].getText();

        if (!trackTitle.trim().isEmpty()
                && !trackLengthText.trim().isEmpty()) {
            int trackLength = Integer.parseInt(trackLengthText);
            cd.addTrack(new Track(trackTitle, trackLength));
        }

        return cd;
    }
}
