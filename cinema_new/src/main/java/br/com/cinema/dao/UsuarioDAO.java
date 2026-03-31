package br.com.cinema.dao;

import br.com.cinema.model.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    private Connection conn;

    public UsuarioDAO(Connection conn) {
        this.conn = conn;
    }

    public void inserir(Usuario u) throws SQLException {
        String sql = "INSERT INTO Usuario VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setInt(1, u.getUsuarioID());
        stmt.setString(2, u.getNomePessoa());
        stmt.setString(3, u.getTelefone());
        stmt.setString(4, u.getEmail());
        stmt.setString(5, u.getSenha());
        stmt.setBoolean(6, u.getFuncionario());

        stmt.execute();
        stmt.close();
    }

    public List<Usuario> listar() throws SQLException {
        List<Usuario> lista = new ArrayList<>();

        String sql = "SELECT * FROM Usuario";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Usuario u = new Usuario();

            u.setUsuarioID(rs.getInt("usuarioID"));
            u.setNomePessoa(rs.getString("nomePessoa"));
            u.setTelefone(rs.getString("telefone"));
            u.setEmail(rs.getString("email"));
            u.setSenha(rs.getString("senha"));
            u.setFuncionario(rs.getBoolean("Funcionario"));

            lista.add(u);
        }

        rs.close();
        stmt.close();

        return lista;
    }
}