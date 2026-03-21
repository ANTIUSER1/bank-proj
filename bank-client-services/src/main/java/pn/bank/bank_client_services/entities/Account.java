package pn.bank.bank_client_services.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private double money;

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "account")
    private BankClient bankClient;


    public void addMoney(Double summ) {
        this.money += summ;
    }
}
