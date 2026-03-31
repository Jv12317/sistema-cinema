package br.com.cinema.main;

import br.com.cinema.dao.CidadeDAO;
import br.com.cinema.model.Cidade;
import java.sql.Connection;
import java.sql.DriverManager;

public class MainCidade {
    public static void main(String[] args) throws Exception {

        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/cinema", "root", "1234"
        );

        CidadeDAO dao = new CidadeDAO(conn);

        Cidade c = new Cidade(1, "Camacari", "BA");
        dao.inserir(c);

        conn.close();
    }
}