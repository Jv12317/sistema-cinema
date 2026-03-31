package br.com.cinema.main;

import br.com.cinema.dao.ProgramacaoDAO;
import br.com.cinema.model.Programacao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Date;

public class MainProgramacao {
    public static void main(String[] args) throws Exception {

        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/cinema", "root", "1234"
        );

        ProgramacaoDAO dao = new ProgramacaoDAO(conn);

        Programacao p = new Programacao();
        p.setIdProgramacao(1);
        p.setFkIdFilme(1);
        p.setFkIdSala(1);
        p.setPeriodoExibicaoInicial(new Date());
        p.setPeriodoExibicaoFinal(new Date());

        dao.inserir(p);

        conn.close();
    }
}