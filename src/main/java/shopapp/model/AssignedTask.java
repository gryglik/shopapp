package shopapp.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
@Entity
@Table(name = "assigned_tasks")
public class AssignedTask {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "assigned_task_id")
  private Integer id;

  @ManyToOne
  @JoinColumn(name = "employee_id", nullable = false)
  private Employee employee;

  @ManyToOne
  @JoinColumn(name = "task_id", nullable = false)
  private Task task;

  @Column(name = "date_start", nullable = false)
  private LocalDate dateStart;

  @Column(name = "start_hour", nullable = false)
  private Integer startHour;

  @Column(name = "hours", nullable = false)
  private Integer hours;
}