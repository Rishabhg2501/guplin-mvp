package com.guplin.web;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.guplin.model.Product;
import com.guplin.repo.ProductRepository;
@RestController @RequestMapping("/api/public/products") @CrossOrigin(origins="*")
public class ProductController {
  private final ProductRepository repo;
  public ProductController(ProductRepository repo){this.repo=repo;}
  @GetMapping public List<Product> all(){ return repo.findAll(); }
  @GetMapping("/{id}") public ResponseEntity<Product> one(@PathVariable Long id){ return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
}
