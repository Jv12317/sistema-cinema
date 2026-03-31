package br.com.cinema.main;

import br.com.cinema.dao.UsuarioDAO;
import br.com.cinema.model.Usuario;
import java.sql.Connection;
import java.sql.DriverManager;

public class MainUsuario {
    public static void main(String[] args) throws Exception {

        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/cinema", "root", "1234"
        );

        UsuarioDAO dao = new UsuarioDAO(conn);

        Usuario u = new Usuario(1, "Eduardo", "71999999999", "edu@email.com", "123", false);
        dao.inserir(u);

        conn.close();
    }
}