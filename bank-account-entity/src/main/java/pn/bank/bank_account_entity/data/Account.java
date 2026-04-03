package pn.bank.bank_account_entity.data;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Data
@Entity
@ToString
@Table(name = "accounts", schema = "bankbc")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Long clientId;
    private Double money;

    public Account() {
        this.money = 0d;
    }

    public Account(Long clientId, Double money) {
        this.clientId = clientId;
        this.money = money;
    }

    public Account changeMoney(Double summ) {
        this.money += summ;
        return this;
    }

}
