package shopapp.gui.panes;

import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
// import lombok.Getter;

public class ManagerAdministrationPanel extends WelcomePanel {
    public ManagerAdministrationPanel(Stage stage) {
        super(stage);
        pane.getStyleClass().add("manager-administration-panel");

        // GridPane gridPane = new GridPane();
        // gridPane.setPadding(new Insets(10));
        // gridPane.setAlignment(Pos.TOP_LEFT);
        // gridPane.setHgap(10);
        // gridPane.setVgap(10);

        // AnchorPane.setTopAnchor(gridPane, 0.0);
        // AnchorPane.setBottomAnchor(gridPane, 0.0);
        // AnchorPane.setLeftAnchor(gridPane, 0.0);
        // AnchorPane.setRightAnchor(gridPane, 0.0);

        // VBox titleBox = new VBox(10); // 10 px odstępu między elementami
        // // titleBox.setMaxWidth(Double.MAX_VALUE);
        // // GridPane.setHalignment(titleBox, javafx.geometry.HPos.CENTER);
        // // GridPane.setValignment(titleBox, javafx.geometry.VPos.TOP);

        // Label titleLabel = new Label("Panel administracyjny");
        // Separator titleSeparator = new Separator();
        // titleSeparator.setMaxWidth(Double.MAX_VALUE);

        // titleBox.getChildren().addAll(titleLabel, titleSeparator);
        // // titleBox.setAlignment(Pos.CENTER);

        // Label employeeIdLabel = new Label("ID pracownika:");
        // TextField employeeIdField = new TextField();
        // employeeIdField.setPromptText("Podaj ID pracownika");

        // Label nameLabel = new Label("Imię i nazwisko:");
        // TextField nameField = new TextField();
        // nameField.setPromptText("Podaj imię i nazwisko");
        // gridPane.add(titleBox, 0, 0); // Dodanie VBox do pierwszej komórki (kolumna 0, wiersz 0)
        // Separator nameFieldSeparator = new Separator();
        // nameFieldSeparator.setMaxWidth(Double.MAX_VALUE);

        // gridPane.add(employeeIdLabel, 0, 1); // Dodanie etykiety do drugiej komórki (kolumna 0, wiersz 1)
        // gridPane.add(employeeIdField, 1, 1); // Dodanie pola tekstowego do pierwszej komórki (kolumna 0, wiersz 1)

        // gridPane.add(nameLabel, 0, 2); // Dodanie etykiety do trzeciej komórki (kolumna 0, wiersz 2)
        // gridPane.add(nameField, 1, 2); // Dodanie pola tekstowego do trzeciej komórki (kolumna 1, wiersz 2)
        // gridPane.add(nameFieldSeparator, 0, 3, 2, 1); // Dodanie separatora do czwartej komórki (kolumna 0, wiersz 3)

        // pane.getChildren().add(gridPane);


        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(10);
        gridPane.setVgap(10);

        // Rozciąganie GridPane w AnchorPane
        AnchorPane.setTopAnchor(gridPane, 0.0);
        AnchorPane.setBottomAnchor(gridPane, 0.0);
        AnchorPane.setLeftAnchor(gridPane, 0.0);
        AnchorPane.setRightAnchor(gridPane, 0.0);

        // Ustawienie rozciągania kolumn
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(30); // Pierwsza kolumna zajmuje 30% szerokości
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(70); // Druga kolumna zajmuje 70% szerokości
        col2.setHgrow(Priority.ALWAYS); // Rozciąganie drugiej kolumny
        gridPane.getColumnConstraints().addAll(col1, col2);

        // VBox z tytułem
        VBox titleBox = new VBox(10);
        Label titleLabel = new Label("Panel administracyjny");
        Separator titleSeparator = new Separator();
        titleBox.getChildren().addAll(titleLabel, titleSeparator);

        // Elementy formularza
        Label employeeIdLabel = new Label("ID pracownika:");
        TextField employeeIdField = new TextField();
        employeeIdField.setPromptText("Podaj ID pracownika");

        Label nameLabel = new Label("Imię i nazwisko:");
        TextField nameField = new TextField();
        nameField.setPromptText("Podaj imię i nazwisko");

        // Separator między polami tekstowymi
        Separator nameFieldSeparator = new Separator();
        nameFieldSeparator.setMaxWidth(Double.MAX_VALUE);

        // Dodanie elementów do GridPane
        gridPane.add(titleBox, 0, 0, 2, 1); // Tytuł zajmuje 2 kolumny
        gridPane.add(employeeIdLabel, 0, 1); // Label w kolumnie 0, wiersz 1
        gridPane.add(employeeIdField, 1, 1); // TextField w kolumnie 1, wiersz 1
        gridPane.add(nameLabel, 0, 2); // Label w kolumnie 0, wiersz 2
        gridPane.add(nameField, 1, 2); // TextField w kolumnie 1, wiersz 2
        gridPane.add(nameFieldSeparator, 0, 3, 2, 1); // Separator zajmuje 2 kolumny

        // Rozciąganie TextField
        GridPane.setHgrow(employeeIdField, Priority.ALWAYS);
        GridPane.setHgrow(nameField, Priority.ALWAYS);

        // Dodanie GridPane do głównego AnchorPane
        pane.getChildren().add(gridPane);
}
}


