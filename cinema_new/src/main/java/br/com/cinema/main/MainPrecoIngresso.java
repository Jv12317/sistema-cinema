package br.com.cinema.main;

import br.com.cinema.dao.PrecoIngressoDAO;
import br.com.cinema.model.PrecoIngresso;
import java.sql.Connection;
import java.sql.DriverManager;

public class MainPrecoIngresso {
    public static void main(String[] args) throws Exception {

        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/cinema", "root", "1234"
        );

        PrecoIngressoDAO dao = new PrecoIngressoDAO(conn);

        PrecoIngresso p = new PrecoIngresso(1, "I", 20.0);
        dao.inserir(p);

        conn.close();
    }
}