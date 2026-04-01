package br.com.cinema.view;

import javax.swing.*;
import java.awt.*;

public class MainTelaSwing extends JFrame {

    public MainTelaSwing() {
        setTitle("Sistema Cinema - Tela");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(360, 250);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 1, 8, 8));

        add(new JLabel("Escolha uma tela:", SwingConstants.CENTER));

        JButton btnUsuario = new JButton("Usuário (console)");
        btnUsuario.addActionListener(e -> SwingUtilities.invokeLater(() -> new UsuarioForm().setVisible(true)));
        add(btnUsuario);

        JButton btnCliente = new JButton("Cliente (console)");
        btnCliente.addActionListener(e -> SwingUtilities.invokeLater(() -> new ClienteForm().setVisible(true)));
        add(btnCliente);

        JButton btnFilme = new JButton("Filme (Swing)");
        btnFilme.addActionListener(e -> SwingUtilities.invokeLater(() -> new FilmeForm().setVisible(true)));
        add(btnFilme);

        JButton btnOutros = new JButton("Outros (console)");
        btnOutros.addActionListener(e -> JOptionPane.showMessageDialog(this, "Em breve!", "Aviso", JOptionPane.INFORMATION_MESSAGE));
        add(btnOutros);

        JButton btnSair = new JButton("Sair");
        btnSair.addActionListener(e -> System.exit(0));
        add(btnSair);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainTelaSwing().setVisible(true));
    }
}
