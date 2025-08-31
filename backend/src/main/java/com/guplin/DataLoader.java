package com.guplin;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.guplin.repo.ProductRepository;
import com.guplin.model.Product;
import java.math.BigDecimal;
@Configuration public class DataLoader {
  @Bean CommandLineRunner init(ProductRepository prodRepo){
    return args -> {
      if(prodRepo.count()==0){
        Product p1 = new Product(); p1.setName("Fresh Bananas 1kg"); p1.setDescription("Ripe and sweet Cavendish bananas"); p1.setPrice(new BigDecimal("59")); p1.setImageUrl("https://picsum.photos/seed/banana/400/300"); p1.setCategory("Fruits"); prodRepo.save(p1);
        Product p2 = new Product(); p2.setName("Aashirvaad Atta 5kg"); p2.setDescription("Whole wheat flour"); p2.setPrice(new BigDecimal("255")); p2.setImageUrl("https://picsum.photos/seed/atta/400/300"); p2.setCategory("Staples"); prodRepo.save(p2);
      }
    };
  }
}
