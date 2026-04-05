package pn.bank.bank_ui_service.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JsonReaderConfig {

    @Bean
    ObjectMapper objectMapper() {
        return new ObjectMapper();
    }
}
