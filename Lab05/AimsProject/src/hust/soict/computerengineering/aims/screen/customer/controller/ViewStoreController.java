
package hust.soict.computerengineering.aims.screen.customer.controller;

import hust.soict.computerengineering.aims.store.Store;
import hust.soict.computerengineering.aims.cart.Cart;
import hust.soict.computerengineering.aims.media.Media;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.IOException;

public class ViewStoreController {

    @FXML
    private GridPane gridPane;

    private Store store;
    private Cart cart;

    public void setStore(Store store) {
        this.store = store;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    @FXML
    public void initialize() {
        // Giao diện sẽ được tạo sau khi nhận Store và Cart.
    }

    public void showMedia() {
        gridPane.getChildren().clear();

        int column = 0;
        int row = 0;

        for (Media media : store.getItemsInStore()) {
            try {
                FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("../Item.fxml")
                );

                Parent item = loader.load();

                ItemController controller = loader.getController();
                controller.setData(media, cart);

                gridPane.add(item, column, row);

                column++;
                if (column == 3) {
                    column = 0;
                    row++;
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void btnViewCartPressed() {
        try {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("../Cart.fxml")
            );

            Parent root = loader.load();

            CartController controller = loader.getController();
            controller.setCart(cart);

            Stage stage = (Stage) gridPane.getScene().getWindow();
            stage.setScene(new Scene(root, 900, 600));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
