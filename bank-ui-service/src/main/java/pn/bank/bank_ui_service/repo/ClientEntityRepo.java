package pn.bank.bank_ui_service.repo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import pn.bank.bank_account_entity.data.ClientEntityImpl;
import pn.bank.bank_ui_service.data.RequestVarContainer;
import pn.bank.bank_ui_service.services.LoginService;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Component
public class ClientEntityRepo extends RequestVarContainer {


    Logger log = LoggerFactory.getLogger(LoginService.class);

    public ClientEntityImpl findByLogin(String login) {

        System.out.println("TRY LOGIN AS "+login);
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(clientURL + "/client/" + login))
                    .GET()
                    .build();
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("\n---        CLIENT:::::\n " + response.body());

            ClientEntityImpl res = objectMapper.readValue(response.body(), ClientEntityImpl.class);
            return res;
        } catch (IOException | InterruptedException e) {
            log.error("No client with login {} or connection error ", login);
            return null;
        }

    }


}
