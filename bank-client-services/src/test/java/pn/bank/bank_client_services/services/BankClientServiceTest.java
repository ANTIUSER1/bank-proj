package pn.bank.bank_client_services.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import pn.bank.bank_client_services.entities.BankClient;
import pn.bank.bank_client_services.repo.BankClientRepo;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BankClientServiceTest {

//    @MockitoBean
//    private BankClientRepo bankClientRepo;

    @MockitoBean
    private BankClientService bankClientService ;

    private BankClient bc;

    @BeforeEach
    void init(){
        bc=new BankClient("b","p");
    }

    @Test
    void findAll() {
        Mockito.when(bankClientService.findAll()).thenReturn(new ArrayList<>());
        Assertions.assertEquals(bankClientService.findAll().size(), 0);
    }

    @Test
    void findById() {
        Mockito.when(bankClientService.findById(1L)).thenReturn(Optional.of(bc));
        Assertions.assertTrue(bankClientService.findById(1L).isPresent());
    }
}