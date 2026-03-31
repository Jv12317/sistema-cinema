package br.com.cinema.main;

import br.com.cinema.dao.IngressoDAO;
import br.com.cinema.model.Ingresso;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Date;

public class MainIngresso {
    public static void main(String[] args) throws Exception {

        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/cinema", "root", "1234"
        );

        IngressoDAO dao = new IngressoDAO(conn);

        Ingresso i = new Ingresso(1, 1, 1, new Date(), 12345, "C");
        dao.inserir(i);

        conn.close();
    }
}