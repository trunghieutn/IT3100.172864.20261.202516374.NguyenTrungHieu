
package hust.soict.computerengineering.test.media;

import java.util.ArrayList;

import hust.soict.computerengineering.aims.media.Book;
import hust.soict.computerengineering.aims.media.CompactDisc;
import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.media.Track;

public class TestPolymorphism {
    public static void main(String[] args) {

        ArrayList<Media> mediaList = new ArrayList<Media>();

        Book book = new Book(1, "Java Programming", "Education", 50);
        book.addAuthor("James Gosling");

        DigitalVideoDisc dvd = new DigitalVideoDisc(
                "Christopher Nolan", "Science Fiction",
                "Interstellar", 100);

        CompactDisc cd = new CompactDisc(
                2, "Greatest Hits", "Music", 80,
                0, "Unknown", "Various Artists");

        cd.addTrack(new Track("Song One", 180));
        cd.addTrack(new Track("Song Two", 200));

        mediaList.add(book);
        mediaList.add(dvd);
        mediaList.add(cd);

        for (Media media : mediaList) {
            System.out.println(media.toString());
        }
    }
}
