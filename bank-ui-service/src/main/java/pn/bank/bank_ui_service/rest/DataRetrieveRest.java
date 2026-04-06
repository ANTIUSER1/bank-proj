package pn.bank.bank_ui_service.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pn.bank.bank_ui_service.controller.dto.AccountData;
import pn.bank.bank_ui_service.controller.dto.ClientData;
import pn.bank.bank_ui_service.services.FullDataConverterService;

import java.io.IOException;
import java.util.List;
import java.util.Set;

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
        return dataConverterService.addAccountData(client);

    }


    @GetMapping("/a-list/{login}")
    public List<AccountData> getAccountsOfClientDataByLogin(@PathVariable("login") String login) throws IOException, InterruptedException {
        return dataConverterService.getAccountsOfClientDataByLogin(login);

    }


}
