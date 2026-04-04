package pn.bank.bank_account_services;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
//@ComponentScan( basePackages = {"pn.bank.bank_account_entity.data"})
////@EntityScan( "pn.bank.bank_account_entity.data.AccountImpl")
//@EnableJpaRepositories(basePackages =
//        {
//                "pn.bank.bank_account_entity.data",
//                "pn.bank.bank_account_services.repo"
//        })
public class BankAccountServicesApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankAccountServicesApplication.class, args);
    }

}
