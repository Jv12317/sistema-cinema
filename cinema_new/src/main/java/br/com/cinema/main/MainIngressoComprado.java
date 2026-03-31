package br.com.cinema.main;

import br.com.cinema.dao.IngressoCompradoDAO;
import br.com.cinema.model.IngressoComprado;
import java.sql.Connection;
import java.sql.DriverManager;

public class MainIngressoComprado {
    public static void main(String[] args) throws Exception {

        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/cinema", "root", "1234"
        );

        IngressoCompradoDAO dao = new IngressoCompradoDAO(conn);

        IngressoComprado ic = new IngressoComprado(1, 1, 2);
        dao.inserir(ic);

        conn.close();
    }
}