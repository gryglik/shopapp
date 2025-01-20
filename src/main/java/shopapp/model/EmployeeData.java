package shopapp.model;

import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
@Entity
@Table(name = "employee_data")
public class EmployeeData {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "employee_data_id")
  private Integer id;

  @OneToOne
  @JoinColumn(name = "employee_id", nullable = false)
  private Employee employee;

  @OneToOne
  @JoinColumn(name = "address", nullable = false)
  private Address address;

  @Column(name = "salary", nullable = false)
  private Integer salary;

}
