package br.com.cinema.dao;

import br.com.cinema.model.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    private Connection conn;

    public ClienteDAO(Connection conn) {
        this.conn = conn;
    }

    public void inserir(Cliente c) throws SQLException {
        String sql = "INSERT INTO Cliente VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setInt(1, c.getClienteID());
        stmt.setInt(2, c.getFkUsuarioID());
        stmt.setInt(3, c.getFkCidadeID());
        stmt.setString(4, c.getEndereco());
        stmt.setTimestamp(5, new Timestamp(c.getDataNascimento().getTime()));
        stmt.setString(6, c.getCpf());
        stmt.setString(7, c.getCep());
        stmt.setString(8, c.getBairro());
        stmt.setString(9, c.getRg());
        stmt.setString(10, c.getSexo());

        stmt.execute();
        stmt.close();
    }

    public List<Cliente> listar() throws SQLException {
        List<Cliente> lista = new ArrayList<>();

        String sql = "SELECT * FROM Cliente";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Cliente c = new Cliente();

            c.setClienteID(rs.getInt("clienteID"));
            c.setFkUsuarioID(rs.getInt("FK_usuarioID"));
            c.setFkCidadeID(rs.getInt("FK_cidadeID"));
            c.setEndereco(rs.getString("endereco"));
            c.setDataNascimento(rs.getTimestamp("dataNascimento"));
            c.setCpf(rs.getString("CPF"));
            c.setCep(rs.getString("CEP"));
            c.setBairro(rs.getString("Bairro"));
            c.setRg(rs.getString("RG"));
            c.setSexo(rs.getString("sexo"));

            lista.add(c);
        }

        rs.close();
        stmt.close();

        return lista;
    }
}