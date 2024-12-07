package shopapp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
@Entity
@Table(name = "item")
public class Item {

  @Id @GeneratedValue(strategy = GenerationType.AUTO)
  @Column(name = "id")
  private int id;

  @Column(name = "name", nullable = false, unique = true)
  private String name;

  @Column(name = "type", nullable = false)
  private String type;

  @Column(name = "price", nullable = false)
  private float price;

  @Column(name = "colour")
  private String colour;

  @Column(name = "length", nullable = false)
  private float length;

  @Column(name = "width", nullable = false)
  private float width;

  @Column(name = "height", nullable = false)
  private float height;
}