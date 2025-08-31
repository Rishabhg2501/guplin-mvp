package com.guplin; import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;
import com.guplin.repo.UserRepository; import com.guplin.model.User; import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
@Configuration public class AdminDataLoader {
  @Bean CommandLineRunner initAdmin(UserRepository users){ return args -> { if(users.findByEmail("admin@guplin.com").isEmpty()){ User u = new User(); u.setEmail("admin@guplin.com"); u.setName("Guplin Admin"); u.setRole("ADMIN"); u.setPassword(new BCryptPasswordEncoder().encode("admin123")); users.save(u); System.out.println("Seeded admin@guplin.com / admin123"); } }; }
}
