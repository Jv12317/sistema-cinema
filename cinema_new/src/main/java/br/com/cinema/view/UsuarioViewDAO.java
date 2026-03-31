package br.com.cinema.view;

import br.com.cinema.dao.UsuarioDAO;
import br.com.cinema.model.Usuario;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

public class UsuarioViewDAO {

    private UsuarioDAO dao;
    private Scanner sc = new Scanner(System.in);

    public UsuarioViewDAO(Connection conn) {
        dao = new UsuarioDAO(conn);
    }

    public void menu() throws Exception {

        int op;

        do {
            System.out.println("\n=== USUARIO ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("0 - Voltar");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                case 1:
                    Usuario u = new Usuario();

                    System.out.print("ID: ");
                    u.setUsuarioID(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Nome: ");
                    u.setNomePessoa(sc.nextLine());

                    System.out.print("Email: ");
                    u.setEmail(sc.nextLine());

                    System.out.print("Senha: ");
                    u.setSenha(sc.nextLine());

                    u.setFuncionario(false);

                    dao.inserir(u);
                    System.out.println("Cadastrado!");
                    break;

                case 2:
                    List<Usuario> lista = dao.listar();
                    for (Usuario u2 : lista) {
                        System.out.println(u2.getNomePessoa());
                    }
                    break;
            }

        } while (op != 0);
    }
}