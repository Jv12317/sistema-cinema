package br.com.cinema.dao;

import br.com.cinema.model.Sala;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SalaDAO {

    private Connection conn;

    public SalaDAO(Connection conn) {
        this.conn = conn;
    }

    public void inserir(Sala s) throws SQLException {
        String sql = "INSERT INTO Sala VALUES (?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setInt(1, s.getIdSala());
        stmt.setString(2, s.getNomeSala());
        stmt.setInt(3, s.getCapacidade());

        stmt.execute();
        stmt.close();
    }

    public List<Sala> listar() throws SQLException {
        List<Sala> lista = new ArrayList<>();

        String sql = "SELECT * FROM Sala";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Sala s = new Sala();

            s.setIdSala(rs.getInt("idSala"));
            s.setNomeSala(rs.getString("nomeSala"));
            s.setCapacidade(rs.getInt("capacidade"));

            lista.add(s);
        }

        rs.close();
        stmt.close();

        return lista;
    }
}