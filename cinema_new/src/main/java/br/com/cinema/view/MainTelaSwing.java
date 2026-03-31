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
        btnUsuario.addActionListener(e -> JOptionPane.showMessageDialog(this, "Use MainSistema > opção 1 para menu Usuário.", "Aviso", JOptionPane.INFORMATION_MESSAGE));
        add(btnUsuario);

        JButton btnCliente = new JButton("Cliente (console)");
        btnCliente.addActionListener(e -> JOptionPane.showMessageDialog(this, "Use MainSistema > opção 2 para menu Cliente.", "Aviso", JOptionPane.INFORMATION_MESSAGE));
        add(btnCliente);

        JButton btnFilme = new JButton("Filme (Swing)");
        btnFilme.addActionListener(e -> SwingUtilities.invokeLater(() -> new FilmeForm().setVisible(true)));
        add(btnFilme);

        JButton btnOutros = new JButton("Outros (console)");
        btnOutros.addActionListener(e -> JOptionPane.showMessageDialog(this, "Use MainSistema para acessar demais menus (programação, sala, etc.).", "Aviso", JOptionPane.INFORMATION_MESSAGE));
        add(btnOutros);

        JButton btnSair = new JButton("Sair");
        btnSair.addActionListener(e -> System.exit(0));
        add(btnSair);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainTelaSwing().setVisible(true));
    }
}
