package pn.bank.bank_account_services.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import pn.bank.bank_account_services.entities.Account;
import pn.bank.bank_account_services.repo.AccountRepo;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    @Value("${service.client-url}")
    String clientUrl;

    @Autowired
    private WebClient webClient;

    @Autowired
    private AccountRepo accountRepo;

    public Optional<Account> findById(Long id){
        return accountRepo.findById(id);
    }

    public List<Account> findByClientId(Long cid){
       webClient= webClient.mutate()
               .baseUrl(clientUrl + "/" + cid).build();
Flux<Account> accountFlux=webClient.get().retrieve().bodyToFlux(Account.class);
List<Account> accountList = accountFlux.collectList().block();

for(Account  acc:accountList){
    System.out.println("    --------ACCOUNT "+acc);
}
return accountList;
    }

    public List<Account> findAll() {
        return accountRepo.findAll();
    }
}
