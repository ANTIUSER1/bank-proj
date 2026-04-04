package pn.bank.bank_account_entity.data;

public interface Account {

    Long getId();

    Long getClientId();

    Double getMoney();

    Account changeMoney(Double summ);

}
