package view;

import controller.CurrencyController;
import entity.Currency;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CurrencyView {

    private final CurrencyController controller =
            new CurrencyController();

    private final ComboBox<Currency> fromBox = new ComboBox<>();
    private final ComboBox<Currency> toBox = new ComboBox<>();
    private final TextField amountField = new TextField();
    private final Label resultLabel = new Label();
    private final Label errorLabel = new Label();

    public void show(Stage stage) {

        amountField.setPromptText("Enter amount");

        fromBox.setPromptText("Source currency");
        toBox.setPromptText("Target currency");

        Button convertButton = new Button("Convert");
        Button addButton = new Button("Add Currency");

        convertButton.setOnAction(e -> convert());

        addButton.setOnAction(e -> {
            AddCurrencyView addView = new AddCurrencyView(controller);
            addView.show(stage);
            loadCurrencies();
        });

        errorLabel.setStyle("-fx-text-fill: red;");

        VBox root = new VBox(10,
                new Label("Currency Converter"),
                amountField,
                fromBox,
                toBox,
                convertButton,
                resultLabel,
                addButton,
                errorLabel
        );

        root.setPadding(new Insets(20));

        stage.setTitle("Currency Converter");
        stage.setScene(new Scene(root, 400, 350));

        loadCurrencies();

        stage.show();
    }

    private void convert() {
        try {
            errorLabel.setText("");
            resultLabel.setText("");

            double amount = Double.parseDouble(amountField.getText());

            double result = controller.convert(
                    amount,
                    fromBox.getValue(),
                    toBox.getValue()
            );

            resultLabel.setText(
                    String.format("Result: %.2f", result)
            );

        } catch (Exception e) {
            errorLabel.setText("Conversion failed: " + e.getMessage());
        }
    }

    private void loadCurrencies() {
        try {
            fromBox.getItems().setAll(controller.getCurrencies());
            toBox.getItems().setAll(fromBox.getItems());
            errorLabel.setText("");

        } catch (Exception e) {
            errorLabel.setText("Unable to retrieve currencies.");
            e.printStackTrace();
        }
    }
}