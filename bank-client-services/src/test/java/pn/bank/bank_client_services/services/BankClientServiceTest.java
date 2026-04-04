package pn.bank.bank_client_services.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import pn.bank.bank_client_services.entities.ClientEntity;
import pn.bank.bank_client_services.entities.ClientEntity;

import java.util.ArrayList;
import java.util.Optional;

@SpringBootTest
class BankClientServiceTest {


    @MockitoBean
    private BankClientService bankClientService;

    private ClientEntity bc;

    @BeforeEach
    void init() {
        bc = new ClientEntity( "b", "p");
    }

    @Test
    void findAll() {
        Mockito.when(bankClientService.findAll()).thenReturn(new ArrayList<>());
        Assertions.assertEquals(bankClientService.findAll().size(), 0);
    }

    @Test
    void findClientById() {
        Mockito.when(bankClientService.findClientById(1L)).thenReturn(Optional.of(bc));
        Assertions.assertTrue(bankClientService.findClientById(1L).isPresent());
    }
}