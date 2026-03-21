package pn.bank.bank_client_services.entities;

import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name = "clients")
public class BankClient {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String login;
    private String password;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "account_id", referencedColumnName = "id")
    private Account account;


}
