package pn.bank.bank_ui_service.rest;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pn.bank.bank_ui_service.controller.dto.AccountData;
import pn.bank.bank_ui_service.controller.dto.ClientData;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/td")
public class DataRetrieveRest {

    @Value("${client.url}")
    private String clientURL;

    @Value("${account.url}")
    private String accountURL;

    @Autowired
    private ObjectMapper objectMapper;


    private HttpClient httpClient;


    @PostConstruct
    public void init() {
        httpClient = HttpClient.newHttpClient();
    }


    @GetMapping("/c")
    public List<ClientData> getClientData() throws IOException, InterruptedException {
        String client = " DATA from :  " + clientURL;
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(clientURL))
                .GET()
                .build();
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        List<ClientData> cd = objectMapper.readValue(response.body(),
                new TypeReference<List<ClientData>>() {
                });
        for (ClientData c : cd) {
            c = addAccountData(c);
        }
        return cd;
    }

    @GetMapping("/c/{login}")
    public ClientData getClientDataByLogin(@PathVariable("login") String login) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(clientURL))
                .GET()
                .build();
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        List<ClientData> cd = objectMapper.readValue(response.body(),
                new TypeReference<List<ClientData>>() {
                });
        System.out.println(cd);

        List<ClientData> res = cd.stream()
                .filter(c -> c.getLogin().equals(login)).collect(Collectors.toList());
        if (res.isEmpty() || res.size() != 1) {
            return null;
        }
        ClientData client = res.get(0);
        return addAccountData(client);

    }

    private ClientData addAccountData(ClientData client) throws IOException, InterruptedException {
        long cid = client.getId();
        System.out.println("       ---------CID " + cid);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(accountURL + "/client/" + client.getId()))
                .GET()
                .build();
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        List<AccountData> accountDataList =
                objectMapper.readValue(response.body(),
                        new TypeReference<List<AccountData>>() {
                        });
        client.setAccountDataList(accountDataList);
        return client;
    }


    @GetMapping("/a-list/{login}")
    public List<AccountData> getAccountsOfClientDataByLogin(@PathVariable("login") String login) throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(clientURL))
                .GET()
                .build();
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        List<ClientData> cd = objectMapper.readValue(response.body(),
                new TypeReference<List<ClientData>>() {
                });
        List<ClientData> res = cd.stream()
                .filter(c -> c.getLogin().equals(login)).collect(Collectors.toList());
        if (res.isEmpty() || res.size() != 1) {
            return null;
        }
        long cid = res.get(0).getId();
        System.out.println("       ---------CID " + cid);
        request = HttpRequest.newBuilder()
                .uri(URI.create(accountURL + "/client/" + cid))
                .GET()
                .build();
        response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        List<AccountData> result = objectMapper.readValue(response.body(),
                new TypeReference<List<AccountData>>() {
                });
        System.out.println("---     ---------RESPONCE: " + response.body());
        System.out.println("---     ---------RESULT: " + result);

        return result;
    }


}
