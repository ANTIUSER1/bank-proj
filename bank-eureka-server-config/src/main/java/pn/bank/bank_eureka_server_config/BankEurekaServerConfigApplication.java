package pn.bank.bank_eureka_server_config;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class BankEurekaServerConfigApplication {

	public static void main(String[] args) {
		SpringApplication.run(BankEurekaServerConfigApplication.class, args);
	}

}
