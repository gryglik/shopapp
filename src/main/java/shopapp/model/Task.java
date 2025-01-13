package shopapp.model;

import jakarta.persistence.*;
import lombok.*;


@Data @AllArgsConstructor @NoArgsConstructor
@Entity
@Table(name = "tasks")
public class Task{

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private int id;

  @Column(name = "name", nullable = false)
  private String name;

  @Override
  public String toString() {
    return name;
  }
}
