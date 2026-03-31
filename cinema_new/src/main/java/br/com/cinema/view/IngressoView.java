package br.com.cinema.view;

import br.com.cinema.dao.IngressoDAO;
import br.com.cinema.model.Ingresso;

import java.sql.Connection;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class IngressoView {

    private IngressoDAO dao;
    private Scanner sc = new Scanner(System.in);

    public IngressoView(Connection conn) {
        dao = new IngressoDAO(conn);
    }

    public void menu() throws Exception {

        int op;

        do {
            System.out.println("\n=== INGRESSO ===");
            System.out.println("1 - Comprar");
            System.out.println("2 - Listar");
            System.out.println("0 - Voltar");
            op = sc.nextInt();

            switch (op) {
                case 1:
                    Ingresso i = new Ingresso();

                    System.out.print("ID: ");
                    i.setIngressoID(sc.nextInt());

                    System.out.print("Cliente ID: ");
                    i.setFkClienteID(sc.nextInt());

                    System.out.print("Programacao ID: ");
                    i.setFkIdProgramacao(sc.nextInt());

                    i.setFkDataHoraSessao(new Date());
                    i.setNumeroProtocolo((int) (Math.random() * 10000));
                    i.setStatusIngresso("C");

                    dao.inserir(i);
                    System.out.println("Comprado!");
                    break;

                case 2:
                    List<Ingresso> lista = dao.listar();
                    for (Ingresso ing : lista) {
                        System.out.println(ing.getNumeroProtocolo());
                    }
                    break;
            }

        } while (op != 0);
    }
}