package com.example.week09;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Week09 extends Application {
    @Override
    public void start(Stage stage) {
        Pane sign = new Pane();
        Circle cup = new Circle(60);
        cup.centerXProperty().bind(sign.widthProperty().divide(2));
        cup.centerYProperty().bind(sign.heightProperty().divide(2));
        cup.setFill(Color.rgb(111, 78, 55));
        Text title = new Text(10, 30, "Java Cafe");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setFill(Color.DARKORANGE);
        Line underline = new Line(10, 38, 120, 38);
        underline.setStroke(Color.DARKORANGE);
        underline.setStrokeWidth(2);
        Rectangle tray = new Rectangle(70, 155, 160, 20);
        tray.setArcWidth(20);
        tray.setArcHeight(20);
        tray.setFill(Color.TAN);
        sign.getChildren().addAll(tray, cup, title, underline);
        Image image = new Image(getClass().getResource("cafe.png").toExternalForm());
        ImageView logo = new ImageView(image);
        GridPane menu = new GridPane();
        menu.setHgap(10);
        menu.add(new Label("Coffee"), 0, 0);
        menu.add(new Label("$2.50"), 1, 0);
        menu.add(new Label("Tea"), 0, 1);
        menu.add(new Label("$2.00"), 1, 1);
        HBox buttons = new HBox(10, new Button("Order"), new Button("Cancel"));
        FlowPane specials = new FlowPane(10, 10);
        specials.getChildren().addAll(new Label("Today:"), new Label("Cookie"),
                new Label("Muffin"), new Label("Bagel"),
                new Label("Brownie"), new Label("Scone"));
        BorderPane root = new BorderPane(sign);
        root.setTop(specials);
        root.setLeft(logo);
        root.setRight(menu);
        root.setBottom(buttons);
        root.setPadding(new Insets(10));
        Scene scene = new Scene(root, 500, 300);
        stage.setTitle("Java Cafe");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
