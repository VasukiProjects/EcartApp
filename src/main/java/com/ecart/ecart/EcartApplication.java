package com.ecart.ecart;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

import io.github.cdimascio.dotenv.Dotenv;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class })
public class EcartApplication {

	public static void main(String[] args) {
		Dotenv dotEnv = Dotenv.configure().directory("./").ignoreIfMalformed().ignoreIfMissing().load();
		
		if (dotEnv.get("DB_URL") != null) {
			System.setProperty("DB_URL", dotEnv.get("DB_URL"));
		}
		if (dotEnv.get("DB_USER") != null) {
			System.setProperty("DB_USER", dotEnv.get("DB_USER"));
		}
		if (dotEnv.get("DB_PASS") != null) {
			System.setProperty("DB_PASS", dotEnv.get("DB_PASS"));
		}
		
		SpringApplication.run(EcartApplication.class, args);
	}

}
