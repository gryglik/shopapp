package shopapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "clients")
@Data @AllArgsConstructor @NoArgsConstructor
public class Client {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "client_id")
  private Integer id;

  @Column(name = "first_name", nullable = false)
  private String FirstName;

  @Column(name = "last_name", nullable = false)
  private String LastName;

  @Column(name = "email", nullable = false)
  private String email;

  @Column(name = "phone_number", nullable = false)
  private String phoneNumber;
}
