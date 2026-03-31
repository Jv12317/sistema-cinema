package br.com.cinema.dao;

import br.com.cinema.model.Sessao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SessaoDAO {

    private Connection conn;

    public SessaoDAO(Connection conn) {
        this.conn = conn;
    }

    public void inserir(Sessao s) throws SQLException {
        String sql = "INSERT INTO Sessao VALUES (?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setInt(1, s.getFkIdProgramacao());
        stmt.setTimestamp(2, new Timestamp(s.getDataHora().getTime()));
        stmt.setInt(3, s.getIngressosVendidos());

        stmt.execute();
        stmt.close();
    }

    public List<Sessao> listar() throws SQLException {
        List<Sessao> lista = new ArrayList<>();

        String sql = "SELECT * FROM Sessao";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Sessao s = new Sessao();
            s.setFkIdProgramacao(rs.getInt("FK_idProgramacao"));
            s.setDataHora(rs.getTimestamp("dataHora"));
            s.setIngressosVendidos(rs.getInt("ingressosVendidos"));

            lista.add(s);
        }

        rs.close();
        stmt.close();

        return lista;
    }
}