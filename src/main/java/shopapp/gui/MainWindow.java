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
import shopapp.gui.panes.MonthlySchedulePanel;
import shopapp.gui.panes.NewOrderPanel;
import shopapp.gui.panes.OrderStatusPanel;
import shopapp.gui.panes.ReportProblemPanel;
import shopapp.gui.panes.SettingsPanel;
import shopapp.gui.panes.SidePanel;
import shopapp.gui.panes.SlidingPanel;
import shopapp.gui.panes.TopPanel;
import shopapp.gui.panes.WareHousePanel;
import shopapp.model.Employee;

public class MainWindow {
  @Getter
  static Employee employee;
  private AnchorPane root;
  private Stage stage;

  public void start(Employee user) {
    employee = user;
    stage = new Stage();
    // TODO: move concatenation to a separate method of Employee class
    stage.setTitle("shopapp - [" + employee.getFirstName() + " " + employee.getLastName() + "]");
    root = new AnchorPane();
    initializeUI();

    Scene scene = new Scene(root, 800, 600);
    scene.getStylesheets().addAll(
        getClass().getResource("/stylesheets/MainStyle.css").toExternalForm(),
        getClass().getResource("/stylesheets/MainWindowStyle.css").toExternalForm(),
        getClass().getResource("/stylesheets/UniqueLayoutStyle.css").toExternalForm()
    );

    stage.setScene(scene);
    stage.setMinHeight(270);
    stage.setMinWidth(650);
    stage.show();
  }

  private void initializeUI() {
    // Static Panels
    TopPanel topPanel = new TopPanel(stage);
    SlidingPanel slidingPanel = new SlidingPanel();
    SidePanel sidePanel = new SidePanel(stage);

    root.getChildren().addAll(topPanel.getPane(), slidingPanel.getPane(), sidePanel.getPane());

    // Dynamic Panels
    AssignmentsPanel assignmentsPanel = new AssignmentsPanel(stage, employee);
    DailyTimeTablePanel dailyTimeTable = new DailyTimeTablePanel(stage, employee);
    MonthlySchedulePanel monthlySchedule = new MonthlySchedulePanel(stage, employee);
    root.getChildren().add(0, assignmentsPanel.getPane());

    setupSidePanelActions(sidePanel, slidingPanel, assignmentsPanel);
    setupSlidingPanelActions(slidingPanel, dailyTimeTable);
    setupAssignmentsPanelActions(assignmentsPanel);
    setupTopPanelActions(topPanel, dailyTimeTable, monthlySchedule);
  }

  private void setupSidePanelActions(SidePanel sidePanel, SlidingPanel slidingPanel, AssignmentsPanel assignmentsPanel) {
    sidePanel.getMenuButton().setOnAction(event -> {slidingPanel.movePane();});

    sidePanel.getHomeButton().setOnAction(event -> {
      switchPanel(assignmentsPanel.getPane());
      if(slidingPanel.isSlidingPanelOpened()){
        slidingPanel.movePane();
        slidingPanel.setSlidingPanelOpened(false);
      }
    });
    sidePanel.getSettingsButton().setOnAction(event -> {
      SettingsPanel settingsPanel = new SettingsPanel(stage);
      switchPanel(settingsPanel.getPane());
      if(slidingPanel.isSlidingPanelOpened()){
        slidingPanel.movePane();
        slidingPanel.setSlidingPanelOpened(false);
      }
    });
  }

  private void setupSlidingPanelActions(SlidingPanel slidingPanel, DailyTimeTablePanel dailyTimeTable) {
    slidingPanel.getProblemButton().setOnAction(event -> {
      ReportProblemPanel problemPanel = new ReportProblemPanel(stage);
      switchPanel(problemPanel.getPane());
      slidingPanel.movePane();
    });

    slidingPanel.getTimeTableButton().setOnAction(event -> {
      // dailyTimeTable = new DailyTimeTablePanel(stage, employee);
      dailyTimeTable.refresh();
      switchPanel(dailyTimeTable.getPane());
      slidingPanel.movePane();
    });

    slidingPanel.getCatalogueButton().setOnAction(event -> {
      CataloguePanel cataloguePanel = new CataloguePanel(stage, null);
      switchPanel(cataloguePanel.getPane());
      slidingPanel.movePane();
    });
  }

  private void setupAssignmentsPanelActions(AssignmentsPanel assignmentsPanel) {
    assignmentsPanel.getNewOrderButton().setOnAction(event -> {
      NewOrderPanel newOrderPanel = new NewOrderPanel(stage);
      switchPanel(newOrderPanel.getPane());
    });

    assignmentsPanel.getWarehouseButton().setOnAction(event -> {
      WareHousePanel warehousePanel = new WareHousePanel(stage);
      switchPanel(warehousePanel.getPane());
    });

    assignmentsPanel.getAddItemButton().setOnAction(event -> {
      AddToWareHousePanel addToWareHousePanel = new AddToWareHousePanel(stage);
      switchPanel(addToWareHousePanel.getPane());
    });

    assignmentsPanel.getManageButton().setOnAction(event -> {
      ManagerAdministrationPanel managerAdministrationPanel = new ManagerAdministrationPanel(stage);
      switchPanel(managerAdministrationPanel.getPane());
    });

    assignmentsPanel.getCheckStateButton().setOnAction(event -> {
      OrderStatusPanel orderStatusPanel = new OrderStatusPanel(stage);
      switchPanel(orderStatusPanel.getPane());
    });

    assignmentsPanel.getAddTaskButton().setOnAction(event -> {
      ManagerAssignTasksPanel managerAssignTasksPanel = new ManagerAssignTasksPanel(stage);
      switchPanel(managerAssignTasksPanel.getPane());
    });
  }

  private void setupTopPanelActions(TopPanel topPanel, DailyTimeTablePanel dailyTimeTable, MonthlySchedulePanel monthlySchedule) {
    dailyTimeTable.getChangeToMonthlyButton().setOnAction(event -> {
      monthlySchedule.refresh();
      switchPanel(monthlySchedule.getPane());
    });

    monthlySchedule.getChangeToDailyButton().setOnAction(event -> {
      dailyTimeTable.refresh();
      switchPanel(dailyTimeTable.getPane());
    });

    topPanel.getSearchBar().setOnAction(event -> {
      String query = topPanel.getSearchBar().getText();
      CataloguePanel cataloguePanel = new CataloguePanel(stage, query);
      switchPanel(cataloguePanel.getPane());
    });
  }

  private void switchPanel(AnchorPane newPanel) {
    root.getChildren().remove(0);
    root.getChildren().add(0, newPanel);
  }
}
