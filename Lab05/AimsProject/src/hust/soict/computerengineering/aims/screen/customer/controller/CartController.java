
package hust.soict.computerengineering.aims.screen.customer.controller;

import hust.soict.computerengineering.aims.cart.Cart;
import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.media.Playable;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class CartController {

    @FXML private TableView<Media> tblCart;
    @FXML private TableColumn<Media, Integer> colId;
    @FXML private TableColumn<Media, String> colTitle;
    @FXML private TableColumn<Media, String> colCategory;
    @FXML private TableColumn<Media, Float> colCost;

    @FXML private Label lblTotal;
    @FXML private Button btnPlay;
    @FXML private Button btnRemove;

    private Cart cart;

    public void setCart(Cart cart) {
        this.cart = cart;
        refreshCart();
    }

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colCost.setCellValueFactory(new PropertyValueFactory<>("cost"));

        btnPlay.setDisable(true);
        btnRemove.setDisable(true);

        tblCart.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldItem, newItem) -> {
                    btnRemove.setDisable(newItem == null);
                    btnPlay.setDisable(
                            newItem == null || !(newItem instanceof Playable)
                    );
                });
    }

    private void refreshCart() {
        if (cart == null) return;

        tblCart.setItems(
                FXCollections.observableArrayList(cart.getItemsOrdered())
        );

        lblTotal.setText(
                String.format("Total: %.2f $", cart.totalCost())
        );
    }

    @FXML
    private void btnRemovePressed() {
        Media selected = tblCart.getSelectionModel().getSelectedItem();

        if (selected != null) {
            cart.removeMedia(selected);
            refreshCart();
        }
    }

    @FXML
    private void btnPlayPressed() {
        Media selected = tblCart.getSelectionModel().getSelectedItem();

        if (selected instanceof Playable) {
            try {
                ((Playable) selected).play();
            } catch (Exception e) {
                showError(e.getMessage());
            }
        }
    }

    @FXML
    private void btnPlaceOrderPressed() {
        cart.emptyCart();
        refreshCart();

        new Alert(
                Alert.AlertType.INFORMATION,
                "Order placed successfully!"
        ).showAndWait();
    }

    @FXML
    private void btnViewStorePressed() {
        // Chuyển về Store sẽ được kết nối ở phần launcher.
    }

    private void showError(String message) {
        new Alert(Alert.AlertType.ERROR, message).showAndWait();
    }
}
