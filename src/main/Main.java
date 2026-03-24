package main;

import javafx.application.Application;
import javafx.stage.Stage;
import main.ui.MainUI;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        MainUI ui = new MainUI();
        ui.start(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
