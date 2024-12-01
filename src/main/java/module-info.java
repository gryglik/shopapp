module pap {
  requires java.desktop;
  requires transitive javafx.graphics;
  requires transitive javafx.controls;

  exports pap.gui;
  exports pap.gui.panes;
  exports pap.model;
  exports pap.repository;

  exports pap;
}
