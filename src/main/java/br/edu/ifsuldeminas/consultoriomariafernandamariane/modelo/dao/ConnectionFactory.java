/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ConnectionFactory { //conectar ao Banco de Dados

    private static final String DB_URL = valor("DB_URL", "mysql://root:MwVipBWjyqUidYJjTcKGbYfHVwIjjhRJ@sakura.proxy.rlwy.net:37558/railway");
    private static final String DB_DRIVER = "sakura.proxy.rlwy.net";
    private static final String DB_USER = valor("DB_USER", "root");
    private static final String DB_PASSWORD = valor("DB_PASSWORD", "MwVipBWjyqUidYJjTcKGbYfHVwIjjhRJ");


    // Le a configuracao de variaveis de ambiente (usadas no servidor); se nao existirem, usa o valor local.
    private static String valor(String nome, String padrao) {
        String v = System.getenv(nome);
        return (v == null || v.trim().isEmpty()) ? padrao : v;
    }

    private static ConnectionFactory instance;

    /*O construtor é privado para impedir a criação direta de instâncias da classe fora dela mesma. 
    Dentro do construtor, o driver JDBC é carregado usando Class.forName(DB_DRIVER). 
    Se o driver não for encontrado, uma exceção ClassNotFoundException é capturada e uma nova RuntimeException 
    é lançada, indicando que o driver do banco de dados não foi encontrado.*/
    private ConnectionFactory() {
        try {
            Class.forName(DB_DRIVER);
        } catch (ClassNotFoundException ex) {
            throw new RuntimeException("Driver do banco de dados não encontrado." + ex);
        }
    }

    public static ConnectionFactory getInstance() {
        if (instance == null) {
            instance = new ConnectionFactory();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

    }

    public PreparedStatement getPreparedStatement(String sql) throws SQLException {

        Connection con = getConnection();
        return con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
    }

}

