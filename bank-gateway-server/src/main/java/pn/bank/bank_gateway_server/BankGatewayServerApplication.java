package pn.bank.bank_gateway_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
//@EnableDiscoveryClient
public class BankGatewayServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(BankGatewayServerApplication.class, args);
	}

}
