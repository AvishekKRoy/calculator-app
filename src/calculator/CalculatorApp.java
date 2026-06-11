import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CalculatorApp extends Application{
    private TextField display;
    private String operator = "";
    private double num1 = 0;

    @Override
    public void start(Stage primaryStage){
        display = new TextField();
        display.setEditable(false);
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setPrefHeight(60);
        display.setStyle("-fx-font-size: 24px; -fx-background-color: #f4f4f4; -fx-border-color: #cccccc; -fx-border-radius: 5px;");
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 0, 0, 0));
        String[][] buttons = {
            {"7", "8", "9", "/"},
            {"4", "5", "6", "*"},
            {"1", "2", "3", "-"},
            {"C", "0", "=", "+"}
        };
        for (int i = 0; i < 4; i++){
            for (int j = 0; j < 4; j++) {
                String text = buttons[i][j];
                Button btn = new Button(text);
                btn.setPrefSize(65, 65);
                
                if (text.equals("C")){
                    btn.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-background-color: #ff4c4c; -fx-text-fill: white; -fx-cursor: hand;");
                } else if (text.equals("=")) {
                    btn.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-background-color: #4CAF50; -fx-text-fill: white; -fx-cursor: hand;");
                } else if (text.matches("[/*\\-+]")) {
                    btn.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-background-color: #e0e0e0; -fx-cursor: hand;");
                } else {
                    btn.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-background-color: #ffffff; -fx-border-color: #dcdcdc; -fx-cursor: hand;");
                }
                
                btn.setOnAction(e -> handleButtonPress(text));
                grid.add(btn, j, i);
            }
        }
        VBox root = new VBox(10, display, grid);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #fafafa;");

        Scene scene = new Scene(root, 330, 450);
        primaryStage.setTitle("Calculator App");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }
    private void handleButtonPress(String value){
        if (value.matches("[0-9]")){
            display.appendText(value);
        } else if (value.equals("C")){
            display.clear();
            num1 = 0;
            operator = "";
        } else if (value.equals("=")){
            if (!operator.isEmpty() && !display.getText().isEmpty()) {
                double num2 = Double.parseDouble(display.getText());
                double result = 0;
                switch (operator){
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "*": result = num1 * num2; break;
                    case "/": result = num2 != 0 ? num1 / num2 : 0; break;
                }
                if (result == (long) result){
                    display.setText(String.format("%d", (long) result));
                } else {
                    display.setText(String.valueOf(result));
                }
                operator = "";
            }
        } else {
            if (!display.getText().isEmpty()){
                num1 = Double.parseDouble(display.getText());
                operator = value;
                display.clear();
            }
        }
    }
    public static void main(String[] args){
        launch(args);
    }
}