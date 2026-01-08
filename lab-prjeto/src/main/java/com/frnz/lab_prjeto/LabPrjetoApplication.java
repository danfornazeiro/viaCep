package com.frnz.lab_prjeto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class LabPrjetoApplication {

	public static void main(String[] args) {
		SpringApplication.run(LabPrjetoApplication.class, args);
	}

}
