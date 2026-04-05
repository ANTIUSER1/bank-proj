package pn.bank.bank_ui_service.controller.dto;

import lombok.Data;
import lombok.ToString;
import pn.bank.bank_account_entity.data.ClientEntity;

import java.util.ArrayList;
import java.util.List;


@Data
@ToString
public class ClientData implements ClientEntity {
    private Long id;

    private String login;
    private String password;
    private List<AccountData> accountDataList;

    public ClientData() {
        accountDataList = new ArrayList<>();
    }
}
