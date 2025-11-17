package org.jdbctemplate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "org.jdbctemplate")
public class BankingSystemWebServiceApiJdbcTemplateApplication {

	public static void main(String[] args) {
		SpringApplication.run(BankingSystemWebServiceApiJdbcTemplateApplication.class, args);
	}

}
