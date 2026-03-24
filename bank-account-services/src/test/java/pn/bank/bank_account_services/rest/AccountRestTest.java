package pn.bank.bank_account_services.rest;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import pn.bank.bank_account_services.entities.Account;
import pn.bank.bank_account_services.repo.AccountRepo;
import pn.bank.bank_account_services.services.AccountService;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AccountRest.class)
class AccountRestTest {


    @Autowired
    private MockMvc mvc;


    @MockitoBean
    private AccountService accountService;

    Account acFrom;
    Account acTo;
    List<Account> accList;

    @BeforeEach
    void init(){
        acFrom =new Account(1L, 5000.0);
        acFrom.setId(1L);
        acTo =new Account(2L, 15000.0);
        accList=new ArrayList<>();
        accList.add(acFrom );
        accList.add( acTo);
    }

@Test
    void transferMoney() throws Exception {
        Mockito.when(accountService.transferMoney(1L, 2L, 10.0))
                .thenReturn(accList);
        Assertions.assertEquals(2, accList.size());
        Assertions.assertEquals(10000,
                accList.get(1).getMoney()- accList.get(0).getMoney());
    mvc.perform(MockMvcRequestBuilders.get("/transfer/1/2/5000")
                    .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isOk());
}

}