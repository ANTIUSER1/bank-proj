package pn.bank.bank_account_services.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pn.bank.bank_account_entity.data.Account;
import pn.bank.bank_account_services.entities.AccountImpl;
import pn.bank.bank_account_services.services.AccountService;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/ac")
public class AccountRest {

    @Autowired
    private AccountService accountService;


    @GetMapping
    public List<AccountImpl> findAll() {
        return accountService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<AccountImpl> findById(@PathVariable("id") Long id) {
        return accountService.findById(id);
    }

    @GetMapping("/client/{cid}")
    public List<AccountImpl> findByClientId(@PathVariable("cid") Long cid) throws IOException, InterruptedException {
        return accountService.findByClientId(cid);
    }

    @GetMapping("/transfer/{fromId}/{toId}/{summ}")
    public List<AccountImpl> transferMoney(
            @PathVariable("fromId") Long fromId,
            @PathVariable("toId") Long toId,
            @PathVariable("summ") Double summ) {
        return accountService.transferMoney(fromId, toId, summ);
    }


    //************************************
    @GetMapping("/add/{cid}/{N}")
    public List<AccountImpl> createAccountsForClient(
            @PathVariable("cid") Long cid,
            @PathVariable("N") int N) {
        return accountService.createAccountsForClient(cid, N);
    }
    //************************************


}
