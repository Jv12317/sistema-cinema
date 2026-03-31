package br.com.cinema.view;

import br.com.cinema.dao.SalaDAO;
import br.com.cinema.model.Sala;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

public class SalaView {

    private SalaDAO dao;
    private Scanner sc = new Scanner(System.in);

    public SalaView(Connection conn) {
        dao = new SalaDAO(conn);
    }

    public void menu() throws Exception {

        int op;

        do {
            System.out.println("\n=== SALA ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("0 - Voltar");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    Sala s = new Sala();

                    System.out.print("ID: ");
                    s.setIdSala(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Nome: ");
                    s.setNomeSala(sc.nextLine());

                    System.out.print("Capacidade: ");
                    s.setCapacidade(sc.nextInt());

                    dao.inserir(s);
                    System.out.println("Cadastrado!");
                    break;

                case 2:
                    List<Sala> lista = dao.listar();
                    for (Sala sala : lista) {
                        System.out.println(sala.getNomeSala());
                    }
                    break;
            }

        } while (op != 0);
    }
}