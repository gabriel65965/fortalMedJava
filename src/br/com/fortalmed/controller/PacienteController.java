package br.com.fortalmed.controller;

import br.com.fortalmed.model.Paciente;
import br.com.fortalmed.facade.FortalMedFacade;

public class PacienteController {
    
    private FortalMedFacade fachada;

    public PacienteController() {
        this.fachada = new FortalMedFacade();
    }


    public void registrarNovoPaciente(String nome, String cpf) {
        Paciente novoPaciente = new Paciente(nome, cpf); 
        fachada.salvarPaciente(novoPaciente);
    }


    public void consultarPaciente(String cpf) {
        fachada.buscarPaciente(cpf);
    }


    public void atualizarDadosPaciente(String nome, String cpf) {
        Paciente pacienteAtualizado = new Paciente(nome, cpf);
        fachada.atualizarPaciente(pacienteAtualizado);
    }


    public void removerPaciente(String cpf) {
        fachada.deletarPaciente(cpf);
    }
}