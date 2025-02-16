package shopapp.model;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data @AllArgsConstructor @NoArgsConstructor
@Entity
@Table(name = "orders")
public class Order {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "order_id")
  private Integer id;

  public enum OrderStatus {
    NEW, PROCESSING, COMPLETED, CANCELLED
  }

  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false)
  @ColumnDefault("'NEW'")
  private OrderStatus status;

  @Column(name = "order_date", nullable = false)
  private LocalDate date;

  @ManyToOne
  @JoinColumn(name = "employee_id", nullable = false)
  private Employee employee;

  @OneToOne
  @JoinColumn(name = "delivery_id", nullable = true)
  private Delivery delivery;

  @ManyToOne
  @JoinColumn(name = "client_id", nullable = true)
  private Client client;

  @PrePersist
  protected void onCreate() {
    if (status == null) {
      status = OrderStatus.NEW;
    }
  }
}
