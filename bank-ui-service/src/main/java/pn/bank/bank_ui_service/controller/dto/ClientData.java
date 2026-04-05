package pn.bank.bank_ui_service.controller.dto;

import lombok.Data;
import lombok.ToString;
import pn.bank.bank_account_entity.data.ClientEntity;


@Data
@ToString
public class ClientData implements ClientEntity {
    private Long id;

    private String login;
    private String password;

}
