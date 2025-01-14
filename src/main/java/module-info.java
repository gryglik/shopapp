module shopapp {
  requires java.desktop;
  requires transitive javafx.graphics;
  requires transitive javafx.controls;
  requires jakarta.persistence;
  requires static lombok;
  requires org.hibernate.orm.core;
  requires java.mail;
  requires java.base;
  requires javafx.base;

  exports shopapp.gui;
  exports shopapp.gui.panes;
  exports shopapp.model;
  exports shopapp.repository;
  exports shopapp.service;

  exports shopapp;

  opens shopapp.model to org.hibernate.orm.core;
}
