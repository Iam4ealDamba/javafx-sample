package fr.iamdamba.javafxsample;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Parent;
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
        Parent root = FXMLLoader.load(getClass().getResource("pages/index.fxml"));

        // Create a scene (need a root node)
        Scene scene = new Scene(root); // 1280 x 720 is a 16/9 resolution
        String css = this.getClass().getResource("styles/style.css").toExternalForm();
        scene.getStylesheets().add(css);

        // Set the title of the stage
        stage.setTitle("JavaFX Third Sample");

        // Set the icon of the stage
        Image icon = new Image(Objects.requireNonNull(Main.class.getResourceAsStream("images/logo.png")));
        stage.getIcons().add(icon);

        // Unable window resize
        // stage.setResizable(false);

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