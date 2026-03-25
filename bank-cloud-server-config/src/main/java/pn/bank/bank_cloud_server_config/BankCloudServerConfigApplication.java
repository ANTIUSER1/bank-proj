package pn.bank.bank_cloud_server_config;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
//@EnableConfigServer
public class BankCloudServerConfigApplication {

	public static void main(String[] args) {
		SpringApplication.run(BankCloudServerConfigApplication.class, args);
	}

}
