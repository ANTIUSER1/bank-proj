package pn.bank.bank_ui_service.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@AllArgsConstructor
@ToString
public class AccountInfoDTO implements Comparable<AccountInfoDTO> {

    private String login;
    private String fio;
    private Double sum;
    private Long num;

    @Override
    public int compareTo(AccountInfoDTO o) {
        return (int) (this.num - o.num);
    }


}
