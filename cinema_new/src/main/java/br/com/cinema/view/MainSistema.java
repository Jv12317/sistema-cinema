package br.com.cinema.view;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class MainSistema {

    public static void main(String[] args) throws Exception {

        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/cinema",
                "root",
                "1234"
        );

        Scanner sc = new Scanner(System.in);

        FilmeView filmeView = new FilmeView();
        UsuarioViewDAO usuarioView = new UsuarioViewDAO(conn);
        ClienteView clienteView = new ClienteView(conn);

        int op;

        do {
            System.out.println("\n=== SISTEMA CINEMA ===");
            System.out.println("1 - Usuario");
            System.out.println("2 - Cliente");
            System.out.println("3 - Filme");
            System.out.println("0 - Sair");
            op = sc.nextInt();

            switch (op) {
                case 1:
                    usuarioView.menu();
                    break;
                case 2:
                    clienteView.menu();
                    break;
                case 3:
                    filmeView.menu();
                    break;
            }

        } while (op != 0);

        conn.close();
        sc.close();
    }
}