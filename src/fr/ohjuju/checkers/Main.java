package fr.ohjuju.checkers;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        Piece p1 = new Piece(false, false);
        String p3 = "";
        if (p1.isWhite() == true){
            p3 = p3 + "feur";
        }
        else{
            p3 = p3 + "nique ta mère";
        }      
        Label l1 = new Label(p3);
        Scene scene = new Scene(l1, 800, 800);
        stage.setScene(scene);
        stage.setTitle("Checkers");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
