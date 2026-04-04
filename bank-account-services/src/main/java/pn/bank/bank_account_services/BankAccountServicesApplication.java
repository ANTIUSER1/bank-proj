package pn.bank.bank_account_services;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableDiscoveryClient
public class BankAccountServicesApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankAccountServicesApplication.class, args);
    }

}
