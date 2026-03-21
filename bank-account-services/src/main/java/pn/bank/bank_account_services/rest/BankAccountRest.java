package pn.bank.bank_account_services.rest;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pn.bank.bank_account_services.entities.Account;


@RestController
@RequestMapping("/api/ac")
public class BankAccountRest {

    @Autowired
    private BankAccountRest bankClientService;

    @GetMapping( produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Acco> findById() {
        return bankClientService.findAll();
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Optional<Account> getAllClients(@PathVariable("id") Long id) {
        return bankClientService.findById(id);
    }

    @GetMapping(name = "create/{cid}",  produces = MediaType.APPLICATION_JSON_VALUE)
    public Account  createClients(@PathVariable("cid") Long cid) {
        return bankClientService.createAccount(   cid);
    }


}
