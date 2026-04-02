package pn.bank.bank_ui_service.services;

import org.springframework.stereotype.Service;
import pn.bank.bank_ui_service.controller.dto.AccountInfoDTO;

import java.util.List;

@Service
public class AccountService {

public AccountInfoDTO getAccountInfoDTO(String login, String fio){
    return new AccountInfoDTO(login, fio);
}

    public List<AccountInfoDTO> getAccountInfoDTOList( ){
        return List.of(
                this.getAccountInfoDTO("asdfgh", "AA"),
                this.getAccountInfoDTO("qwerty", "QQ")
        );
    }

}
