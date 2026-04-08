package pn.bank.bank_client_services;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import pn.bank.bank_account_entity.data.ClientEntityImpl;

@SpringBootApplication
@EnableDiscoveryClient
@EntityScan(basePackages = "pn.bank.bank_account_entity.data")
public class BankClientServicesApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankClientServicesApplication.class, args);
    }

}
