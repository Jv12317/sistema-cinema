package br.com.cinema.view;

import br.com.cinema.dao.PrecoIngressoDAO;
import br.com.cinema.model.PrecoIngresso;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

public class PrecoIngressoView {

    private PrecoIngressoDAO dao;
    private Scanner sc = new Scanner(System.in);

    public PrecoIngressoView(Connection conn) {
        dao = new PrecoIngressoDAO(conn);
    }

    public void menu() throws Exception {

        int op;

        do {
            System.out.println("\n=== PRECO INGRESSO ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("0 - Voltar");
            op = sc.nextInt();

            switch (op) {
                case 1:
                    PrecoIngresso p = new PrecoIngresso();

                    System.out.print("ID: ");
                    p.setPrecoIngressoID(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Tipo: ");
                    p.setTipoIngresso(sc.nextLine());

                    System.out.print("Preco: ");
                    p.setPrecoIngresso(sc.nextDouble());

                    dao.inserir(p);
                    System.out.println("Cadastrado!");
                    break;

                case 2:
                    List<PrecoIngresso> lista = dao.listar();
                    for (PrecoIngresso preco : lista) {
                        System.out.println(preco.getPrecoIngresso());
                    }
                    break;
            }

        } while (op != 0);
    }
}