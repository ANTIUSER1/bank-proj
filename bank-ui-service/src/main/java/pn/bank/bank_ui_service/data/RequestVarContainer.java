package pn.bank.bank_ui_service.data;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.http.HttpClient;

@Component
public class RequestVarContainer {

    @Value("${client.url}")
    protected String clientURL;

    @Value("${account.url}")
    protected String accountURL;


    @Autowired
    protected ObjectMapper objectMapper;

    @Autowired
    protected HttpClient httpClient;

}
