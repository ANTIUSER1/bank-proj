package pn.bank.bank_ui_service.controller.dto;

import lombok.Data;
import lombok.ToString;
import pn.bank.bank_account_entity.data.AccountEntity;

@Data
@ToString
public class AccountData implements AccountEntity {
    private Long id;

    private Long clientId;
    private Double money;

    public AccountData changeMoney(Double summ) {
        this.money += summ;
        return this;
    }
}
