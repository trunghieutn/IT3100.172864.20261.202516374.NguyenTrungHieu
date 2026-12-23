
package hust.soict.computerengineering.aims;

import hust.soict.computerengineering.aims.cart.Cart;
import hust.soict.computerengineering.aims.store.Store;
import hust.soict.computerengineering.aims.media.Book;
import hust.soict.computerengineering.aims.media.CompactDisc;
import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.screen.customer.controller.ViewStoreController;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AimsJavaFX extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        Store store = new Store();
        Cart cart = new Cart();

        DigitalVideoDisc dvd = new DigitalVideoDisc(
                "The Lion King", "Animation", "Roger Allers", 87, 19.95f
        );

        Book book = new Book(101, "Java Programming", "Education", 50f);
        book.addAuthor("James Gosling");

        CompactDisc cd = new CompactDisc(
                102, "Greatest Hits", "Music", 80f,
                0, "Unknown", "Various Artists"
        );

        cd.addTrack(new hust.soict.computerengineering.aims.media.Track(
                "Song One", 180
        ));

        store.addMedia(dvd);
        store.addMedia(book);
        store.addMedia(cd);

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                    "/hust/soict/computerengineering/aims/screen/customer/Store.fxml"
                )
        );

        Parent root = loader.load();

        ViewStoreController controller = loader.getController();
        controller.setStore(store);
        controller.setCart(cart);
        controller.showMedia();

        stage.setTitle("AIMS Store");
        stage.setScene(new Scene(root, 900, 600));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
