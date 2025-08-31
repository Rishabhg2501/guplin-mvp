package com.guplin.model;
import jakarta.persistence.*; import java.math.BigDecimal; import java.time.Instant;
@Entity @Table(name="orders")
public class Order {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  private Long userId; private BigDecimal total; private String status; private Instant createdAt = Instant.now(); private String paymentMode; private String deliveryAddress; private Long slotId;
  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public Long getUserId(){return userId;} public void setUserId(Long userId){this.userId=userId;}
  public BigDecimal getTotal(){return total;} public void setTotal(BigDecimal total){this.total=total;}
  public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
  public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant createdAt){this.createdAt=createdAt;}
  public String getPaymentMode(){return paymentMode;} public void setPaymentMode(String paymentMode){this.paymentMode=paymentMode;}
  public String getDeliveryAddress(){return deliveryAddress;} public void setDeliveryAddress(String deliveryAddress){this.deliveryAddress=deliveryAddress;}
  public Long getSlotId(){return slotId;} public void setSlotId(Long slotId){this.slotId=slotId;}
}
