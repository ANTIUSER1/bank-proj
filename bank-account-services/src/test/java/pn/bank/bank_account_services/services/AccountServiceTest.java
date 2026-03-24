package pn.bank.bank_account_services.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import pn.bank.bank_account_services.entities.Account;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@SpringBootTest
class AccountServiceTest {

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
    void findById() {
        Mockito.when(accountService.findById(1L)).thenReturn(Optional.of(acFrom));
      System.out.println( "AAA "+accountService.findById(1L).get());
        Assertions.assertEquals(1L,accountService.findById(1L).get().getId() );
        Assertions.assertTrue(accountService.findById(1L).isPresent() );
    }

    @Test
    void transferMoney() {
        Mockito.when(accountService.transferMoney(1L, 2L, 10.0))
                .thenReturn(accList);
Assertions.assertEquals(2, accList.size());
Assertions.assertEquals(10000, accList.get(1).getMoney()- accList.get(0).getMoney());
    }

    @Test
    void findByClientId() throws IOException, InterruptedException {
        Mockito.when(accountService.findByClientId(1L)).thenReturn(new ArrayList<>());
      Assertions.assertEquals(0,  accountService.findByClientId(1L).size());
    }
}