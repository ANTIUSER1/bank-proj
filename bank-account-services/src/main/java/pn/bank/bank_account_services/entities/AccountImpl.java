package pn.bank.bank_account_services.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import pn.bank.bank_account_entity.data.Account;

@Data
@Entity
@ToString
@Table(name = "accounts")
public class AccountImpl implements Account {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Long clientId;
    private Double money;

    public AccountImpl() {
        this.money = 0d;
    }

    public AccountImpl(Long clientId, Double money) {
        this.clientId = clientId;
        this.money = money;
    }

    public AccountImpl changeMoney(Double summ) {
        this.money += summ;
        return this;
    }

}
