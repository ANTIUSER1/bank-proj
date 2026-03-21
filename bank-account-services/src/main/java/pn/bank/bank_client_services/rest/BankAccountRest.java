package pn.bank.bank_client_services.rest;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pn.bank.bank_client_services.entities.Account;
import pn.bank.bank_client_services.services.BankClientService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bc")
public class BankAccountRest {

    @Autowired
    private BankClientService bankClientService;

    @GetMapping( produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Account> findById() {
        return bankClientService.findAll();
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Optional<Account> getAllClients(@PathVariable("id") Long id) {
        return bankClientService.findById(id);
    }

    @GetMapping(name = "create/{n}",  produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Account> createClients(@PathVariable("n") int n) {
        return bankClientService.createBankClients(n);
    }


}
