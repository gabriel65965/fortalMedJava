package br.com.fortalmed.view;

import br.com.fortalmed.controller.MedicoController;
import javax.swing.*;

public class MedicoView extends JFrame {
    private MedicoController objetoControlador;

    public MedicoView() {
        this.objetoControlador = new MedicoController();
        configurarTela();
    }

    public void exibirTela() {
        this.setVisible(true);
    }

    private void configurarTela() {
        setTitle("FortalMed - Gestão de Médicos");
        setSize(350, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel rotuloNome = new JLabel("Nome Médico:");
        rotuloNome.setBounds(20, 20, 100, 25);
        add(rotuloNome);

        JTextField campoNome = new JTextField();
        campoNome.setBounds(120, 20, 180, 25);
        add(campoNome);

        JLabel rotuloCrm = new JLabel("CRM:");
        rotuloCrm.setBounds(20, 60, 100, 25);
        add(rotuloCrm);

        JTextField campoCrm = new JTextField();
        campoCrm.setBounds(120, 60, 180, 25);
        add(campoCrm);

        JLabel rotuloEsp = new JLabel("Especialidade:");
        rotuloEsp.setBounds(20, 100, 100, 25);
        add(rotuloEsp);

        JTextField campoEsp = new JTextField();
        campoEsp.setBounds(120, 100, 180, 25);
        add(campoEsp);

        JButton btnSalvar = new JButton("Cadastrar");
        btnSalvar.setBounds(20, 150, 120, 30);
        add(btnSalvar);

        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(150, 150, 120, 30);
        add(btnBuscar);

        JButton btnAtualizar = new JButton("Atualizar");
        btnAtualizar.setBounds(20, 190, 120, 30);
        add(btnAtualizar);

        JButton btnDeletar = new JButton("Remover");
        btnDeletar.setBounds(150, 190, 120, 30);
        add(btnDeletar);

        JButton btnIrPacientes = new JButton("<< Voltar para Pacientes");
        btnIrPacientes.setBounds(20, 280, 250, 30);
        add(btnIrPacientes);

        btnSalvar.addActionListener(e -> {
            objetoControlador.salvar(campoNome.getText(), campoCrm.getText(), campoEsp.getText());
            JOptionPane.showMessageDialog(null, "FortalMed - Médico cadastrado no Supabase!");
        });

        btnBuscar.addActionListener(e -> {
            objetoControlador.buscar(campoCrm.getText());
            JOptionPane.showMessageDialog(null, "Busca realizada. Verifique o console.");
        });

        btnAtualizar.addActionListener(e -> {
            String nome = campoNome.getText();
            String crm = campoCrm.getText();
            String esp = campoEsp.getText();
            objetoControlador.atualizar(nome, crm, esp);
            JOptionPane.showMessageDialog(null, "Dados do médico atualizados!");
        });

        btnDeletar.addActionListener(e -> {
            String crmParaDeletar = campoCrm.getText();
            objetoControlador.excluir(crmParaDeletar);
            JOptionPane.showMessageDialog(null, "Médico removido do sistema!");
            campoNome.setText("");
            campoCrm.setText("");
            campoEsp.setText("");
        });

        btnIrPacientes.addActionListener(e -> {
            this.dispose();
            new PacienteView();
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new MedicoView();
    }
}