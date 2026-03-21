package pn.bank.bank_client_services.rest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import pn.bank.bank_client_services.entities.BankClient;
import pn.bank.bank_client_services.repo.BankClientRepo;
import pn.bank.bank_client_services.services.BankClientService;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(BankClientRest.class)
class BankClientRestTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private BankClientRepo bankClientRepo;

    @MockitoBean
    private BankClientService bankClientService ;

    private BankClient bc;

    @BeforeEach
    void init(){
        bc=new BankClient("b","p");
    }

    @Test
    void findById() throws Exception {
        Mockito.when(bankClientService.findById(1L)).thenReturn(Optional.of(bc));

mvc.perform(MockMvcRequestBuilders.get("/api/bc/2")
       .contentType(MediaType.APPLICATION_JSON_VALUE) )
        .andExpect(status().isOk());

    }

    @Test
    void getAllClients() throws Exception {
        Mockito.when(bankClientService.findAll()).thenReturn( new ArrayList<>());

        mvc.perform(MockMvcRequestBuilders.get("/api/bc/2")
                        .contentType(MediaType.APPLICATION_JSON_VALUE) )
                .andExpect(status().isOk());

    }
}