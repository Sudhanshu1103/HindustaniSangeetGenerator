module HindustaniSangeetGenerator {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens main.ui to javafx.fxml;

    exports main;
    exports main.ui;
    exports main.generator;
    exports main.midi;
    exports main.raag;
}

