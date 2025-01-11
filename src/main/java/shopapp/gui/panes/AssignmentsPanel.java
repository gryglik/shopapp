package shopapp.gui.panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.Separator;
import javafx.stage.Stage;
import lombok.Getter;

@Getter
public class AssignmentsPanel extends WelcomePanel {
  private final Button newOrderButton;
  private final Button checkStateButton;
  private final Button problemButton;
  private final Button manageButton;
  private final Button catalogueButton;
  private final Button searchButton;
  private final Button addItemButton;

  public AssignmentsPanel(Stage stage) {
    super(stage);
    pane.getStyleClass().add("assignments-panel");

    VBox content = new VBox(15);
    content.setAlignment(Pos.TOP_LEFT);
    content.setPadding(new Insets(15));

    // content-buttons
    newOrderButton = new Button("Nowe Zamówienie");
    newOrderButton.getStyleClass().add("assignments-panel-button");
    content.getChildren().add(newOrderButton);

    Separator separator1 = new Separator();
    separator1.getStyleClass().add("separator");
    content.getChildren().add(separator1);

    // checkStateButton
    checkStateButton = new Button("Sprawdź Status");
    checkStateButton.getStyleClass().add("assignments-panel-button");
    content.getChildren().add(checkStateButton);

    Separator separator2 = new Separator();
    separator2.getStyleClass().add("separator");
    content.getChildren().add(separator2);

    // problemButton
    problemButton = new Button("Zgłoś problem");
    problemButton.getStyleClass().add("assignments-panel-button");
    content.getChildren().add(problemButton);

    Separator separator3 = new Separator();
    separator3.getStyleClass().add("separator");
    content.getChildren().add(separator3);

    // manageButton
    manageButton = new Button("Zarządzaj");
    manageButton.getStyleClass().add("assignments-panel-button");
    content.getChildren().add(manageButton);

    Separator separator4 = new Separator();
    separator4.getStyleClass().add("separator");
    content.getChildren().add(separator4);

    // manageButton
    catalogueButton = new Button("Katalog");
    catalogueButton.getStyleClass().add("assignments-panel-button");
    content.getChildren().add(catalogueButton);

    Separator separator5 = new Separator();
    separator5.getStyleClass().add("separator");
    content.getChildren().add(separator5);

    // searchButton
    searchButton = new Button("Wyszukaj");
    searchButton.getStyleClass().add("assignments-panel-button");
    content.getChildren().add(searchButton);

    Separator separator6 = new Separator();
    separator6.getStyleClass().add("separator");
    content.getChildren().add(separator6);

    // addItemButton
    addItemButton = new Button("Dodaj do magazynu");
    addItemButton.getStyleClass().add("assignments-panel-button");
    content.getChildren().add(addItemButton);

    pane.getChildren().add(content);
  }
}
