package shopapp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
@Entity @Table(name = "warehouses")
public class Warehouse {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private Integer id;

  @Column(name = "name", nullable = false)
  private String name;

  @ManyToOne
  @JoinColumn(name = "warehouse_item_id", nullable = false)
  private WarehouseItem warehouseItem;

  @ManyToOne
  @JoinColumn(name = "address_id", nullable = false)
  private Address address;
}
