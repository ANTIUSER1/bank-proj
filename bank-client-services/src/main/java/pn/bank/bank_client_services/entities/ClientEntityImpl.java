package pn.bank.bank_client_services.entities;

import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import pn.bank.bank_account_entity.data.ClientEntity;

@Data
@Entity
@NoArgsConstructor
@ToString
@Table(name = "clients")
public class ClientEntityImpl implements ClientEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String login;
    private String password;

    public ClientEntityImpl(String login, String password) {
        this.login = login;
        this.password = password;
    }
}
