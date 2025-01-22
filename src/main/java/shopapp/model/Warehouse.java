package shopapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
@Entity @Table(name = "warehouses")
public class Warehouse {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "warehouse_id")
  private Integer id;

  @Column(name = "name", nullable = false)
  private String name;

  public enum WarehouseType {
    INSTORE, OUTSIDE
  }

  @Column(name = "type", nullable = false)
  private WarehouseType type;

  @ManyToOne
  @JoinColumn(name = "address_id", nullable = false)
  private Address address;
}
