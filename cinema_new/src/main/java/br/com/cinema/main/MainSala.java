package br.com.cinema.main;

import br.com.cinema.dao.SalaDAO;
import br.com.cinema.model.Sala;
import java.sql.Connection;
import java.sql.DriverManager;

public class MainSala {
    public static void main(String[] args) throws Exception {

        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/cinema", "root", "1234"
        );

        SalaDAO dao = new SalaDAO(conn);

        Sala s = new Sala(1, "Sala 1", 100);
        dao.inserir(s);

        conn.close();
    }
}