package com.nk.ProductApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.management.Descriptor;


@OpenAPIDefinition(
		info = @Info(
				title = "Product Service Rest Api documentation",
				description = "Product Service Rest Api",
				version = "v1",
				contact = @Contact(
						name = "Nikhil Kokate",
						email = "nikhilkokate90@gmail.com"
				)
		)
)
@SpringBootApplication
public class ProductApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductApplication.class, args);
	}

}
