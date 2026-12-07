
package br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ConnectionFactory {

    private static final String DB_HOST = System.getenv("DB_HOST");
    private static final String DB_PORT = System.getenv("DB_PORT");
    private static final String DB_NAME = System.getenv("DB_NAME");
    private static final String DB_USER = System.getenv("DB_USER");
    private static final String DB_PASSWORD = System.getenv("DB_PASSWORD");

    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";

    private static ConnectionFactory instance;

    private ConnectionFactory() {
        try {
            Class.forName(DB_DRIVER);
        } catch (ClassNotFoundException ex) {
            throw new RuntimeException("Driver do banco de dados não encontrado.", ex);
        }
    }

    public static ConnectionFactory getInstance() {
        if (instance == null) {
            instance = new ConnectionFactory();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {

        if (DB_HOST == null || DB_PORT == null || DB_NAME == null
                || DB_USER == null || DB_PASSWORD == null) {
            throw new SQLException("Variáveis de conexão com o banco não configuradas no Railway.");
        }

        String DB_URL = "jdbc:mysql://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME
                + "?serverTimezone=UTC";

        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    public PreparedStatement getPreparedStatement(String sql) throws SQLException {

        Connection con = getConnection();

        return con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
    }
}
