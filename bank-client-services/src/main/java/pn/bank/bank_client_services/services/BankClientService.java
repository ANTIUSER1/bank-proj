package pn.bank.bank_client_services.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pn.bank.bank_client_services.entities.ClientEntity;
import pn.bank.bank_client_services.repo.BankClientRepo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BankClientService {

    @Autowired
    private BankClientRepo bankClientRepo;

    public List<ClientEntity> findAll() {
        return bankClientRepo.findAll();
    }

    public Optional<ClientEntity> findClientById(Long id) {
        return bankClientRepo.findById(id);
    }

//
//    public List<BankClient> createBankClients(int N) {
//        List<BankClient> result = new ArrayList<>(N);
//        for (int k = 0; k < N; k++) {
//            long last = (long) ((System.currentTimeMillis() + System.nanoTime()) * Math.random());
//            String s = last + "";
//            s = s.substring(s.length() - 5);
//            BankClient bc = new BankClient("bc-" + s, "pw-" + s);
//            result.add(bc);
//        }
//        return bankClientRepo.saveAll(result);
//    }
}
