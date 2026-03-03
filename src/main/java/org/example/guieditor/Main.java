package org.example.guieditor;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javax.script.ScriptEngineManager;
import javax.script.ScriptEngine;
import javax.script.ScriptException;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        VBox root = new VBox(10);

        // display label
        Label display = new Label("");
        display.setStyle("-fx-font-size: 24px; -fx-min-height: 40px;");

        // tlačítka čísla
        HBox row1 = new HBox(10, new Button("1"), new Button("2"), new Button("3"), new Button("+"));
        HBox row2 = new HBox(10, new Button("4"), new Button("5"), new Button("6"), new Button("-"));
        HBox row3 = new HBox(10, new Button("7"), new Button("8"), new Button("9"), new Button("*"));
        HBox row4 = new HBox(10, new Button("0"), new Button("C"), new Button("="), new Button("/"));

        // přidáme do VBox
        root.getChildren().addAll(row1, row2, row3, row4, display);

        // všechny tlačítka kromě "=" a "C" přidávají text do display
        for (HBox row : new HBox[]{row1, row2, row3, row4}) {
            for (var node : row.getChildren()) {
                Button b = (Button) node;
                b.setOnAction(e -> {
                    String text = b.getText();
                    switch (text) {
                        case "C":
                            display.setText("");
                            break;
                        case "=":
                            try {
                                ScriptEngine engine = new ScriptEngineManager().getEngineByName("JavaScript");
                                Object result = engine.eval(display.getText());
                                display.setText(result.toString());
                            } catch (ScriptException ex) {
                                display.setText("Chyba");
                            }
                            break;
                        default:
                            display.setText(display.getText() + text);
                    }
                });
            }
        }

        Scene scene = new Scene(root, 250, 300);
        stage.setTitle("Mini kalkulačka");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}