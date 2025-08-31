package com.guplin.security;
import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import com.guplin.repo.UserRepository;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import com.guplin.model.User;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import java.util.List;
@Configuration @EnableMethodSecurity public class SecurityConfig {
  private final UserRepository userRepository;
  public SecurityConfig(UserRepository userRepository){ this.userRepository = userRepository;}
  @Bean public UserDetailsService userDetailsService(){ return username -> { User u = userRepository.findByEmail(username).orElseThrow(() -> new UsernameNotFoundException("User not found")); List<SimpleGrantedAuthority> auth = List.of(new SimpleGrantedAuthority("ROLE_"+(u.getRole()==null?"USER":u.getRole()))); return org.springframework.security.core.userdetails.User.withUsername(u.getEmail()).password(u.getPassword()).authorities(auth).build(); }; }
  @Bean public PasswordEncoder passwordEncoder(){ return new BCryptPasswordEncoder(); }
  @Bean public SecurityFilterChain filterChain(HttpSecurity http) throws Exception { http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(reg -> reg.requestMatchers("/api/admin/**").hasRole("ADMIN").requestMatchers("/h2-console/**").permitAll().requestMatchers("/api/public/**","/api/public/**","/api/payments/**").permitAll().anyRequest().permitAll()).headers(h -> h.frameOptions(f -> f.disable())).httpBasic(); return http.build(); }
}
