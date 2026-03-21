package pn.bank.bank_client_services.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pn.bank.bank_client_services.entities.Account;
import pn.bank.bank_client_services.services.AccountService;

@RestController
@RequestMapping("/api/acc")
public class AccountRest {

    @Autowired
    private AccountService accountService;

    @GetMapping("/{cid}")
    public Account getByClientId(@PathVariable("cid") Long cid) {
        return accountService.getByClientId(cid);
    }

    @GetMapping("/{cid}/{money}")
    public Account getByClientId(
            @PathVariable("cid") Long cid,
            @PathVariable("cid") Double money
    ) {
        return accountService.updateByClientId(cid, money);
    }
}
