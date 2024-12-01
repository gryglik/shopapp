module pap {
  requires java.desktop;
  requires javafx.fxml;
  requires transitive javafx.graphics;
  requires transitive javafx.controls;
  opens pap to javafx.fxml;
  exports pap;
  exports pap.panes;
}
