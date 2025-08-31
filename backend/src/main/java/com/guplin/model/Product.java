package com.guplin.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
public class Product {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  private String name; private String description; private BigDecimal price; private String imageUrl; private String category; private boolean inStock = true;
  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public String getName(){return name;} public void setName(String name){this.name=name;}
  public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
  public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal price){this.price=price;}
  public String getImageUrl(){return imageUrl;} public void setImageUrl(String imageUrl){this.imageUrl=imageUrl;}
  public String getCategory(){return category;} public void setCategory(String category){this.category=category;}
  public boolean isInStock(){return inStock;} public void setInStock(boolean inStock){this.inStock=inStock;}
}
