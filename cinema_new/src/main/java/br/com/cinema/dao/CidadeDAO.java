package br.com.cinema.dao;

import br.com.cinema.model.Cidade;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CidadeDAO {

    private Connection conn;

    public CidadeDAO(Connection conn) {
        this.conn = conn;
    }

    public void inserir(Cidade c) throws SQLException {
        String sql = "INSERT INTO Cidade VALUES (?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setInt(1, c.getCidadeID());
        stmt.setString(2, c.getNomeCidade());
        stmt.setString(3, c.getEstado());

        stmt.execute();
        stmt.close();
    }

    public List<Cidade> listar() throws SQLException {
        List<Cidade> lista = new ArrayList<>();

        String sql = "SELECT * FROM Cidade";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Cidade c = new Cidade();

            c.setCidadeID(rs.getInt("cidadeID"));
            c.setNomeCidade(rs.getString("nomeCidade"));
            c.setEstado(rs.getString("Estado"));

            lista.add(c);
        }

        rs.close();
        stmt.close();

        return lista;
    }
}