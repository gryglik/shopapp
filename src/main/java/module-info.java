module shopapp {
  requires java.desktop;
  requires transitive javafx.graphics;
  requires transitive javafx.controls;

  exports shopapp.gui;
  exports shopapp.gui.panes;
  exports shopapp.model;
  exports shopapp.repository;

  exports shopapp;
}
