package br.com.restaurante.persistencia;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.stream.Collectors;

public class InicializadorBanco {

    // Conecta inicialmente ao MySQL sem apontar para um banco especifico para poder cria-lo
    private static final String URL_ROOT = "jdbc:mysql://localhost:3306/?useTimezone=true&serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String SENHA = ""; // Mantenha vazia para o padrao do XAMPP

    public static void main(String[] args) {
        System.out.println("Iniciando execucao do schema.sql...");

        try (InputStream is = InicializadorBanco.class.getClassLoader().getResourceAsStream("schema.sql")) {
            if (is == null) {
                System.err.println("Erro: schema.sql nao foi encontrado em src/main/resources!");
                return;
            }

            String conteudoSql = new BufferedReader(new InputStreamReader(is))
                    .lines()
                    .collect(Collectors.joining("\n"));

            // Divide os comandos pelo ponto e virgula
            String[] comandos = conteudoSql.split(";");

            try (Connection conn = DriverManager.getConnection(URL_ROOT, USUARIO, SENHA);
                 Statement stmt = conn.createStatement()) {

                for (String comando : comandos) {
                    String sqlLimpo = comando.trim();
                    if (!sqlLimpo.isEmpty()) {
                        stmt.execute(sqlLimpo);
                        System.out.println("Executado: " + sqlLimpo.replace("\n", " "));
                    }
                }
                System.out.println("\n-> Banco restaurante_soap e tabelas criados com sucesso!");
            }

        } catch (Exception e) {
            System.err.println("Falha ao inicializar o banco: " + e.getMessage());
            e.printStackTrace();
        }
    }
}