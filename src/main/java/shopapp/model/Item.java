package shopapp.model;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
@Entity
@Table(name = "items")
public class Item {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private Integer id;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "price", nullable = false)
  private Float price;

  @Column(name = "colour")
  private String colour;

  @Column(name = "length", nullable = false)
  private Integer length;

  @Column(name = "width", nullable = false)
  private Integer width;

  @Column(name = "height", nullable = false)
  private Integer height;

  @Column(name = "image", nullable = true, length = 102400)
  private byte[] image;

  // TODO: Implement test for this method
  public void setImageFromPath(String imagePath) throws IOException {
    Path path = Path.of(imagePath);
    this.image = Files.readAllBytes(path);
  }
}