// REsults
        // GridPane innerGrid = new GridPane();
        // innerGrid.setPadding(new Insets(10));
        // innerGrid.setHgap(10); // Odstęp między kolumnami
        // innerGrid.setVgap(10); // Odstęp między wierszami
        // innerGrid.setAlignment(Pos.CENTER); // Wyśrodkowanie tabeli w oknie

        // // Dodanie nagłówków
        // Label header1 = new Label("Nagłówek 1");
        // Label header2 = new Label("Nagłówek 2");
        // Label header3 = new Label("Nagłówek 3");

        // Stylizacja nagłówków
        // header1.setStyle("-fx-font-weight: bold; -fx-border-color: black; -fx-padding: 5;");
        // header2.setStyle("-fx-font-weight: bold; -fx-border-color: black; -fx-padding: 5;");
        // header3.setStyle("-fx-font-weight: bold; -fx-border-color: black; -fx-padding: 5;");

        // Dodanie nagłówków do pierwszego wiersza
        // innerGrid.add(header1, 0, 0);
        // innerGrid.add(header2, 1, 0);
        // innerGrid.add(header3, 2, 0);

        // // Dodanie zawartości tabeli (4 wiersze, 3 kolumny)
        // for (int row = 1; row <= 4; row++) { // Wiersze zaczynają się od 1, ponieważ 0 zajmują nagłówki
        //     for (int col = 0; col < 3; col++) { // 3 kolumny
        //         Label label = new Label("W" + row + ", K" + col); // Tekst wskazujący pozycję
        //         label.setStyle("-fx-border-color: black; -fx-padding: 5;"); // Stylizacja
        //         innerGrid.add(label, col, row);
        //     }
        // }

        // // Rozciągnięcie kolumn (opcjonalnie)
        // ColumnConstraints colConstraints = new ColumnConstraints();
        // colConstraints.setPercentWidth(33); // Każda kolumna zajmuje 33% szerokości
        // innerGrid.getColumnConstraints().addAll(colConstraints, colConstraints, colConstraints);


      //   GridPane innerGrid = new GridPane();
      //   innerGrid.setPadding(new Insets(10));
      //   innerGrid.setHgap(0); // Brak odstępów między kolumnami (separator dodaje odstęp)
      //   innerGrid.setVgap(0); // Brak odstępów między wierszami (separator dodaje odstęp)
      //   innerGrid.setAlignment(Pos.CENTER); // Wyśrodkowanie tabeli w oknie

      //   // Dodanie nagłówków
      //   Label header1 = new Label("Nagłówek 1");
      //   Label header2 = new Label("Nagłówek 2");
      //   Label header3 = new Label("Nagłówek 3");

      //   // Dodanie nagłówków do pierwszego wiersza
      //   innerGrid.add(header1, 0, 0);
      //   innerGrid.add(createVerticalSeparator(), 1, 0); // Separator pionowy
      //   innerGrid.add(header2, 2, 0);
      //   innerGrid.add(createVerticalSeparator(), 3, 0); // Separator pionowy
      //   innerGrid.add(header3, 4, 0);

      //   // Dodanie zawartości tabeli (4 wiersze, 3 kolumny)
      //   for (int row = 1; row <= 4; row++) { // Wiersze zaczynają się od 1, ponieważ 0 zajmują nagłówki
      //       for (int col = 0; col < 3; col++) { // 3 kolumny
      //           Label label = new Label("W" + row + ", K" + col); // Tekst wskazujący pozycję
      //           label.setPadding(new Insets(5)); // Odstęp wewnętrzny
      //           innerGrid.add(label, col * 2, row); // Kolumny liczone co 2 (z separatorami)

      //           if (col < 2) { // Separator między kolumnami, ale nie na końcu
      //               innerGrid.add(createVerticalSeparator(), col * 2 + 1, row);
      //           }
      //       }
      //       // Separator poziomy między wierszami, ale nie na końcu
      //       if (row < 4) {
      //           innerGrid.add(createHorizontalSeparator(), 0, row + 1, 5, 1); // Rozciągnięcie na 5 kolumn
      //       }
      //   }

      //   // Rozciągnięcie kolumn
      //   for (int i = 0; i < 5; i++) { // 3 kolumny danych + 2 kolumny separatorów
      //       ColumnConstraints colConstraints = new ColumnConstraints();
      //       if (i % 2 == 0) {
      //           colConstraints.setHgrow(Priority.ALWAYS); // Dane kolumny
      //       } else {
      //           colConstraints.setMaxWidth(5); // Separator
      //       }
      //       innerGrid.getColumnConstraints().add(colConstraints);
      //   }

      //   gridPane.add(innerGrid, 0, 4, 2, 1); // Dodanie tabeli do piątej komórki (kolumna 0, wiersz 4)

      //   pane.getChildren().add(gridPane);
      // }
      //   private Separator createVerticalSeparator() {
      //       Separator separator = new Separator();
      //       separator.setOrientation(javafx.geometry.Orientation.VERTICAL);
      //       return separator;
      //   }

      //   // Tworzenie poziomego separatora
      //   private Separator createHorizontalSeparator() {
      //       Separator separator = new Separator();
      //       separator.setOrientation(javafx.geometry.Orientation.HORIZONTAL);
      //       return separator;
      //   }