//package org.example.guieditor;
//
//import javafx.application.Application;
//import javafx.geometry.Pos;
//import javafx.scene.Scene;
//import javafx.scene.control.Button;
//import javafx.scene.control.Label;
//import javafx.scene.layout.HBox;
//import javafx.scene.layout.VBox;
//import javafx.stage.Stage;
//
//public class Main extends Application {
//
//    @Override
//    public void start(Stage stage) {
//
//        VBox root = new VBox(15);
//        root.setAlignment(Pos.CENTER);
//
//        Label display = new Label("");
//        display.setStyle("-fx-font-size: 28px; -fx-min-height: 50px;");
//        display.setMinWidth(200);
//        display.setAlignment(Pos.CENTER_RIGHT);
//
//        HBox row1 = new HBox(10, new Button("1"), new Button("2"), new Button("3"), new Button("+"));
//        HBox row2 = new HBox(10, new Button("4"), new Button("5"), new Button("6"), new Button("-"));
//        HBox row3 = new HBox(10, new Button("7"), new Button("8"), new Button("9"), new Button("*"));
//        HBox row4 = new HBox(10, new Button("0"), new Button("C"), new Button("="), new Button("/"));
//
//        for (HBox row : new HBox[]{row1, row2, row3, row4}) {
//            row.setAlignment(Pos.CENTER);
//            for (var node : row.getChildren()) {
//                Button b = (Button) node;
//
//                b.setMinSize(60, 60);
//                b.setStyle("-fx-font-size:18px;");
//
//                b.setOnAction(e -> {
//                    String text = b.getText();
//                    switch (text) {
//                        case "C":
//                            display.setText("");
//                            break;
//                        default:
//                            display.setText(display.getText() + text);
//                    }
//                });
//            }
//        }
//
//        root.getChildren().addAll(display, row1, row2, row3, row4);
//
//        Scene scene = new Scene(root, 400, 450);
//        stage.setTitle("Kalkulačka");
//        stage.setScene(scene);
//        stage.show();
//    }
//
//    public static void main(String[] args) {
//        launch();
//    }
//}