package pn.bank.bank_account_services.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.SneakyThrows;
import lombok.ToString;
import pn.bank.bank_account_entity.data.AccountEntity;
import pn.bank.bank_account_services.error.TransferException;


@Data
@Entity
@ToString
@Table(name = "accounts")
public class AccountEntityImpl implements AccountEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Long clientId;
    private Double money;

    public AccountEntityImpl() {
        this.money = 0d;
    }

    public AccountEntityImpl(Long clientId, Double money) {
        this.clientId = clientId;
        this.money = money;
    }


    public AccountEntityImpl changeMoney(Double summ) {
        this.money += summ;
        return this;
    }

}
