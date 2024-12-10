package shopapp.model;
import java.util.ArrayList;
import java.util.Collections;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// @Data @AllArgsConstructor @NoArgsConstructor
// @Entity
// @Table(name = "dailyWorkSchedue")
// public class DailyWorkSchedue{

//   @Id @GeneratedValue(strategy = GenerationType.AUTO)
//   @Column(name = "id")
//   private int id;

//   @Column(name = "date", nullable = false)
//   private String date;

//   private ArrayList<String> hoursTasks = new ArrayList<>(Collections.nCopies(24, ""));

@Data @AllArgsConstructor @NoArgsConstructor
@Entity
@Table(name = "hoursTasks")
public class hoursTasks{

  @Id @GeneratedValue(strategy = GenerationType.AUTO)
  @Column(name = "id")
  private int id;

  @Column(name = "date", nullable = false)
  private String date;

  @Column(name = "hour6", nullable = true)
  private String hour6;

  @Column(name = "hour7", nullable = true)
  private String hour7;

  @Column(name = "hour8", nullable = true)
  private String hour8;

  @Column(name = "hour9", nullable = true)
  private String hour9;

  @Column(name = "hour10", nullable = true)
  private String hour10;

  @Column(name = "hour11", nullable = true)
  private String hour11;
}



