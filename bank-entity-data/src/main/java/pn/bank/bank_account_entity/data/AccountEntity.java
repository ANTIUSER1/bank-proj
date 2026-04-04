package pn.bank.bank_account_entity.data;

public interface AccountEntity {

    Long getId();

    Long getClientId();

    Double getMoney();

    AccountEntity changeMoney(Double summ);

}
