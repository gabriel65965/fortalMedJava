package br.com.fortalmed.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ConexaoBanco {
    private static ConexaoBanco instancia = null;
    private Connection conexao;

    public ResultSet executarConsulta(String sql) {
    try {
        Statement stmt = conexao.createStatement();
        // Para SELECT, usamos executeQuery em vez de executeUpdate
        return stmt.executeQuery(sql);
    } catch (Exception e) {
        System.out.println("[Erro Consulta]: " + e.getMessage());
        return null;
    }
}

    // Dados que você acabou de encontrar
    private String url = "jdbc:postgresql://db.ojufztzfzsynrwpmvhhj.supabase.co:5432/postgres";
    private String usuario = "postgres";
    private String senha = "Tecnica@123";

    private ConexaoBanco() {
        try {
            // Carrega o driver do PostgreSQL
            Class.forName("org.postgresql.Driver");
            this.conexao = DriverManager.getConnection(url, usuario, senha);
            System.out.println("[FortalMed] Sucesso: Conectado ao Supabase!");
        } catch (Exception e) {
            System.out.println("[Erro Conexao]: " + e.getMessage());
        }
    }

    public static synchronized ConexaoBanco obterInstancia() {
        if (instancia == null) {
            instancia = new ConexaoBanco();
        }
        return instancia;
    }

    public void executarQuery(String sql) {
        try {
            Statement stmt = conexao.createStatement();
            stmt.executeUpdate(sql);
            System.out.println("[SQL Executado no Supabase]: " + sql);
        } catch (Exception e) {
            System.out.println("[Erro SQL]: " + e.getMessage());
        }
    }
}