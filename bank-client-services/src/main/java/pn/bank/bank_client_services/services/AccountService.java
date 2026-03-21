package pn.bank.bank_client_services.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pn.bank.bank_client_services.entities.Account;
import pn.bank.bank_client_services.entities.BankClient;
import pn.bank.bank_client_services.repo.AccountRepo;

import java.util.Optional;

@Service
public class AccountService {

    @Autowired
    private AccountRepo accountRepo;
    @Autowired
    private BankClientService bankClientService;

    public Account getByClientId(Long cid) {
        Optional<BankClient> client = bankClientService.findById(cid);
        if (client.isPresent()) {
            return client.get().getAccount();
        }
        return null;
    }

    public Account updateByClientId(Long cid, Double money) {
        Optional<BankClient> client = bankClientService.findById(cid);
        if (client.isPresent()) {
            Account acc = client.get().getAccount();
            acc.addMoney(money);
            return accountRepo.save(acc);
        }
        return null;
    }
}
