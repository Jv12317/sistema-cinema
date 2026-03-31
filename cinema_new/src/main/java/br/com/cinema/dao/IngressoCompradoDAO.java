package br.com.cinema.dao;

import br.com.cinema.model.IngressoComprado;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IngressoCompradoDAO {

    private Connection conn;

    public IngressoCompradoDAO(Connection conn) {
        this.conn = conn;
    }

    public void inserir(IngressoComprado ic) throws SQLException {
        String sql = "INSERT INTO IngressoComprado VALUES (?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setInt(1, ic.getFkIngressoID());
        stmt.setInt(2, ic.getFkPrecoIngressoID());
        stmt.setInt(3, ic.getQuantidade());

        stmt.execute();
        stmt.close();
    }

    public List<IngressoComprado> listar() throws SQLException {
        List<IngressoComprado> lista = new ArrayList<>();

        String sql = "SELECT * FROM IngressoComprado";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            IngressoComprado ic = new IngressoComprado();

            ic.setFkIngressoID(rs.getInt("FK_ingressoID"));
            ic.setFkPrecoIngressoID(rs.getInt("FK_precoIngressoID"));
            ic.setQuantidade(rs.getInt("quantidade"));

            lista.add(ic);
        }

        rs.close();
        stmt.close();

        return lista;
    }
}