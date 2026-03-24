package fr.iamdamba.javafxsample.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.shape.Circle;

public class IndexController {
    @FXML
    private Circle myCircle;

    private double x;
    private double y;

    public void onUpBtnEvent(ActionEvent event) {
        myCircle.setCenterY(y -= 10);
    }

    public void onRightBtnEvent(ActionEvent event) {
        myCircle.setCenterX(x += 10);
    }

    public void onDownBtnEvent(ActionEvent event) {
        myCircle.setCenterY(y += 10);
    }

    public void onLeftBtnEvent(ActionEvent event) {
        myCircle.setCenterX(x -= 10);
    }

}
