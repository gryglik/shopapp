package shopapp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
@Entity
@Table(name = "employees")
public class AssignedTask {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "assigned_task_id")
  private Integer id;

  @Column(name = "task_name", nullable = false)
  private String taskName;

  @Column(name = "date_start", nullable = false)
  private String dateStart;

  @Column(name = "hours", nullable = false)
  private Integer hours;

}
