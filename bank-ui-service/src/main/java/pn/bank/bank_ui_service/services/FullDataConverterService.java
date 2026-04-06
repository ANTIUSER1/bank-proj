package pn.bank.bank_ui_service.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import pn.bank.bank_ui_service.controller.dto.AccountData;
import pn.bank.bank_ui_service.controller.dto.AccountInfoDTO;
import pn.bank.bank_ui_service.controller.dto.ClientData;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

@Service
public class FullDataConverterService {

    @Value("${client.url}")
    private String clientURL;

    @Value("${account.url}")
    private String accountURL;


    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private HttpClient httpClient;

    public Set<ClientData> getClientData() throws IOException, InterruptedException {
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
        return new TreeSet<>(cd);
    }

    public Set<AccountInfoDTO> accInfoData( Set<ClientData>  cdl){
        Set<ClientData> cdls=new TreeSet<>(cdl);
        List<AccountInfoDTO> result=new ArrayList<>();
       for(ClientData cd:cdls){
           for(AccountData ad: cd.getAccountDataList()){
           AccountInfoDTO aid=       new AccountInfoDTO(
                           cd.getLogin(),
                           cd.getLogin(),ad.getMoney(), ad.getId());
           result.add(aid);
       }}
        return new TreeSet<>(result);
    }
    public ClientData getClientDataByLogin( String login) throws IOException, InterruptedException {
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
        return res.get(0);

    }

    public List<AccountData> getAccountsOfClientDataByLogin(  String login) throws IOException, InterruptedException {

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

    public ClientData addAccountData(ClientData client) throws IOException, InterruptedException {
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
}
