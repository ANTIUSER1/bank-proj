package pn.bank.bank_account_services.services;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import pn.bank.bank_account_services.entities.Account;
import pn.bank.bank_account_services.repo.AccountRepo;
import reactor.core.publisher.Flux;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    @Value("${service.client-url}")
    String clientUrl;



    private WebClient webClient;

    @Autowired
    private AccountRepo accountRepo;

    @PostConstruct
    public  void init(){
        webClient=WebClient.create();
    }

    public List<Account> findAll() {
        return accountRepo.findAll();
    }

    public Optional<Account> findById(Long id) {
        return accountRepo.findById(id);
    }

    public List<Account> findByClientId(Long cid) {
        webClient = webClient.mutate()
                .baseUrl(clientUrl + "/" + cid).build();
        Flux<Account> accountFlux = webClient.get().retrieve().bodyToFlux(Account.class);
        List<Account> accountList = accountFlux.collectList().block();

        for (Account acc : accountList) {
            System.out.println("    --------ACCOUNT " + acc);
        }
        return accountList;
    }


    public List<Account> createAccountsForClient(Long cid, int N){
        List<Account> res=new ArrayList<>(N);
        for(int k=0;k<N;k++){
            res.add(new Account(cid, 10_000_000*Math.random()));
        }
        return  accountRepo.saveAll(res);
    }


}
