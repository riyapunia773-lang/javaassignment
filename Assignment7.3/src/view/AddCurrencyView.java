package view;

import controller.CurrencyController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class AddCurrencyView {

    private final CurrencyController controller;

    public AddCurrencyView(CurrencyController controller) {
        this.controller = controller;
    }

    public void show(Stage parentStage) {

        Stage newStage = new Stage();

        newStage.initOwner(parentStage);
        newStage.initModality(Modality.WINDOW_MODAL);

        Label title = new Label("Add New Currency");

        title.setStyle(
                "-fx-font-size: 22px; -fx-font-weight: bold;"
        );

        TextField codeField = new TextField();
        codeField.setPromptText("Example: GBP");

        TextField nameField = new TextField();
        nameField.setPromptText("Example: British Pound");

        TextField rateField = new TextField();
        rateField.setPromptText("Example: 0.85");

        Label errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red;");
        errorLabel.setWrapText(true);

        Button saveButton = new Button("Save Currency");
        Button cancelButton = new Button("Cancel");

        saveButton.setMaxWidth(Double.MAX_VALUE);
        cancelButton.setMaxWidth(Double.MAX_VALUE);

        saveButton.setOnAction(e -> {

            try {

                String code = codeField.getText().trim();
                String name = nameField.getText().trim();

                double rate = Double.parseDouble(
                        rateField.getText().trim()
                );

                controller.addCurrency(code, name, rate);

                newStage.close();

            } catch (NumberFormatException ex) {

                errorLabel.setText("Enter a valid exchange rate.");

            } catch (IllegalArgumentException ex) {

                errorLabel.setText(ex.getMessage());

            } catch (Exception ex) {

                errorLabel.setText(
                        "Unable to save currency to database."
                );

                ex.printStackTrace();
            }
        });

        cancelButton.setOnAction(e -> newStage.close());

        VBox root = new VBox(10);

        root.setPadding(new Insets(25));
        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(
                title,
                new Label("Currency Code"),
                codeField,
                new Label("Currency Name"),
                nameField,
                new Label("Exchange Rate"),
                rateField,
                saveButton,
                cancelButton,
                errorLabel
        );

        Scene scene = new Scene(root, 350, 420);

        newStage.setTitle("Add Currency");
        newStage.setScene(scene);
        newStage.showAndWait();
    }
}
