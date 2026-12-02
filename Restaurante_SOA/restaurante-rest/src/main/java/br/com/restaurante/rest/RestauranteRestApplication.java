package br.com.restaurante.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RestauranteRestApplication {

    public static void main(String[] args) {
        // Direciona o modulo restaurante-dominio para o banco exclusivo do REST
        System.setProperty("restaurante.db.name", "restaurante_rest");
        SpringApplication.run(RestauranteRestApplication.class, args);
    }
}