package com.demo.fusion;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "Fusion API", version = "v1", description = "Looks up the results of fusion requests."))
public class FusionApplication {

	public static void main(String[] args) {
		SpringApplication.run(FusionApplication.class, args);
	}

}
