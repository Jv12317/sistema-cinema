package br.com.cinema.view;

import br.com.cinema.dao.UsuarioDAO;
import br.com.cinema.model.Usuario;
import br.com.cinema.util.Conexao;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.util.List;

public class UsuarioForm extends JFrame {

    private JLabel lblIdExibicao;
    private JTextField txtNome;
    private JTextField txtTelefone;
    private JTextField txtEmail;
    private JPasswordField txtSenha;
    private JCheckBox chkFuncionario;

    private JButton btnNovo;
    private JButton btnSalvar;
    private JButton btnLimpar;

    private JTable tabelaUsuarios;
    private DefaultTableModel modeloTabela;

    private UsuarioDAO usuarioDAO;
    private boolean atualizandoTabela;

    public UsuarioForm() {
        try {
            Connection conn = Conexao.obterConexao();
            usuarioDAO = new UsuarioDAO(conn);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao conectar ao banco:\n" + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        setTitle("Cadastro de Usuários");
        setMinimumSize(new Dimension(760, 560));
        setSize(900, 640);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        try {
            for (UIManager.LookAndFeelInfo laf : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(laf.getName())) {
                    UIManager.setLookAndFeel(laf.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            // fallback
        }

        initComponents();
        carregarTabela();
        aplicarEstilo();
    }

    private void aplicarEstilo() {
        getContentPane().setBackground(new Color(245, 248, 252));
        aplicarEstiloBotao(btnNovo, new Color(0, 123, 255));
        aplicarEstiloBotao(btnSalvar, new Color(40, 167, 69));
        aplicarEstiloBotao(btnLimpar, new Color(108, 117, 125));
    }

    private void aplicarEstiloBotao(JButton botao, Color cor) {
        botao.setBackground(cor);
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
    }

    private void initComponents() {
        lblIdExibicao = new JLabel("—");
        txtNome = new JTextField();
        txtTelefone = new JTextField();
        txtEmail = new JTextField();
        txtSenha = new JPasswordField();
        chkFuncionario = new JCheckBox("É funcionário?");

        JPanel painelCampos = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.anchor = GridBagConstraints.WEST;

        // ID
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        painelCampos.add(lblIdExibicao, gbc);

        // Nome
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("Nome:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        painelCampos.add(txtNome, gbc);

        // Telefone
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("Telefone:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        painelCampos.add(txtTelefone, gbc);

        // Email
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        painelCampos.add(txtEmail, gbc);

        // Senha
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("Senha:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        painelCampos.add(txtSenha, gbc);

        // Funcionário
        gbc.gridx = 1; gbc.gridy = 5; gbc.weightx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        painelCampos.add(chkFuncionario, gbc);

        JPanel painelDados = new JPanel(new BorderLayout());
        painelDados.setBackground(Color.WHITE);
        painelDados.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 210, 218), 1, true),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)));
        painelDados.add(painelCampos, BorderLayout.CENTER);

        // Botões
        btnNovo = new JButton("Novo");
        btnSalvar = new JButton("Salvar");
        btnLimpar = new JButton("Limpar");

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.setBackground(new Color(245, 248, 252));
        painelBotoes.add(btnNovo);
        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnLimpar);

        // Tabela
        modeloTabela = new DefaultTableModel(
                new Object[]{"ID", "Nome", "Telefone", "Email", "Funcionário"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        tabelaUsuarios = new JTable(modeloTabela);
        tabelaUsuarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelaUsuarios.setFillsViewportHeight(true);
        tabelaUsuarios.setRowHeight(24);
        tabelaUsuarios.setGridColor(new Color(216, 221, 227));
        tabelaUsuarios.setShowGrid(true);
        tabelaUsuarios.setSelectionBackground(new Color(86, 150, 227));
        tabelaUsuarios.setSelectionForeground(Color.WHITE);

        tabelaUsuarios.getTableHeader().setBackground(new Color(35, 69, 132));
        tabelaUsuarios.getTableHeader().setForeground(Color.WHITE);
        tabelaUsuarios.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        JScrollPane scrollTabela = new JScrollPane(tabelaUsuarios);
        scrollTabela.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(184, 190, 200)), "Usuários cadastrados"));

        // Título
        JLabel lblTitulo = new JLabel("Cadastro de Usuários", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(Color.WHITE);

        JPanel painelTitulo = new JPanel(new BorderLayout());
        painelTitulo.setBackground(new Color(12, 97, 180));
        painelTitulo.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        painelTitulo.add(lblTitulo, BorderLayout.CENTER);

        JPanel painelTopo = new JPanel(new BorderLayout(0, 12));
        painelTopo.setOpaque(false);
        painelTopo.add(painelTitulo, BorderLayout.NORTH);
        painelTopo.add(painelDados, BorderLayout.CENTER);

        setLayout(new BorderLayout(0, 0));
        add(painelTopo, BorderLayout.NORTH);
        add(scrollTabela, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        // Listeners
        btnNovo.addActionListener(e -> limparCampos());
        btnSalvar.addActionListener(e -> salvar());
        btnLimpar.addActionListener(e -> limparCampos());

        tabelaUsuarios.getSelectionModel().addListSelectionListener(this::aoSelecionarLinha);
    }

    private void aoSelecionarLinha(ListSelectionEvent e) {
        if (e.getValueIsAdjusting() || atualizandoTabela) return;
        int linha = tabelaUsuarios.getSelectedRow();
        if (linha < 0) return;
        lblIdExibicao.setText(String.valueOf(modeloTabela.getValueAt(linha, 0)));
        txtNome.setText(String.valueOf(modeloTabela.getValueAt(linha, 1)));
        txtTelefone.setText(String.valueOf(modeloTabela.getValueAt(linha, 2)));
        txtEmail.setText(String.valueOf(modeloTabela.getValueAt(linha, 3)));
        txtSenha.setText("");
        chkFuncionario.setSelected(Boolean.parseBoolean(String.valueOf(modeloTabela.getValueAt(linha, 4))));
    }

    private void salvar() {
        try {
            String idTexto = lblIdExibicao.getText().trim();
            if (idTexto.equals("—") || idTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Informe o ID do usuário.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Usuario u = new Usuario();
            u.setUsuarioID(Integer.parseInt(idTexto));
            u.setNomePessoa(txtNome.getText().trim());
            u.setTelefone(txtTelefone.getText().trim());
            u.setEmail(txtEmail.getText().trim());
            u.setSenha(new String(txtSenha.getPassword()).trim());
            u.setFuncionario(chkFuncionario.isSelected());

            usuarioDAO.inserir(u);
            JOptionPane.showMessageDialog(this, "Usuário salvo com sucesso!");
            carregarTabela();
            limparCampos();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar:\n" + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void carregarTabela() {
        atualizandoTabela = true;
        try {
            modeloTabela.setRowCount(0);
            List<Usuario> lista = usuarioDAO.listar();
            for (Usuario u : lista) {
                modeloTabela.addRow(new Object[]{
                        u.getUsuarioID(),
                        u.getNomePessoa(),
                        u.getTelefone(),
                        u.getEmail(),
                        u.getFuncionario()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao listar usuários:\n" + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        } finally {
            atualizandoTabela = false;
        }
    }

    private void limparCampos() {
        tabelaUsuarios.clearSelection();
        lblIdExibicao.setText("—");
        txtNome.setText("");
        txtTelefone.setText("");
        txtEmail.setText("");
        txtSenha.setText("");
        chkFuncionario.setSelected(false);
        txtNome.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UsuarioForm().setVisible(true));
    }
}