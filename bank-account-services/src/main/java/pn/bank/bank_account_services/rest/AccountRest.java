package pn.bank.bank_account_services.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pn.bank.bank_account_services.entities.Account;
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
    public List<Account> findAll(){
        return accountService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Account> findById(@PathVariable("id")  Long id){
        return accountService.findById(id);
    }

    @GetMapping("/client/{cid}")
    public List<Account> findByClientId(@PathVariable("cid")  Long cid) throws IOException, InterruptedException {
       System.out.println(" CLIENT BY ID "+cid);
        return accountService.findByClientId(cid);
    }

    @GetMapping("/add/{cid}/{N}")
    public List<Account> createAccountsForClient(
            @PathVariable("cid")    Long cid,
            @PathVariable("N")    int N){
        return accountService.createAccountsForClient(cid, N);
    }
}
