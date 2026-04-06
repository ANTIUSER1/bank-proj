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
import pn.bank.bank_ui_service.services.FullDataConverterService;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/td")
public class DataRetrieveRest {


    @Autowired
    private FullDataConverterService dataConverterService;

    @GetMapping("/c")
    public Set<ClientData> getClientData() throws IOException, InterruptedException {
        return dataConverterService.getClientData();
    }

    @GetMapping("/c/{login}")
    public ClientData getClientDataByLogin(@PathVariable("login") String login) throws IOException, InterruptedException {
        ClientData client = dataConverterService.getClientDataByLogin(login);
        return  dataConverterService.addAccountData(client);

    }


    @GetMapping("/a-list/{login}")
    public List<AccountData> getAccountsOfClientDataByLogin(@PathVariable("login") String login) throws IOException, InterruptedException {
        return  dataConverterService.getAccountsOfClientDataByLogin(login);

    }


}
