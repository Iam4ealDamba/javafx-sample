package fr.iamdamba.javafxsample;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class Main extends Application {
    // ================================
    // Methods
    // ================================
    public void draw(Stage stage) throws IOException {
        // Create a root node as parent for the scene
        Group root = new Group();

        // Create a scene (need a root node)
        Scene scene = new Scene(root, 1280, 720); // 1280 x 720 is a 16/9 resolution
        scene.setFill(Color.LIGHTSKYBLUE); // Set the background color

        // Set the title of the stage
        stage.setTitle("JavaFX Second Sample");

        // Create a text
        Text text = new Text();
        // Set the string content
        text.setText("Yooooo!");
        // Set the color
        text.setFill(Color.BLACK);
        text.setFont(Font.font("Roboto", 32));
        // Set the positions
        text.setX(scene.getWidth() / 2 - text.getLayoutBounds().getWidth() / 2);
        text.setY(scene.getHeight() / 2);

        // Create a line
        Line line = new Line();
        line.setStartX(scene.getWidth() / 2 - text.getLayoutBounds().getWidth() / 2);
        line.setStartY(scene.getHeight() / 2 + text.getLayoutBounds().getHeight() / 2 - 10);
        line.setEndX(scene.getWidth() / 2 + text.getLayoutBounds().getWidth() / 2);
        line.setEndY(scene.getHeight() / 2 + text.getLayoutBounds().getHeight() / 2 - 10);
        line.setStroke(Color.BLACK);
        line.setStrokeWidth(2);
        line.setOpacity(0.3f);

        // Create a filled rectangle
        Rectangle rect = new Rectangle();
        rect.setX(50);
        rect.setY(50);
        rect.setWidth(100);
        rect.setHeight(100);
        rect.setStroke(Color.BLACK); // rectangle border
        rect.setFill(Color.DARKRED);

        // Create a filled rectangle
        Polygon triangle = new Polygon();
        triangle.getPoints().setAll(
                50.0, 50.0,
                100.0, 50.0,
                75.0, 100.0
        );
        triangle.setStroke(Color.BLACK); // triangle border
        triangle.setFill(Color.DARKCYAN);

        // Add the text to the root node
        root.getChildren().add(text);
        root.getChildren().add(line);
        root.getChildren().add(rect);
        root.getChildren().add(triangle);

        // Set the icon of the stage
        Image icon = new Image(Objects.requireNonNull(Main.class.getResourceAsStream("images/logo.png")));
        stage.getIcons().add(icon);

        // Unable window resize
        stage.setResizable(false);

        // Set the scene to the stage
        stage.setScene(scene);

        // Show the stage window
        stage.show();
    }

    // ================================
    // Overrides
    // ================================
    @Override
    public void start(Stage stage) throws Exception {
        draw(stage);
    }

    public static void main(String[] args) {
        // launch the application
        launch(args);
    }
}