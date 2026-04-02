package pn.bank.bank_ui_service.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@AllArgsConstructor
@ToString
public class AccountInfoDTO {

    private String login ;
    private String fio ;
    private Integer sum;
    private Long num;


}
