package main.ui;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import main.generator.MusicGenerator;

public class MainUI extends Application {

    private TextField bandishField;
    private ComboBox<String> raagSuchi;
    private ComboBox<String> vadyaSuchi;
    private ComboBox<String> layaSuchi;
    private Button sangeetButton;
    private MusicGenerator sangeetYantra;

    @Override
    public void start(Stage manch) {

        sangeetYantra = new MusicGenerator();

// Title

        Label shirshak = new Label("Hindustani Sangeet Generator");

// Bandish input

        Label bandishLabel = new Label("Bandish likhiye (Sa Re Ga...):");
        bandishField = new TextField();

// Raag selection

        Label raagLabel = new Label("Raag chuniyega:");
        raagSuchi = new ComboBox<>();
        raagSuchi.getItems().addAll(
                "Yaman",
                "Bhairav",
                "Bilawal"
        );
        raagSuchi.setValue("Yaman");

// Vadya selection

        Label vadyaLabel = new Label("Vadya chuniyega:");
        vadyaSuchi = new ComboBox<>();
        vadyaSuchi.getItems().addAll(
                "Sitar",
                "Bansuri",
                "Sarangi",
                "Tanpura"
        );

        vadyaSuchi.setValue("Sitar");

// Laya selection

        Label layaLabel = new Label("Laya chuniyega:");
        layaSuchi = new ComboBox<>();
        layaSuchi.getItems().addAll(
                "Vilambit",
                "Madhya",
                "Drut"
        );
        layaSuchi.setValue("Madhya");

// Generate button

        sangeetButton = new Button("Sangeet utpann kariye");
        sangeetButton.setOnAction(e -> sangeetUtpannKaro());

// Layout

        VBox vinyas = new VBox(10);
        vinyas.setPadding(new Insets(20));
        vinyas.getChildren().addAll(

                shirshak,
                bandishLabel,
                bandishField,
                raagLabel,
                raagSuchi,
                vadyaLabel,
                vadyaSuchi,
                layaLabel,
                layaSuchi,
                sangeetButton
        );

        Scene drishya = new Scene(vinyas, 400, 400);
        manch.setTitle("Hindustani Sangeet Yantra");
        manch.setScene(drishya);
        manch.show();
    }

// Generate Music

    private void sangeetUtpannKaro() {

        String bandish = bandishField.getText();
        String raag = raagSuchi.getValue();
        String vadya = vadyaSuchi.getValue();
        String laya = layaSuchi.getValue();

        if (bandish == null || bandish.isEmpty()) {

            trutiDikhaye("Kripya bandish likhiye.");
            return;

        }

        sangeetYantra.setVadya(vadya);
        sangeetYantra.setLaya(laya);
                boolean bajayaGaya = sangeetYantra.utpannKaro(bandish, raag);

                if (!bajayaGaya) {
                        trutiDikhaye("Koi valid swar nahi mila. Udaharan: Sa Re Ga Ma Pa Dha Ni");
                }

    }

// Error alert

    private void trutiDikhaye(String sandesh) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Truti");
        alert.setContentText(sandesh);
        alert.show();

    }

    public static void main(String[] args) {

        launch(args);

    }

}
