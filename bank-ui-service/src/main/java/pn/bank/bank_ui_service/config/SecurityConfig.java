package pn.bank.bank_ui_service.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity security) throws Exception {
        return security
//                .authorizeHttpRequests(auth -> auth.requestMatchers(HttpMethod.POST, "/**")
//                        .authenticated())
//                .csrf(c->c.disable())
//                .authorizeHttpRequests(auth -> auth.requestMatchers(HttpMethod.PUT, "/**")
//                        .authenticated())
//               //
                .authorizeHttpRequests(
                        c -> c
                                .anyRequest()
                                .authenticated())
                .csrf(c->c.disable())
                .formLogin(Customizer.withDefaults())


                .build();

    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }


}
