package pn.bank.bank_client_services.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class BankAccountService {

    @Value("${service.client-url}")
    String clientUrl;

    @Autowired
    private BankAccountRepo bankAccountRepo;
    @Autowired
    private WebClient webClient;

    public List<Account> findAll() {
        return bankAccountRepo.findAll();
    }

    public Optional<Account> findById(Long id) {
        return bankAccountRepo.findById(id);
    }


    public Account createAccount(Long cid) {
        Mono<String> stringMono = webClient.mutate().baseUrl(clientUrl + "/" + cid)
                .build().get()
                .retrieve().bodyToMono(String.class);
        if (stringMono.blockOptional().isPresent()) {
            System.out.println("   REMOTE DATA:   "+stringMono.blockOptional().get());
            Account res = new Account(cid, 0.0);
            return bankAccountRepo.save(res);
        }
        return null;
    }
}
