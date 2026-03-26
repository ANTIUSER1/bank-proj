package pn.bank.bank_client_services;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
//@EnableDiscoveryClient
public class BankClientServicesApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankClientServicesApplication.class, args);
    }

}
