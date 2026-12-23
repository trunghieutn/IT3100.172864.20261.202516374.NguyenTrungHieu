
package hust.soict.computerengineering.aims.screen.manager;

import hust.soict.computerengineering.aims.media.Book;
import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.store.Store;

public class AddBookToStoreScreen extends AddItemToStoreScreen {

    public AddBookToStoreScreen(Store store) {
        super(store, "Add Book", new String[]{"Author"});
    }

    @Override
    protected Media createMedia(String title, String category, float cost) {
        Book book = new Book(generateId(), title, category, cost);

        String author = extraFields[0].getText();

        if (!author.trim().isEmpty()) {
            book.addAuthor(author);
        }

        return book;
    }
}
