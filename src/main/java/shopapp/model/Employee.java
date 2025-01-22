package shopapp.model;

import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
@Entity
@Table(name = "employees")
public class Employee {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "employee_id")
  private Integer id;

  @Column(name = "first_name", nullable = false)
  private String firstName;

  @Column(name = "last_name", nullable = false)
  private String lastName;

  @Column(name = "email", nullable = false)
  private String email;

  @Column(name = "phone_number", nullable = false)
  private String phoneNumber;

  @Column(name = "salary", nullable = false)
  private Integer salary;

  @ManyToOne
  @JoinColumn(name = "address_id", nullable = false)
  private Address address;

  @JoinColumn(name = "position_id")
  @ManyToOne
  private Position position;

  @Override
  public String toString() {
    return firstName + " " + lastName;
  }
}
