package br.com.cinema.view;

import br.com.cinema.dao.IngressoCompradoDAO;
import br.com.cinema.model.IngressoComprado;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

public class IngressoCompradoView {

    private IngressoCompradoDAO dao;
    private Scanner sc = new Scanner(System.in);

    public IngressoCompradoView(Connection conn) {
        dao = new IngressoCompradoDAO(conn);
    }

    public void menu() throws Exception {

        int op;

        do {
            System.out.println("\n=== INGRESSO COMPRADO ===");
            System.out.println("1 - Registrar");
            System.out.println("2 - Listar");
            System.out.println("0 - Voltar");
            op = sc.nextInt();

            switch (op) {
                case 1:
                    IngressoComprado ic = new IngressoComprado();

                    System.out.print("Ingresso ID: ");
                    ic.setFkIngressoID(sc.nextInt());

                    System.out.print("Preco ID: ");
                    ic.setFkPrecoIngressoID(sc.nextInt());

                    System.out.print("Quantidade: ");
                    ic.setQuantidade(sc.nextInt());

                    dao.inserir(ic);
                    System.out.println("Registrado!");
                    break;

                case 2:
                    List<IngressoComprado> lista = dao.listar();
                    for (IngressoComprado i : lista) {
                        System.out.println(i.getQuantidade());
                    }
                    break;
            }

        } while (op != 0);
    }
}