package com.guplin.web;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Value;
import com.razorpay.RazorpayClient;
import org.json.JSONObject;
import com.razorpay.Order;
import java.util.Map;
import java.util.HashMap;
@RestController @RequestMapping("/api/public/payment") @CrossOrigin(origins="*")
public class PaymentController {
  @Value("${razorpay.key_id:rzp_test_KEY}") private String keyId;
  @Value("${razorpay.secret:rzp_test_SECRET}") private String secret;
  @PostMapping("/create-order") public ResponseEntity<?> createOrder(@RequestBody Map<String,Object> payload){
    try{ int amountPaise = payload.containsKey("amountPaise")? Integer.parseInt(payload.get("amountPaise").toString()): (int)(Double.parseDouble(payload.get("amount").toString())*100);
      RazorpayClient client = new RazorpayClient(keyId, secret);
      JSONObject options = new JSONObject(); options.put("amount", amountPaise); options.put("currency","INR"); options.put("receipt","txn_"+System.currentTimeMillis());
      Order order = client.Orders.create(options);
      Map<String,Object> res = new HashMap<>(); res.put("orderId", order.get("id")); res.put("amount", order.get("amount")); res.put("currency", order.get("currency")); res.put("key", keyId); return ResponseEntity.ok(res);
    }catch(Exception e){ e.printStackTrace(); return ResponseEntity.status(500).body(Map.of("error", e.getMessage())); }
  }
  @PostMapping("/verify") public ResponseEntity<?> verify(@RequestBody Map<String,String> p){ return ResponseEntity.ok(Map.of("status","ok")); }
}
