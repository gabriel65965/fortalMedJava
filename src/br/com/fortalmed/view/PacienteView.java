package br.com.fortalmed.view;

import br.com.fortalmed.controller.PacienteController;
import javax.swing.*;

public class PacienteView extends JFrame {
    private PacienteController objetoControlador;

    public PacienteView() {
        this.objetoControlador = new PacienteController();
        configurarTela();
    }

    private void configurarTela() {
        setTitle("FortalMed - Gestão de Pacientes");
        setSize(350, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel rotuloNome = new JLabel("Nome Paciente:");
        rotuloNome.setBounds(20, 20, 100, 25);
        add(rotuloNome);

        JTextField campoNome = new JTextField();
        campoNome.setBounds(120, 20, 180, 25);
        add(campoNome);

        JLabel rotuloCpf = new JLabel("CPF:");
        rotuloCpf.setBounds(20, 60, 100, 25);
        add(rotuloCpf);

        JTextField campoCpf = new JTextField();
        campoCpf.setBounds(120, 60, 180, 25);
        add(campoCpf);

        JButton btnSalvar = new JButton("Cadastrar");
        btnSalvar.setBounds(20, 110, 120, 30);
        add(btnSalvar);

        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(150, 110, 120, 30);
        add(btnBuscar);

        JButton btnAtualizar = new JButton("Atualizar");
        btnAtualizar.setBounds(20, 150, 120, 30);
        add(btnAtualizar);

        JButton btnDeletar = new JButton("Remover");
        btnDeletar.setBounds(150, 150, 120, 30);
        add(btnDeletar);

        JButton btnIrMedicos = new JButton("Menu Médicos >>");
        btnIrMedicos.setBounds(20, 250, 250, 30);
        add(btnIrMedicos);

        btnSalvar.addActionListener(e -> {
            objetoControlador.registrarNovoPaciente(campoNome.getText(), campoCpf.getText());
            JOptionPane.showMessageDialog(null, "FortalMed - Paciente cadastrado no Supabase!");
        });

        btnBuscar.addActionListener(e -> {
            objetoControlador.consultarPaciente(campoCpf.getText());
            JOptionPane.showMessageDialog(null, "Busca enviada ao banco.");
        });

        btnAtualizar.addActionListener(e -> {
            objetoControlador.atualizarDadosPaciente(campoNome.getText(), campoCpf.getText());
            JOptionPane.showMessageDialog(null, "Dados atualizados com sucesso!");
        });

        btnDeletar.addActionListener(e -> {
            String cpfParaDeletar = campoCpf.getText();
            objetoControlador.removerPaciente(cpfParaDeletar);
            JOptionPane.showMessageDialog(null, "Registro removido do Supabase!");
            campoNome.setText("");
            campoCpf.setText("");
        });

        btnIrMedicos.addActionListener(e -> {
            this.dispose();
            new MedicoView().exibirTela();
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new PacienteView();
    }
}