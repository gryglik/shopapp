package shopapp.gui.panes;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import lombok.Setter;
import shopapp.gui.MainWindow;
import shopapp.service.EmailSender;

@Setter
public class ReportProblemPanel extends WelcomePanel{
  private String adminMail ="mateusz.wozniak0411@gmail.com";
  public ReportProblemPanel(Stage stage){
    super(stage);
    Label subjectLabel = new Label("Temat:");
    subjectLabel.getStyleClass().add("label");
    TextField subjectField = new TextField();
    subjectField.getStyleClass().add("text-field");
    subjectField.setPromptText("Wpisz temat zgłoszenia");

    Label messageLabel = new Label("Treść:");
    messageLabel.getStyleClass().add("label");
    TextArea messageArea = new TextArea();
    messageArea.setPromptText("Opisz szczegóły problemu");
    messageArea.setWrapText(true);

    Button sendButton = new Button("Wyślij");
    sendButton.getStyleClass().add("button");
    Label statusLabel = new Label();
    statusLabel.getStyleClass().add("label");

    sendButton.setOnAction(event -> {
      String subject = subjectField.getText();
      String message = messageArea.getText();

      if (subject.isEmpty() || message.isEmpty()) {
          statusLabel.setText("Uzupełnij wszystkie pola przed wysłaniem.");
          statusLabel.setTextFill(Color.RED);;
      } else {
        try {
          subject = MainWindow.getEmployee().getFirstName() + " " + MainWindow.getEmployee().getLastName() + ": " + subject;
          EmailSender.sendEmail(this.adminMail, subject, message);
          statusLabel.setText("Zgłoszenie wysłane pomyślnie.");
          statusLabel.setTextFill(Color.GREEN);
          subjectField.clear();
          messageArea.clear();
        } catch (Exception ex) {
          ex.printStackTrace();
          statusLabel.setText("Błąd podczas wysyłania zgłoszenia.");
          statusLabel.setTextFill(Color.RED);;
        }
      }
    });

    GridPane gridPane = new GridPane();
    gridPane.setPadding(new Insets(15));
    gridPane.setHgap(10);
    gridPane.setVgap(10);

    gridPane.add(subjectLabel, 0, 0);
    gridPane.add(subjectField, 1, 0);
    gridPane.add(messageLabel, 0, 1);
    gridPane.add(messageArea, 1, 1);
    gridPane.add(sendButton, 1, 2);
    gridPane.add(statusLabel, 1, 3);

    AnchorPane.setTopAnchor(gridPane, 0.0);
    AnchorPane.setBottomAnchor(gridPane, 0.0);
    AnchorPane.setLeftAnchor(gridPane, 0.0);
    AnchorPane.setRightAnchor(gridPane, 0.0);
    pane.getChildren().add(gridPane);
  }
}
