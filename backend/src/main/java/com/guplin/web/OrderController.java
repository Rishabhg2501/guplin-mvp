package com.guplin.web;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.math.BigDecimal;
import java.util.List;
import com.guplin.model.Order;
import com.guplin.repo.OrderRepository;
import com.guplin.repo.DeliverySlotRepository;
import com.guplin.model.DeliverySlot;
import org.springframework.transaction.annotation.Transactional;
@RestController @RequestMapping("/api/public/orders") @CrossOrigin(origins="*")
public class OrderController {
  private final OrderRepository orders; private final DeliverySlotRepository slotRepo;
  public OrderController(OrderRepository orders, DeliverySlotRepository slotRepo){this.orders=orders;this.slotRepo=slotRepo;}
  public record PlaceOrderRequest(Long userId, BigDecimal total, String paymentMode, String deliveryAddress, Long slotId){}
  @PostMapping @Transactional public ResponseEntity<?> place(@RequestBody PlaceOrderRequest req){
    if(req.slotId()!=null){ DeliverySlot slot = slotRepo.findById(req.slotId()).orElse(null); if(slot==null) return ResponseEntity.badRequest().body("Slot not found"); if(slot.getBooked()>=slot.getCapacity()) return ResponseEntity.status(400).body("Slot is full"); slot.setBooked(slot.getBooked()+1); slotRepo.save(slot); }
    Order o = new Order(); o.setUserId(req.userId()); o.setTotal(req.total()); o.setPaymentMode(req.paymentMode()); o.setDeliveryAddress(req.deliveryAddress()); o.setSlotId(req.slotId()); o.setStatus("PLACED"); return ResponseEntity.ok(orders.save(o));
  }
  @GetMapping("/user/{userId}") public List<Order> userOrders(@PathVariable Long userId){ return orders.findByUserId(userId); }
}
