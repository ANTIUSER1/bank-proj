package pn.bank.bank_account_services.services;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import pn.bank.bank_account_services.entities.Account;
import pn.bank.bank_account_services.repo.AccountRepo;
import reactor.core.publisher.Flux;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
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
    public  void init(){
        httpClient = HttpClient.newHttpClient();
    }

    public List<Account> findAll() {
        return accountRepo.findAll();
    }

    public Optional<Account> findById(Long id) {
        return accountRepo.findById(id);
    }

    public List<Account> findByClientId(Long cid) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(clientUrl+"/api/bc/"+cid))
                .GET()
                .build();
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("response body: " + response.body());
        System.out.println("response body: " + response.body());
        System.out.println("response body: " + response.body());
        System.out.println("response body: " + response.body());
        System.out.println("response body: " + response.body());
        System.out.println("response body: " + response.body());
        System.out.println("response body: " + response.body());
        System.out.println("response body: " + response.body());
if(response.body()!=null){
    return accountRepo.findByClientId(cid);
}
        return new ArrayList<>();
    }


    public List<Account> createAccountsForClient(Long cid, int N){
        List<Account> res=new ArrayList<>(N);
        for(int k=0;k<N;k++){
            res.add(new Account(cid, 10_000_000*Math.random()));
        }
        return  accountRepo.saveAll(res);
    }


}
