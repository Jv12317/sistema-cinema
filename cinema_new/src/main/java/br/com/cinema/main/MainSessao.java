package br.com.cinema.main;

import br.com.cinema.dao.SessaoDAO;
import br.com.cinema.model.Sessao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Date;

public class MainSessao {
    public static void main(String[] args) throws Exception {

        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/cinema", "root", "1234"
        );

        SessaoDAO dao = new SessaoDAO(conn);

        Sessao s = new Sessao();
        s.setFkIdProgramacao(1);
        s.setDataHora(new Date());
        s.setIngressosVendidos(0);
        dao.inserir(s);

        conn.close();
    }
}