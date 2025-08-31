package com.guplin.web;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.time.LocalDateTime;
import com.guplin.model.DeliverySlot;
import com.guplin.repo.DeliverySlotRepository;
@RestController @RequestMapping("/api/public/delivery") @CrossOrigin(origins="*")
public class DeliverySlotController {
  private final DeliverySlotRepository repo; public DeliverySlotController(DeliverySlotRepository repo){this.repo=repo;}
  @GetMapping("/slots") public List<DeliverySlot> available(@RequestParam String pincode){ return repo.findByPincodeAndStartAtAfterOrderByStartAt(pincode, LocalDateTime.now());}
  @PostMapping("/slots") public ResponseEntity<DeliverySlot> create(@RequestBody DeliverySlot slot){ return ResponseEntity.ok(repo.save(slot)); }
}
