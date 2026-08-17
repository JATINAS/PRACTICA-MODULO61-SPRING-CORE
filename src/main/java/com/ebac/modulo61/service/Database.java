package com.ebac.modulo61.service;

import org.springframework.beans.factory.annotation.Value;

public class Database {

    @Value("${db.dev.url}")
    String dbUrl;

    @Value("root")
    String user;

    @Value("${VARIABLE_AMBIENTE}")
    String variableAmbente;

    public String getById(int id) {
        System.out.println("Url de la base de datos: " + dbUrl);
        System.out.println("Usuario definido: " + user);
        System.out.println("Valor de la variable de ambiente: " + variableAmbente);
        return "Elemento con id: " + id + " encontrado.";
    }
}
