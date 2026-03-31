package br.com.cinema.dao;

import br.com.cinema.model.TaxaServico;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaxaServicoDAO {

    private Connection conn;

    public TaxaServicoDAO(Connection conn) {
        this.conn = conn;
    }

    public void inserir(TaxaServico t) throws SQLException {
        String sql = "INSERT INTO TaxaServico VALUES (?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setInt(1, t.getTaxaServicoID());
        stmt.setDouble(2, t.getValorTaxa());

        stmt.execute();
        stmt.close();
    }

    public List<TaxaServico> listar() throws SQLException {
        List<TaxaServico> lista = new ArrayList<>();

        String sql = "SELECT * FROM TaxaServico";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            TaxaServico t = new TaxaServico();

            t.setTaxaServicoID(rs.getInt("taxaServicoID"));
            t.setValorTaxa(rs.getDouble("valorTaxa"));

            lista.add(t);
        }

        rs.close();
        stmt.close();

        return lista;
    }
}