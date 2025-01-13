package shopapp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "positions")
public class Position {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "position_id")
  private Integer id;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "min_salary", nullable = false)
  private Integer minSalary;

  @Column(name = "max_salary", nullable = false)
  private Integer maxSalary;
}
