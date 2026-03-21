package pn.bank.bank_account_services.entities;

import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name = "accounts")
public class Account {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Long clientId;
    private Double money;

    public Account(Long clientId, Double money) {
        this.clientId = clientId;
        this.money = money;
    }

    public Account() {
    }

}
