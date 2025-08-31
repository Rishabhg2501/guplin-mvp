package com.guplin.web;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.guplin.repo.UserRepository;
import com.guplin.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
@RestController @RequestMapping("/api/public/auth") @CrossOrigin(origins="*")
public class AuthController {
  private final UserRepository users; private final PasswordEncoder encoder;
  public record AuthRequest(String email, String password, String name){}
  public AuthController(UserRepository users, PasswordEncoder encoder){this.users=users;this.encoder=encoder;}
  @PostMapping("/signup") public ResponseEntity<?> signup(@RequestBody AuthRequest req){
    if(users.findByEmail(req.email()).isPresent()) return ResponseEntity.badRequest().body("Email exists");
    User u = new User(); u.setEmail(req.email()); u.setPassword(encoder.encode(req.password())); u.setName(req.name()); users.save(u);
    return ResponseEntity.ok(Map.of("msg","signup ok"));
  }
}
