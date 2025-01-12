package shopapp.model;

import jakarta.persistence.*;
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

  @Column(name = "task_name", nullable = false)
  private String taskName;

  @Column(name = "date_start", nullable = false)
  private String dateStart;

  @Column(name = "hours", nullable = false)
  private Integer hours;


}
