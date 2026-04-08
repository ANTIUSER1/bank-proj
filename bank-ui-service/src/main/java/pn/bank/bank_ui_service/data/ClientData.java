package pn.bank.bank_ui_service.data;

import lombok.Data;
import lombok.ToString;
import pn.bank.bank_account_entity.data.ClientEntity;

import java.util.ArrayList;
import java.util.List;


@Data
@ToString
public class ClientData implements ClientEntity, Comparable<ClientData> {
    private Long id;

    private String login;
    private String password;
    private String authority;

    private List<AccountData> accountDataList;

    public ClientData() {
        accountDataList = new ArrayList<>();
    }

    @Override
    public int compareTo(ClientData o) {
        return (int) (this.getId() - o.getId());
    }



}
