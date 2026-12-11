package com.example.lab11;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;
import java.util.Locale;

public class ShoppingList extends Application {
    private final TextField tfName = new TextField();
    private final TextField tfPrice = new TextField();
    private final ListView<Product> lvItems = new ListView<>();
    private final Label lblInfo = new Label("Items: 0");

    @Override
    public void start(Stage stage) {
        tfName.setPromptText("Name");
        tfPrice.setPromptText("Price");
        Button btAdd = new Button("Add");
        AddHandler handler = new AddHandler();
        btAdd.setOnAction(handler);
        tfPrice.setOnAction(handler);
        Label lblCheap = new Label();
        Button btCheap = new Button("Under $5");
        btCheap.setOnAction(e -> {
            List<String> names = lvItems.getItems().stream()
                    .filter(p -> p.getPrice() < 5)
                    .map(p -> p.getName())
                    .toList();
            lblCheap.setText("Under $5: " + names);
        });
        lvItems.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.DELETE || e.getCode() == KeyCode.BACK_SPACE) {
                lvItems.getItems().remove(lvItems.getSelectionModel().getSelectedItem());
                update();
            }
        });
        lvItems.setOnMouseClicked(e -> {
            Product p = lvItems.getSelectionModel().getSelectedItem();
            if (e.getClickCount() == 2 && p != null) {
                tfName.setText(p.getName());
                tfPrice.setText(String.valueOf(p.getPrice()));
            }
        });
        HBox form = new HBox(10, tfName, tfPrice, btAdd);
        VBox bottom = new VBox(10, new HBox(10, btCheap, lblCheap), lblInfo);
        BorderPane root = new BorderPane(lvItems);
        root.setTop(form);
        root.setBottom(bottom);
        BorderPane.setMargin(lvItems, new Insets(10, 0, 10, 0));
        root.setPadding(new Insets(10));
        stage.setTitle("Shopping List");
        stage.setScene(new Scene(root, 420, 320));
        stage.show();
    }

    private void update() {
        double total = lvItems.getItems().stream().mapToDouble(p -> p.getPrice()).sum();
        lblInfo.setText(String.format(Locale.US, "Items: %d, total: $%.2f", lvItems.getItems().size(), total));
    }

    class AddHandler implements EventHandler<ActionEvent> {
        @Override
        public void handle(ActionEvent e) {
            double price = Double.parseDouble(tfPrice.getText());
            lvItems.getItems().add(new Product(tfName.getText(), price));
            tfName.clear();
            tfPrice.clear();
            update();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
