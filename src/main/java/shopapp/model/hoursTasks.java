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

  @Column(name = "hour12", nullable = true)
  private String hour12;

  @Column(name = "hour13", nullable = true)
  private String hour13;

  @Column(name = "hour14", nullable = true)
  private String hour14;

  @Column(name = "hour15", nullable = true)
  private String hour15;

  @Column(name = "hour16", nullable = true)
  private String hour16;

  @Column(name = "hour17", nullable = true)
  private String hour17;

  @Column(name = "hour18", nullable = true)
  private String hour18;

  @Column(name = "hour19", nullable = true)
  private String hour19;

  @Column(name = "hour20", nullable = true)
  private String hour20;

  @Column(name = "hour21", nullable = true)
  private String hour21;

  @Column(name = "hour22", nullable = true)
  private String hour22;

}



