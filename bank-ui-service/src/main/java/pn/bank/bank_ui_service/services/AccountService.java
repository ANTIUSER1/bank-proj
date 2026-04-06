package pn.bank.bank_ui_service.services;

import org.springframework.stereotype.Service;
import pn.bank.bank_ui_service.controller.dto.AccountInfoDTO;
import pn.bank.bank_ui_service.controller.dto.CashAction;

import java.util.List;

@Service
public class AccountService {

    private AccountInfoDTO aidto;

    public AccountInfoDTO getAidto() {
        return aidto;
    }

    public AccountInfoDTO getAccountInfoDTO(String login, String fio, int s, long num) {
        aidto = new AccountInfoDTO(login, fio, s*Math.random(), num);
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


    public void setName(String name) {
//        System.out.println(" 0:  AI-DTO "+aidto);
//        aidto.setFio(name);
//        System.out.println(" 1:  AI-DTO "+aidto);
    }

    public void editCash(int value, CashAction action) {
    }

    public void transfer(int s, Long from, Long to) {
        System.out.println(
                " FROM " + from
                        + "\n TO   " + from
                        + "\n s    " + s
        );
    }
}
