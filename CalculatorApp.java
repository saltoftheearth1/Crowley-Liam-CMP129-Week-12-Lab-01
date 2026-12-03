import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CalculatorApp extends Application {
    private TextField display;
    private double firstOperand;
    private String operator = "";
    private boolean startNewNumber = true;

    @Override
    public void start(Stage primaryStage) {
        display = new TextField("0");
        display.setEditable(false);
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setStyle("-fx-font-size: 20px;");

        GridPane grid = new GridPane();
        grid.setHgap(5);
        grid.setVgap(5);

        String[] labels = {"7", "8", "9", "/", "4", "5", "6", "*",
                           "1", "2", "3", "-", "C", "0", "=", "+"};

        // create the buttons and assign their handlers
        for (int i = 0; i < labels.length; i++) {
            String label = labels[i];
            Button button = new Button(label);
            button.setPrefSize(75, 55);
            button.setStyle("-fx-font-size: 18px;");

            if (label.equals("C")) {
                button.setOnAction(e -> clear());
            } else if (label.equals("=")) {
                button.setOnAction(e -> calculate());
            } else if ("+-*/".contains(label)) {
                button.setOnAction(this::handleOperator);
            } else {
                button.setOnAction(this::handleDigit);
            }

            grid.add(button, i % 4, i / 4);
        }

        VBox root = new VBox(10, display, grid);
        root.setPadding(new Insets(10));
        primaryStage.setTitle("Simple Calculator");
        primaryStage.setScene(new Scene(root));
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    // shared handler for all digit buttons
    private void handleDigit(ActionEvent event) {
        Button button = (Button) event.getSource();
        String digit = button.getText();

        if (startNewNumber || display.getText().equals("0")) {
            display.setText(digit);
            startNewNumber = false;
        } else {
            display.appendText(digit);
        }
    }

    // save the first number and selected operator
    private void handleOperator(ActionEvent event) {
        if (display.getText().startsWith("Error")) {
            return;
        }

        Button button = (Button) event.getSource();
        firstOperand = Double.parseDouble(display.getText());
        operator = button.getText();
        startNewNumber = true;
    }

    private void calculate() {
        if (operator.isEmpty() || startNewNumber) {
            return;
        }

        double secondOperand = Double.parseDouble(display.getText());
        double result;

        // perform the operation that was selected
        switch (operator) {
            case "+":
                result = firstOperand + secondOperand;
                break;
            case "-":
                result = firstOperand - secondOperand;
                break;
            case "*":
                result = firstOperand * secondOperand;
                break;
            case "/":
                if (secondOperand == 0) {
                    clear();
                    display.setText("Error: Cannot divide by zero");
                    return;
                }
                result = firstOperand / secondOperand;
                break;
            default:
                return;
        }

        String resultText = Double.toString(result);
        if (resultText.endsWith(".0")) {
            resultText = resultText.substring(0, resultText.length() - 2);
        }
        display.setText(resultText);
        operator = "";
        startNewNumber = true;
    }

    // reset the calculator
    private void clear() {
        display.setText("0");
        firstOperand = 0;
        operator = "";
        startNewNumber = true;
    }

    public static void main(String[] args) {
        launch(args);
    }
}