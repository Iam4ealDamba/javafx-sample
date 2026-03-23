module fr.iamdamba.javafxsample {
    requires javafx.controls;
    requires javafx.fxml;


    opens fr.iamdamba.javafxsample to javafx.fxml;
    exports fr.iamdamba.javafxsample;
}