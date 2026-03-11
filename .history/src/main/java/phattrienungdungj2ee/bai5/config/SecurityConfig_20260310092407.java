package phattrienungdungj2ee.bai5.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(authorize -> authorize
                // Quyền xem danh sách: Dành cho USER và ADMIN
                .requestMatchers("/products").hasAnyRole("USER", "ADMIN")
                // Quyền Thêm/Sửa/Xóa (bất kỳ link nào sau /products/): Chỉ dành cho ADMIN
                .requestMatchers("/products/**").hasRole("ADMIN")
                // Các request khác bắt buộc phải đăng nhập
                .anyRequest().authenticated())
                .formLogin(withDefaults()) // Sử dụng form login mặc định của Spring
                .logout(withDefaults());

        return http.build();
    }
}
