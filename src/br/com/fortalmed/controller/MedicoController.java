package br.com.fortalmed.controller;

import br.com.fortalmed.model.Medico;
import br.com.fortalmed.facade.FortalMedFacade;

public class MedicoController {
    
    private FortalMedFacade apiHospital;

    public MedicoController() {
        this.apiHospital = new FortalMedFacade();
    }

    public void salvar(String nome, String crm, String especialidade) {
        if(nome.isEmpty() || crm.isEmpty()) return;

        Medico m = new Medico(nome, crm, especialidade); 
        apiHospital.salvarMedico(m);
    }

    public void buscar(String crm) {
        apiHospital.buscarMedico(crm);
    }

    public void atualizar(String nome, String crm, String especialidade) {
        Medico medicoAtualizado = new Medico(nome, crm, especialidade);
        apiHospital.atualizarMedico(medicoAtualizado);
    }

    public void excluir(String crm) {
        apiHospital.deletarMedico(crm);
    }
}