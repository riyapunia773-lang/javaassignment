package view;

import controller.CurrencyController;
import javafx.geometry.Insets;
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

    public void show(Stage owner) {

        Stage stage = new Stage();
        stage.initOwner(owner);
        stage.initModality(Modality.APPLICATION_MODAL);

        TextField codeField = new TextField();
        codeField.setPromptText("Currency code");

        TextField nameField = new TextField();
        nameField.setPromptText("Currency name");

        TextField rateField = new TextField();
        rateField.setPromptText("Exchange rate");

        Label errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red;");

        Button saveButton = new Button("Save");
        Button cancelButton = new Button("Cancel");

        saveButton.setOnAction(e -> {
            try {
                controller.addCurrency(
                        codeField.getText(),
                        nameField.getText(),
                        Double.parseDouble(rateField.getText())
                );

                stage.close();

            } catch (Exception ex) {
                errorLabel.setText("Error: " + ex.getMessage());
            }
        });

        cancelButton.setOnAction(e -> stage.close());

        VBox root = new VBox(10,
                codeField,
                nameField,
                rateField,
                saveButton,
                cancelButton,
                errorLabel
        );

        root.setPadding(new Insets(20));

        stage.setTitle("Add Currency");
        stage.setScene(new Scene(root, 350, 280));
        stage.showAndWait();
    }
}