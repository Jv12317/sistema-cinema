package br.com.cinema.dao;

import br.com.cinema.model.PrecoIngresso;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PrecoIngressoDAO {

    private Connection conn;

    public PrecoIngressoDAO(Connection conn) {
        this.conn = conn;
    }

    public void inserir(PrecoIngresso p) throws SQLException {
        String sql = "INSERT INTO PrecoIngresso VALUES (?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setInt(1, p.getPrecoIngressoID());
        stmt.setString(2, p.getTipoIngresso());
        stmt.setDouble(3, p.getPrecoIngresso());

        stmt.execute();
        stmt.close();
    }

    public List<PrecoIngresso> listar() throws SQLException {
        List<PrecoIngresso> lista = new ArrayList<>();

        String sql = "SELECT * FROM PrecoIngresso";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            PrecoIngresso p = new PrecoIngresso();

            p.setPrecoIngressoID(rs.getInt("precoIngressoID"));
            p.setTipoIngresso(rs.getString("tipoIngresso"));
            p.setPrecoIngresso(rs.getDouble("precoIngresso"));

            lista.add(p);
        }

        rs.close();
        stmt.close();

        return lista;
    }
}