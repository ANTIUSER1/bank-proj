package pn.bank.bank_account_services.services;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pn.bank.bank_account_entity.data.Account;
import pn.bank.bank_account_services.entities.AccountImpl;
import pn.bank.bank_account_services.repo.AccountRepo;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    @Value("${service.client-url}")
    String clientUrl;

    HttpClient httpClient;


    @Autowired
    private AccountRepo accountRepo;

    @PostConstruct
    public void init() {
        httpClient = HttpClient.newHttpClient();
    }

    public List<AccountImpl> findAll() {
        return accountRepo.findAll();
    }

    public Optional<AccountImpl> findById(Long id) {
        return accountRepo.findById(id);
    }

    @Transactional
    public List<AccountImpl> transferMoney(Long fromId, Long toId, Double summ) {
        List<AccountImpl> res = new ArrayList<>();
        Optional<AccountImpl> accFrom = this.findById(fromId);
        Optional<AccountImpl> accTo = this.findById(toId);
        if (accTo.isPresent() && accFrom.isPresent()) {
            AccountImpl accountFrom = accFrom.get();
            AccountImpl accountTo = accTo.get();
            accountFrom = accountFrom.changeMoney(-summ);
            accountTo = accountTo.changeMoney(summ);
            res.add(accountFrom);
            res.add(accountTo);
            return accountRepo.saveAll(res);
        }
        return res;
    }

    public List<AccountImpl> findByClientId(Long cid) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(clientUrl + "/api/bc/" + cid))
                .GET()
                .build();
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.body() != null) {
            return accountRepo.findByClientId(cid);
        }
        return new ArrayList<>();
    }


    //************************************
    public List<AccountImpl> createAccountsForClient(Long cid, int N) {
        List<AccountImpl> res = new ArrayList<>(N);
        for (int k = 0; k < N; k++) {
            res.add(new AccountImpl(cid, 10_000_000 * Math.random()));
        }
        return accountRepo.saveAll(res);
    }
//************************************

}
