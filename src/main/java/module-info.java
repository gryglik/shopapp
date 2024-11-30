module pap {
  requires java.desktop;
  requires javafx.controls;
  requires javafx.fxml;
  requires transitive javafx.graphics;
  opens pap to javafx.fxml;
  exports pap;
}
