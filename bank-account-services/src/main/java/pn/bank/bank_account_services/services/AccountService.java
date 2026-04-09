package pn.bank.bank_account_services.services;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pn.bank.bank_account_services.entities.AccountEntityImpl;
import pn.bank.bank_account_services.error.TransferException;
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
    private  String clientUrl;

    private  HttpClient httpClient;


    @Autowired
    private AccountRepo accountRepo;

    @PostConstruct
    public void init() {
        httpClient = HttpClient.newHttpClient();
    }

    public List<AccountEntityImpl> findAll() {
        return accountRepo.findAll();
    }

    public Optional<AccountEntityImpl> findById(Long id) {
        return accountRepo.findById(id);
    }


    public List<AccountEntityImpl> transferMoney(Long fromId, Long toId, Double summ) {
        List<AccountEntityImpl> res = new ArrayList<>();
        Optional<AccountEntityImpl> accFrom = this.findById(fromId);
        Optional<AccountEntityImpl> accTo = this.findById(toId);
          if (accTo.isPresent() && accFrom.isPresent()) {
             AccountEntityImpl accountFrom = accFrom.get();
             AccountEntityImpl accountTo = accTo.get();
             double fm=accountFrom.getMoney();


              if(fm-summ<0){
                 return null;
             }

             accountFrom = accountFrom.changeMoney(-summ);
             accountTo = accountTo.changeMoney(summ);
             res.add(accountFrom);
             res.add(accountTo);
             return accountRepo.saveAll(res);
         }
         return res;



    }

    public List<AccountEntityImpl> findByClientId(Long cid) throws IOException, InterruptedException {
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

    public Optional<AccountEntityImpl> addMoney(Long id, Double money) throws Exception {
        Optional<AccountEntityImpl> accountEntityOptional=accountRepo.findById(id);
        if(accountEntityOptional.isPresent()){
            AccountEntityImpl account=accountEntityOptional.get();
            account=account.changeMoney(money);
            return Optional.of( accountRepo.save(account) );
        }
       throw new Exception("There is no Account of "+id);

    }

    //************************************
    public List<AccountEntityImpl> createAccountsForClient(Long cid, int N) {
        List<AccountEntityImpl> res = new ArrayList<>(N);
        for (int k = 0; k < N; k++) {
            res.add(new AccountEntityImpl(cid, 10_000_000 * Math.random()));
        }
        return accountRepo.saveAll(res);
    }

//************************************

}
