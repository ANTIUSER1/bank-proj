package pn.bank.bank_client_services.rest;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pn.bank.bank_client_services.entities.BankClient;
import pn.bank.bank_client_services.services.BankClientService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bc")
public class BankClientRest {

    @Autowired
    private BankClientService bankClientService;

    @GetMapping( produces = MediaType.APPLICATION_JSON_VALUE)
    public List<BankClient> findById() {
        return bankClientService.findAll();
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Optional<BankClient> getAllClients(@PathVariable("id") Long id) {
        return bankClientService.findById(id);
    }

    @GetMapping(value = "create/{n}",  produces = MediaType.APPLICATION_JSON_VALUE)
    public List<BankClient> createClients(@PathVariable("n") int n) {
        return bankClientService.createBankClients(n);
    }


}
