package com.guplin.model;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity public class DeliverySlot {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  private String pincode; private LocalDateTime startAt; private LocalDateTime endAt; private int capacity; private int booked;
  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public String getPincode(){return pincode;} public void setPincode(String pincode){this.pincode=pincode;}
  public LocalDateTime getStartAt(){return startAt;} public void setStartAt(LocalDateTime startAt){this.startAt=startAt;}
  public LocalDateTime getEndAt(){return endAt;} public void setEndAt(LocalDateTime endAt){this.endAt=endAt;}
  public int getCapacity(){return capacity;} public void setCapacity(int capacity){this.capacity=capacity;}
  public int getBooked(){return booked;} public void setBooked(int booked){this.booked=booked;}
}
