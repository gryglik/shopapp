package shopapp.gui.panes;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.VBox;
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
    messageArea.setPrefHeight(300);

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

    VBox vbox = new VBox(10);
    vbox.getChildren().addAll(subjectLabel, subjectField, messageLabel, messageArea, sendButton, statusLabel);
    vbox.getStyleClass().add("vbox");

    AnchorPane.setTopAnchor(vbox, 0.0);
    AnchorPane.setBottomAnchor(vbox, 0.0);
    AnchorPane.setLeftAnchor(vbox, 0.0);
    AnchorPane.setRightAnchor(vbox, 0.0);
    pane.getChildren().add(vbox);
  }
}
