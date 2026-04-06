package br.com.fortalmed.facade;

import br.com.fortalmed.model.Paciente;
import br.com.fortalmed.model.Medico;
import br.com.fortalmed.dao.ConexaoBanco;

public class FortalMedFacade {
    
    public void salvarPaciente(Paciente paciente) {
        ConexaoBanco db = ConexaoBanco.obterInstancia(); 
        String sql = "INSERT INTO pacientes (nome, cpf) VALUES ('" + paciente.getNome() + "', '" + paciente.getCpf() + "')";
        db.executarQuery(sql);
    }

    public void buscarPaciente(String cpf) {
        ConexaoBanco db = ConexaoBanco.obterInstancia(); 
        String sql = "SELECT * FROM pacientes WHERE cpf = '" + cpf + "'";
        
        try {
            java.sql.ResultSet rs = db.executarConsulta(sql);

            if (rs != null && rs.next()) {
                System.out.println("Paciente encontrado: " + rs.getString("nome"));
            
            } else {
                System.out.println("Paciente não localizado no Supabase.");
            
            }

        } catch (Exception e) {
            System.out.println("Erro ao processar busca: " + e.getMessage());
        
        }
    
    }

    public void atualizarPaciente(Paciente paciente) {
        ConexaoBanco db = ConexaoBanco.obterInstancia(); 
        String sql = "UPDATE pacientes SET nome = '" + paciente.getNome() + "' WHERE cpf = '" + paciente.getCpf() + "'";
        db.executarQuery(sql);
    }

    public void deletarPaciente(String cpf) {
        ConexaoBanco db = ConexaoBanco.obterInstancia(); 
        String sql = "DELETE FROM pacientes WHERE cpf = '" + cpf + "'";
        db.executarQuery(sql);
    }

    public void salvarMedico(Medico medico) {
        ConexaoBanco db = ConexaoBanco.obterInstancia(); 
        String sql = "INSERT INTO medicos (nome, crm, especialidade) VALUES ('" + medico.getNome() + "', '"+ 
        medico.getCrm() + "', '" + medico.getEspecialidade() + "')";

        db.executarQuery(sql);
    }

    public void buscarMedico(String crm) {
        ConexaoBanco db = ConexaoBanco.obterInstancia(); 
        String sql = "SELECT * FROM medicos WHERE crm = '" + crm + "'";
    
        try {
            java.sql.ResultSet rs = db.executarConsulta(sql);
            if (rs != null && rs.next()) {
                System.out.println("Médico encontrado: " + rs.getString("nome"));

            } else {
                System.out.println("Médico não localizado no Supabase.");

            }
        } catch (Exception e) {
            System.out.println("Erro ao processar busca: " + e.getMessage());

        }
    }

    public void atualizarMedico(Medico medico) {
        ConexaoBanco db = ConexaoBanco.obterInstancia(); 
        String sql = "UPDATE medicos SET nome = '" + medico.getNome() + "', especialidade = '" + medico.getEspecialidade() + 
                     "' WHERE crm = '" + medico.getCrm() + "'";
        
        db.executarQuery(sql);
    }

    public void deletarMedico(String crm) {
        ConexaoBanco db = ConexaoBanco.obterInstancia(); 
        String sql = "DELETE FROM medicos WHERE crm = '" + crm + "'";
        db.executarQuery(sql);
    }
}