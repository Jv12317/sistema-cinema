package br.com.cinema.view;

import br.com.cinema.dao.ClienteDAO;
import br.com.cinema.model.Cliente;
import br.com.cinema.util.Conexao;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class ClienteForm extends JFrame {

    private JLabel lblIdExibicao;
    private JTextField txtFkUsuarioID;
    private JTextField txtFkCidadeID;
    private JTextField txtEndereco;
    private JTextField txtDataNascimento;
    private JTextField txtCpf;
    private JTextField txtCep;
    private JTextField txtBairro;
    private JTextField txtRg;
    private JTextField txtSexo;

    private JButton btnNovo;
    private JButton btnSalvar;
    private JButton btnLimpar;

    private JTable tabelaClientes;
    private DefaultTableModel modeloTabela;

    private ClienteDAO clienteDAO;
    private boolean atualizandoTabela;

    private static final SimpleDateFormat SDF = new SimpleDateFormat("dd/MM/yyyy");

    public ClienteForm() {
        try {
            Connection conn = Conexao.obterConexao();
            clienteDAO = new ClienteDAO(conn);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao conectar ao banco:\n" + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        setTitle("Cadastro de Clientes");
        setMinimumSize(new Dimension(800, 600));
        setSize(950, 680);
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
        txtFkUsuarioID = new JTextField();
        txtFkCidadeID = new JTextField();
        txtEndereco = new JTextField();
        txtDataNascimento = new JTextField();
        txtDataNascimento.setToolTipText("Formato: dd/MM/yyyy");
        txtCpf = new JTextField();
        txtCep = new JTextField();
        txtBairro = new JTextField();
        txtRg = new JTextField();
        txtSexo = new JTextField();
        txtSexo.setToolTipText("M ou F");

        JPanel painelCampos = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.anchor = GridBagConstraints.WEST;

        String[] labels = {"ID:", "ID Usuário:", "ID Cidade:", "Endereço:", "Data Nasc. (dd/MM/yyyy):", "CPF:", "CEP:", "Bairro:", "RG:", "Sexo (M/F):"};
        JComponent[] campos = {lblIdExibicao, txtFkUsuarioID, txtFkCidadeID, txtEndereco, txtDataNascimento, txtCpf, txtCep, txtBairro, txtRg, txtSexo};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
            painelCampos.add(new JLabel(labels[i]), gbc);
            gbc.gridx = 1; gbc.weightx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
            painelCampos.add(campos[i], gbc);
        }

        JPanel painelDados = new JPanel(new BorderLayout());
        painelDados.setBackground(Color.WHITE);
        painelDados.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 210, 218), 1, true),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)));
        painelDados.add(painelCampos, BorderLayout.CENTER);

        btnNovo = new JButton("Novo");
        btnSalvar = new JButton("Salvar");
        btnLimpar = new JButton("Limpar");

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.setBackground(new Color(245, 248, 252));
        painelBotoes.add(btnNovo);
        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnLimpar);

        modeloTabela = new DefaultTableModel(
                new Object[]{"ID", "ID Usuário", "ID Cidade", "Endereço", "CPF", "Sexo"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        tabelaClientes = new JTable(modeloTabela);
        tabelaClientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelaClientes.setFillsViewportHeight(true);
        tabelaClientes.setRowHeight(24);
        tabelaClientes.setGridColor(new Color(216, 221, 227));
        tabelaClientes.setShowGrid(true);
        tabelaClientes.setSelectionBackground(new Color(86, 150, 227));
        tabelaClientes.setSelectionForeground(Color.WHITE);

        tabelaClientes.getTableHeader().setBackground(new Color(35, 69, 132));
        tabelaClientes.getTableHeader().setForeground(Color.WHITE);
        tabelaClientes.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        JScrollPane scrollTabela = new JScrollPane(tabelaClientes);
        scrollTabela.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(184, 190, 200)), "Clientes cadastrados"));

        JLabel lblTitulo = new JLabel("Cadastro de Clientes", SwingConstants.CENTER);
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

        btnNovo.addActionListener(e -> limparCampos());
        btnSalvar.addActionListener(e -> salvar());
        btnLimpar.addActionListener(e -> limparCampos());

        tabelaClientes.getSelectionModel().addListSelectionListener(this::aoSelecionarLinha);
    }

    private void aoSelecionarLinha(ListSelectionEvent e) {
        if (e.getValueIsAdjusting() || atualizandoTabela) return;
        int linha = tabelaClientes.getSelectedRow();
        if (linha < 0) return;
        lblIdExibicao.setText(String.valueOf(modeloTabela.getValueAt(linha, 0)));
        txtFkUsuarioID.setText(String.valueOf(modeloTabela.getValueAt(linha, 1)));
        txtFkCidadeID.setText(String.valueOf(modeloTabela.getValueAt(linha, 2)));
        txtEndereco.setText(String.valueOf(modeloTabela.getValueAt(linha, 3)));
        txtCpf.setText(String.valueOf(modeloTabela.getValueAt(linha, 4)));
        txtSexo.setText(String.valueOf(modeloTabela.getValueAt(linha, 5)));
    }

    private void salvar() {
        try {
            String idTexto = lblIdExibicao.getText().trim();
            if (idTexto.equals("—") || idTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Informe o ID do cliente.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Date dataNasc = SDF.parse(txtDataNascimento.getText().trim());

            Cliente c = new Cliente();
            c.setClienteID(Integer.parseInt(idTexto));
            c.setFkUsuarioID(Integer.parseInt(txtFkUsuarioID.getText().trim()));
            c.setFkCidadeID(Integer.parseInt(txtFkCidadeID.getText().trim()));
            c.setEndereco(txtEndereco.getText().trim());
            c.setDataNascimento(dataNasc);
            c.setCpf(txtCpf.getText().trim());
            c.setCep(txtCep.getText().trim());
            c.setBairro(txtBairro.getText().trim());
            c.setRg(txtRg.getText().trim());
            c.setSexo(txtSexo.getText().trim());

            clienteDAO.inserir(c);
            JOptionPane.showMessageDialog(this, "Cliente salvo com sucesso!");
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
            List<Cliente> lista = clienteDAO.listar();
            for (Cliente c : lista) {
                modeloTabela.addRow(new Object[]{
                        c.getClienteID(),
                        c.getFkUsuarioID(),
                        c.getFkCidadeID(),
                        c.getEndereco(),
                        c.getCpf(),
                        c.getSexo()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao listar clientes:\n" + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        } finally {
            atualizandoTabela = false;
        }
    }

    private void limparCampos() {
        tabelaClientes.clearSelection();
        lblIdExibicao.setText("—");
        txtFkUsuarioID.setText("");
        txtFkCidadeID.setText("");
        txtEndereco.setText("");
        txtDataNascimento.setText("");
        txtCpf.setText("");
        txtCep.setText("");
        txtBairro.setText("");
        txtRg.setText("");
        txtSexo.setText("");
        txtFkUsuarioID.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ClienteForm().setVisible(true));
    }
}