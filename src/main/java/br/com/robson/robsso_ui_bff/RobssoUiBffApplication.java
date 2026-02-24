package br.com.robson.robsso_ui_bff;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "br.com.robson.robsso_ui_bff.infrastructure.feign")
public class RobssoUiBffApplication {

	public static void main(String[] args) {
		SpringApplication.run(RobssoUiBffApplication.class, args);
	}

}
