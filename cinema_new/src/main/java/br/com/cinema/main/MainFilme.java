package br.com.cinema.main;

import br.com.cinema.dao.FilmeDAO;
import br.com.cinema.model.Filme;
import java.sql.Connection;
import java.sql.DriverManager;

public class MainFilme {
    public static void main(String[] args) throws Exception {

        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/cinema", "root", "1234"
        );

        FilmeDAO dao = new FilmeDAO();

        Filme f = new Filme();
        f.setTitulo("Velozes e Furiosos");
        f.setSiteOficial("www.filme.com");
        f.setSinopse("Ação");

        dao.inserir(f);

        conn.close();
    }
}