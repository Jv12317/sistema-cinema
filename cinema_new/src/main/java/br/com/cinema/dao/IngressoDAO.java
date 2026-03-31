package br.com.cinema.dao;

import br.com.cinema.model.Ingresso;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IngressoDAO {

    private Connection conn;

    public IngressoDAO(Connection conn) {
        this.conn = conn;
    }

    public void inserir(Ingresso i) throws SQLException {
        String sql = "INSERT INTO Ingresso VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setInt(1, i.getIngressoID());
        stmt.setInt(2, i.getFkClienteID());
        stmt.setInt(3, i.getFkIdProgramacao());
        stmt.setTimestamp(4, new Timestamp(i.getFkDataHoraSessao().getTime()));
        stmt.setInt(5, i.getNumeroProtocolo());
        stmt.setString(6, i.getStatusIngresso());

        stmt.execute();
        stmt.close();
    }

    public List<Ingresso> listar() throws SQLException {
        List<Ingresso> lista = new ArrayList<>();

        String sql = "SELECT * FROM Ingresso";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Ingresso i = new Ingresso();

            i.setIngressoID(rs.getInt("ingressoID"));
            i.setFkClienteID(rs.getInt("FK_clienteID"));
            i.setFkIdProgramacao(rs.getInt("FK_idProgramacao"));
            i.setFkDataHoraSessao(rs.getTimestamp("FK_dataHoraSessao"));
            i.setNumeroProtocolo(rs.getInt("numeroProtocolo"));
            i.setStatusIngresso(rs.getString("statusIngresso"));

            lista.add(i);
        }

        rs.close();
        stmt.close();

        return lista;
    }
}