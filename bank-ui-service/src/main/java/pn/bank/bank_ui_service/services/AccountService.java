package pn.bank.bank_ui_service.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pn.bank.bank_account_entity.messages.InfoMessages;
import pn.bank.bank_ui_service.data.AccountInfoDTO;
import pn.bank.bank_ui_service.data.CashActionType;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

@Service
public class AccountService {

    Logger log = LoggerFactory.getLogger(AccountService.class);
    @Value("${account.url}")
    private String accountURL;

    @Autowired
    private HttpClient httpClient;


    private AccountInfoDTO aidto;

    public AccountInfoDTO getAidto() {
        return aidto;
    }

    public AccountInfoDTO getAccountInfoDTO(String login, String fio, int s, long num) {
        aidto = new AccountInfoDTO(login, fio, s * Math.random(), num);
        return aidto;
    }

    public AccountInfoDTO getAccountInfoDTOFixed() {
        if (aidto == null)
            aidto = getAccountInfoDTO("zaq", "ZXC--CC", 500_000, System.nanoTime());
        return aidto;
    }

    public List<AccountInfoDTO> getAccountInfoDTOList() {
        return List.of(
                this.getAccountInfoDTO("asdfgh", "AA", 10_000, System.nanoTime()),
                this.getAccountInfoDTO("qwerty", "QQ", 100_000, System.nanoTime())
        );
    }


    public void editCash(Long id, Double sum, CashActionType cat) throws IOException, InterruptedException {
        System.out.println(" EDIT CASH:   SUM " + sum + "   ; ID   " + id);

        if (cat.equals(CashActionType.REMOVE)) sum = -sum;
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(accountURL + "/add-money/" + id + "/" + sum))
                .GET()
                .build();
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

    }

    public HttpResponse<String> transfer(double s, Long from, Long to) throws IOException, InterruptedException {
        System.out.println(
                " FROM " + from
                        + "\n TO   " + from
                        + "\n s    " + s
        );
        //   "/transfer/{fromId}/{toId}/{summ}"
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(accountURL + "/transfer/" + from + "/" + to + "/" + s))
                .GET()
                .build();
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("---   TRANSFER RESULT: " + response.body().isEmpty());
        if (response.body().isEmpty()) {
            log.error(InfoMessages.TRANSFER_ERROR);
            return null;
        }
        log.error("++TRANSFER +  " + InfoMessages.TRANSFER_INFO);
        return response;
    }
}
