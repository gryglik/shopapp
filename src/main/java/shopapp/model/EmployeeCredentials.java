package shopapp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "employee_credentials")
public class EmployeeCredentials {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "employee_credentials_id")
  private Integer id;

  @Column(name = "username", nullable = false, unique = true)
  private String username;

  @Column(name = "password", nullable = false)
  private String password;

  @JoinColumn(name = "employee_id")
  @OneToOne
  private Employee employee;
}
