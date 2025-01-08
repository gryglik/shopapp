package shopapp.model;

import java.math.BigInteger;

import jakarta.persistence.*;
import lombok.*;

@Data @AllArgsConstructor @NoArgsConstructor
@Entity (name = "employee_credentials")
public class EmployeeCredentials {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "employee_credentials_id")
  private BigInteger id;

  @Column(name = "username", nullable = false, unique = true)
  private String username;

  @Column(name = "password", nullable = false)
  private String password;

  @JoinColumn(name = "employee_id")
  @OneToOne
  private Employee employee;
}
