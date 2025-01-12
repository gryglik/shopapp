package shopapp.gui.dialogs;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;
import shopapp.model.Item;
import shopapp.service.ItemService;

import java.io.File;

public class AddItemDialog{
    private final ItemService itemService = new ItemService();

    public AddItemDialog(Stage stage) {
        Stage newItemStage = new Stage();
        newItemStage.setTitle("Dodaj produkt");

        newItemStage.initModality(Modality.APPLICATION_MODAL);
        newItemStage.initOwner(stage);

        GridPane mainGridPane = createMainGridPane(newItemStage);

        Scene scene = new Scene(mainGridPane, 400, 400);
        scene.getStylesheets().add(getClass().getResource("/stylesheets/MainStyle.css").toExternalForm());
        newItemStage.setResizable(false);
        newItemStage.setScene(scene);
        newItemStage.showAndWait();
    }

    private GridPane createMainGridPane(Stage newItemStage) {
        GridPane mainGridPane = new GridPane();
        mainGridPane.setPadding(new Insets(10));
        mainGridPane.setHgap(20);
        mainGridPane.setVgap(10);

        Label nameLabel = new Label("Nazwa:");
        TextField nameField = new TextField();
        nameField.setPromptText("Wprowadź nazwę");

        Label priceLabel = new Label("Cena:");
        TextField priceField = new TextField();
        priceField.setPromptText("Wprowadź cenę");

        Label colourLabel = new Label("Kolor:");
        TextField colourField = new TextField();
        colourField.setPromptText("Wprowadź kolor");

        Label lengthLabel = new Label("Długość:");
        TextField lengthField = new TextField();
        lengthField.setPromptText("Wprowadź długość");

        Label widthLabel = new Label("Szerokość:");
        TextField widthField = new TextField();
        widthField.setPromptText("Wprowadź szerokość");

        Label heightLabel = new Label("Wysokość:");
        TextField heightField = new TextField();
        heightField.setPromptText("Wprowadź wysokość");

        TextField filePathField = new TextField();
        filePathField.setPromptText("Brak pliku");

        Button chooseFileButton = new Button("Wybierz plik");
        chooseFileButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Pliki JPEG", "*.jpeg", "*.jpg"));

            File file = fileChooser.showOpenDialog(newItemStage);

            if (file != null) {
                filePathField.setText(file.getAbsolutePath());
            }
        });

        Button addButton = new Button("Dodaj");

        mainGridPane.add(nameLabel, 0, 1);
        mainGridPane.add(nameField, 1, 1);
        mainGridPane.add(priceLabel, 0, 2);
        mainGridPane.add(priceField, 1, 2);
        mainGridPane.add(colourLabel, 0, 3);
        mainGridPane.add(colourField, 1, 3);
        mainGridPane.add(lengthLabel, 0, 4);
        mainGridPane.add(lengthField, 1, 4);
        mainGridPane.add(widthLabel, 0, 5);
        mainGridPane.add(widthField, 1, 5);
        mainGridPane.add(heightLabel, 0, 6);
        mainGridPane.add(heightField, 1, 6);
        mainGridPane.add(filePathField, 1, 7);
        mainGridPane.add(chooseFileButton, 0, 7);
        mainGridPane.add(addButton, 1, 8);

        addButton.setOnAction(event -> {

            if (nameField.getText().isEmpty() || priceField.getText().isEmpty() || colourField.getText().isEmpty() ||
                    lengthField.getText().isEmpty() || widthField.getText().isEmpty() || heightField.getText().isEmpty()) {
                ErrorDialog.showErrorDialog(
                        "Error",
                        "Błedne dane",
                        "Błąd: Wszystkie pola muszą być wypełnione!");
            } else {
                try {
                    Item item = new Item(
                        null,
                        nameField.getText(),
                        Float.parseFloat(priceField.getText()),
                        colourField.getText(),
                        Integer.parseInt(lengthField.getText()),
                        Integer.parseInt(widthField.getText()),
                        Integer.parseInt(heightField.getText()),
                        filePathField.getText()
                    );

                    if(itemService.exists(item)){
                        ErrorDialog.showErrorDialog(
                                "Error",
                                "Błedne dane",
                                "Błąd: Taki produkt już istnieje!");
                    }else{
                        try {
                            itemService.create(item);
                            newItemStage.close();
                        } catch (Exception e) {
                            ErrorDialog.showErrorDialog(
                                    "Error",
                                    "Nie udało się dodać produktu do zamówienia",
                                    "Nie udało się dodać produktu do katalogu: " + e.getMessage());
                        }
                    }
                }catch (NumberFormatException e) {
                    ErrorDialog.showErrorDialog(
                            "Błąd danych",
                            "Błąd parsowania danych",
                            "Nieprawidłowy format liczby: " + e.getMessage());
                }catch (IllegalArgumentException e) {
                    ErrorDialog.showErrorDialog(
                            "Błąd danych",
                            "Błąd w danych wejściowych",
                            "Błąd: " + e.getMessage());
                }
            }
        });

        return mainGridPane;
    }
}