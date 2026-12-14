package com.inventory_api.inventori_api;

import org.springframework.boot.SpringApplication;

public class TestInventoriApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(InventoriApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
