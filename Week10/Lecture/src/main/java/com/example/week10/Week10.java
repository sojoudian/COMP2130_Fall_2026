package com.example.week10;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

public class Week10 extends Application {
    @Override
    public void start(Stage stage) {
        TextField tfName = new TextField();
        VBox form = new VBox(10, new Label("Your name:"), tfName);
        RadioButton rbSmall = new RadioButton("Small");
        RadioButton rbLarge = new RadioButton("Large");
        ToggleGroup group = new ToggleGroup();
        rbSmall.setToggleGroup(group);
        rbLarge.setToggleGroup(group);
        rbSmall.setSelected(true);
        CheckBox chkMilk = new CheckBox("Milk");
        form.getChildren().add(new HBox(10, rbSmall, rbLarge, chkMilk));
        ComboBox<String> cboDrink = new ComboBox<>();
        cboDrink.getItems().addAll("Coffee", "Tea", "Latte");
        cboDrink.setValue("Coffee");
        form.getChildren().add(cboDrink);
        Slider sldSugar = new Slider(0, 3, 0);
        sldSugar.setMajorTickUnit(1);
        sldSugar.setMinorTickCount(0);
        sldSugar.setSnapToTicks(true);
        sldSugar.setShowTickLabels(true);
        form.getChildren().addAll(new Label("Sugar:"), sldSugar);
        Button btOrder = new Button("Order");
        Label lblOrder = new Label("No order yet");
        TextArea taOrders = new TextArea();
        taOrders.setEditable(false);
        Media media = new Media(getClass().getResource("ding.mp3").toExternalForm());
        MediaPlayer mpDing = new MediaPlayer(media);
        btOrder.setOnAction(e -> {
            String order = "Order for " + tfName.getText();
            order += rbSmall.isSelected() ? ": small" : ": large";
            order += " " + cboDrink.getValue();
            order += chkMilk.isSelected() ? ", milk" : "";
            order += ", sugar " + (int) sldSugar.getValue();
            lblOrder.setText(order);
            taOrders.appendText(order + "\n");
            mpDing.stop();
            mpDing.play();
        });
        tfName.setOnAction(e -> btOrder.fire());
        VBox pane = new VBox(10, form, btOrder, lblOrder, taOrders);
        pane.setPadding(new Insets(10));
        stage.setTitle("Java Cafe Order");
        stage.setScene(new Scene(pane, 320, 420));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
