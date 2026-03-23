package pn.bank.bank_client_services.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;


@Data
@Entity
@ToString
@Table(name = "clients")
public class BankClient {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String login;
    private String password;

    public BankClient() {
    }

    public BankClient(String login, String password) {
        this.login = login;
        this.password = password;
    }
}
