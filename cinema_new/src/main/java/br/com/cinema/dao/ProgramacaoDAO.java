package br.com.cinema.dao;

import br.com.cinema.model.Programacao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProgramacaoDAO {

    private Connection conn;

    public ProgramacaoDAO(Connection conn) {
        this.conn = conn;
    }

    public void inserir(Programacao p) throws SQLException {
        String sql = "INSERT INTO Programacao VALUES (?, ?, ?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setInt(1, p.getIdProgramacao());
        stmt.setInt(2, p.getFkIdFilme());
        stmt.setInt(3, p.getFkIdSala());
        stmt.setDate(4, new Date(p.getPeriodoExibicaoInicial().getTime()));
        stmt.setDate(5, new Date(p.getPeriodoExibicaoFinal().getTime()));

        stmt.execute();
        stmt.close();
    }

    public List<Programacao> listar() throws SQLException {
        List<Programacao> lista = new ArrayList<>();

        String sql = "SELECT * FROM Programacao";
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Programacao p = new Programacao();

            p.setIdProgramacao(rs.getInt("idProgramacao"));
            p.setFkIdFilme(rs.getInt("FK_idFilme"));
            p.setFkIdSala(rs.getInt("FK_idSala"));
            p.setPeriodoExibicaoInicial(rs.getDate("periodoExibicaoInicial"));
            p.setPeriodoExibicaoFinal(rs.getDate("periodoExibicaoFinal"));

            lista.add(p);
        }

        rs.close();
        stmt.close();

        return lista;
    }
}