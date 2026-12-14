package view;

import controller.CurrencyController;
import entity.Currency;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CurrencyView {

    private final CurrencyController controller =
            new CurrencyController();

    private final ComboBox<Currency> fromCurrency =
            new ComboBox<>();

    private final ComboBox<Currency> toCurrency =
            new ComboBox<>();

    private final TextField amountField = new TextField();

    private final Label resultLabel = new Label();

    private final Label errorLabel = new Label();

    public void start(Stage stage) {

        Label title = new Label("Currency Converter");

        title.setStyle(
                "-fx-font-size: 24px; -fx-font-weight: bold;"
        );

        amountField.setPromptText("Enter amount");

        fromCurrency.setPromptText("From currency");
        toCurrency.setPromptText("To currency");

        fromCurrency.setMaxWidth(Double.MAX_VALUE);
        toCurrency.setMaxWidth(Double.MAX_VALUE);

        Button convertButton = new Button("Convert");
        Button addButton = new Button("Add Currency");

        convertButton.setMaxWidth(Double.MAX_VALUE);
        addButton.setMaxWidth(Double.MAX_VALUE);

        errorLabel.setStyle("-fx-text-fill: red;");
        errorLabel.setWrapText(true);

        convertButton.setOnAction(e -> convert());

        addButton.setOnAction(e -> {

            AddCurrencyView addView =
                    new AddCurrencyView(controller);

            addView.show(stage);

            loadCurrencies();
        });

        VBox root = new VBox(12);

        root.setPadding(new Insets(25));
        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(
                title,
                new Label("Amount"),
                amountField,
                new Label("From Currency"),
                fromCurrency,
                new Label("To Currency"),
                toCurrency,
                convertButton,
                resultLabel,
                addButton,
                errorLabel
        );

        Scene scene = new Scene(root, 400, 450);

        stage.setTitle("Currency Converter");
        stage.setScene(scene);
        stage.show();

        loadCurrencies();
    }

    private void loadCurrencies() {

        try {

            var currencies = controller.getCurrencies();

            fromCurrency.getItems().setAll(currencies);
            toCurrency.getItems().setAll(currencies);

            errorLabel.setText("");

        } catch (Exception e) {

            errorLabel.setText(
                    "Unable to retrieve currencies from database."
            );

            e.printStackTrace();
        }
    }

    private void convert() {

        try {

            double amount =
                    Double.parseDouble(amountField.getText());

            double result = controller.convert(
                    amount,
                    fromCurrency.getValue(),
                    toCurrency.getValue()

            );

            resultLabel.setText(
                    String.format("%.2f %s",
                            result,
                            toCurrency.getValue().getCode())
            );

            errorLabel.setText("");

        } catch (Exception e) {

            resultLabel.setText("");

            errorLabel.setText(
                    "Enter a valid amount and select currencies."
            );
        }
    }
}
