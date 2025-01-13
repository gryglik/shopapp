package shopapp.gui;

import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import lombok.Getter;
import shopapp.gui.panes.AddToWareHousePanel;
import shopapp.gui.panes.AssignmentsPanel;
import shopapp.gui.panes.CataloguePanel;
import shopapp.gui.panes.DailyTimeTablePanel;
import shopapp.gui.panes.ManagerAdministrationPanel;
import shopapp.gui.panes.ManagerAssignTasksPanel;
import shopapp.gui.panes.MonthlyScheduePanel;
import shopapp.gui.panes.NewOrderPanel;
import shopapp.gui.panes.OrderStatusPanel;
import shopapp.gui.panes.ReportProblemPanel;
import shopapp.gui.panes.SettingsPanel;
import shopapp.gui.panes.SidePanel;
import shopapp.gui.panes.SlidingPanel;
import shopapp.gui.panes.StartPanel;
import shopapp.gui.panes.TopPanel;
import shopapp.gui.panes.WareHousePanel;
import shopapp.model.Employee;


public class MainWindow {
  @Getter
  static Employee employee;

  public void start(Employee user) {
    employee = user;
    Stage stage = new Stage();
    AnchorPane root = new AnchorPane();

    // panele które się nie zmieniają wystarczy zainicjalizować na początku
    // te które powinnny się zmieniać/resetować - przy kliknięciu
    // Nowe zamówienie, Sprawdź status, Dodaj przedmiot - resetowane
    // Grafik dzienny, Magazyn - resetowane

    // Welcome Panel
    StartPanel startPanel = new StartPanel(stage);
    root.getChildren().add(startPanel.getPane());

    // Assignments Panel - dla każdego typu pracownika inny panel
    AssignmentsPanel assignmentsPanel = new AssignmentsPanel(stage);
    // Poprawić timetable, aby było tworzone na podstawie id użytkownika
    // a data autmoatycznie pobierana z systemu
    DailyTimeTablePanel dailyTimeTable = new DailyTimeTablePanel(stage, employee);
    MonthlyScheduePanel monthlySchedue = new MonthlyScheduePanel(stage, employee);


    // Top Panel
    TopPanel topPanel = new TopPanel(stage);
    root.getChildren().add(topPanel.getPane());

    // Sliding Panel
    SlidingPanel slidingPanel = new SlidingPanel();
    root.getChildren().add(slidingPanel.getPane());

    // Side Panel
    SidePanel sidePanel = new SidePanel(stage);
    root.getChildren().add(sidePanel.getPane());

    sidePanel.getMenuButton().setOnAction(event -> slidingPanel.movePane());

    sidePanel.getHomeButton().setOnAction(event -> {
      root.getChildren().remove(0);
      root.getChildren().add(0, startPanel.getPane());
    });

    sidePanel.getSettingsButton().setOnAction(event-> {
      root.getChildren().remove(0);
      SettingsPanel settingsPanel = new SettingsPanel(stage);
      root.getChildren().add(0, settingsPanel.getPane());
    });

    slidingPanel.getProblemButton().setOnAction(event -> {
      root.getChildren().remove(0);
      ReportProblemPanel problemPanel = new ReportProblemPanel(stage);
      root.getChildren().add(0, problemPanel.getPane());
      slidingPanel.movePane();
    });

    slidingPanel.getTimeTableButton().setOnAction(event -> {
      root.getChildren().remove(0);
      // dailyTimeTable = new DailyTimeTablePanel(stage, "10-12-2024");
      // root.getChildren().add(0, dailyTimeTablePanel.getPane());
      root.getChildren().add(0, dailyTimeTable.getPane());
      slidingPanel.movePane();
    });

    slidingPanel.getCatalogueButton().setOnAction(event -> {
      root.getChildren().remove(0);
      CataloguePanel cataloguePanelPanel = new CataloguePanel(stage, null);
      root.getChildren().add(0, cataloguePanelPanel.getPane());
      slidingPanel.movePane();
    });

    slidingPanel.getAssignmentsButton().setOnAction(event -> {
      root.getChildren().remove(0);
      // AssignmentsPanel assignmentsPanel = new AssignmentsPanel(stage);
      root.getChildren().add(0, assignmentsPanel.getPane());
      slidingPanel.movePane();
    });

    assignmentsPanel.getNewOrderButton().setOnAction(event -> {
      root.getChildren().remove(0);
      NewOrderPanel newOrderPanel = new NewOrderPanel(stage);
      root.getChildren().add(0, newOrderPanel.getPane());
    });

    assignmentsPanel.getWarehouseButton().setOnAction(event -> {
      root.getChildren().remove(0);
      WareHousePanel warehousePanel = new WareHousePanel(stage);
      root.getChildren().add(0, warehousePanel.getPane());
    });

    assignmentsPanel.getAddItemButton().setOnAction(event -> {
      root.getChildren().remove(0);
      AddToWareHousePanel addToWareHousePanel = new AddToWareHousePanel(stage);
      root.getChildren().add(0, addToWareHousePanel.getPane());
    });

    assignmentsPanel.getManageButton().setOnAction(event -> {
      root.getChildren().remove(0);
      ManagerAdministrationPanel managerAdministrationPanel = new ManagerAdministrationPanel(stage);
      root.getChildren().add(0, managerAdministrationPanel.getPane());
    });

    assignmentsPanel.getCheckStateButton().setOnAction(event -> {
      root.getChildren().remove(0);
      // ManagerAssignTasksPanel managerAssignTasksPanel = new ManagerAssignTasksPanel(stage);
      // root.getChildren().add(0, managerAssignTasksPanel.getPane());
      OrderStatusPanel orderStatusPanel = new OrderStatusPanel(stage);
      root.getChildren().add(0, orderStatusPanel.getPane());
    });

    dailyTimeTable.getChangeToMonthlyButton().setOnAction(event -> {
      root.getChildren().remove(0);
      // MonthlyScheduePanel monthlySchedue2 = new MonthlyScheduePanel(stage, "stycz");
      root.getChildren().add(0, monthlySchedue.getPane());
    });

    monthlySchedue.getChangeToDailyButton().setOnAction(event -> {
      root.getChildren().remove(0);
      // DailyTimeTablePanel dailyTimeTable2 = new DailyTimeTablePanel(stage, "10-12-2024");
      root.getChildren().add(0, dailyTimeTable.getPane());
    });

    topPanel.getSearchBar().setOnAction(event -> {
      root.getChildren().remove(0);
      String query = topPanel.getSearchBar().getText();
      CataloguePanel cataloguePanel = new CataloguePanel(stage, query);
      topPanel.getSearchBar().clear();
      root.getChildren().add(0, cataloguePanel.getPane());
    });

    Scene scene = new Scene(root, 800, 600);
    scene.getStylesheets().addAll(getClass().getResource("/stylesheets/MainStyle.css").toExternalForm(),
    getClass().getResource("/stylesheets/MainWindowStyle.css").toExternalForm());
    stage.setScene(scene);
    stage.setMinHeight(270);
    stage.setMinWidth(650);
    stage.show();
  }

}
