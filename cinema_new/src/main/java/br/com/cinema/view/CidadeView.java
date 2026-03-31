package br.com.cinema.view;

import br.com.cinema.dao.CidadeDAO;
import br.com.cinema.model.Cidade;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

public class CidadeView {

    private CidadeDAO dao;
    private Scanner sc = new Scanner(System.in);

    public CidadeView(Connection conn) {
        dao = new CidadeDAO(conn);
    }

    public void menu() throws Exception {

        int op;

        do {
            System.out.println("\n=== CIDADE ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("0 - Voltar");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    Cidade c = new Cidade();

                    System.out.print("ID: ");
                    c.setCidadeID(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Nome: ");
                    c.setNomeCidade(sc.nextLine());

                    System.out.print("Estado: ");
                    c.setEstado(sc.nextLine());

                    dao.inserir(c);
                    System.out.println("Cadastrado!");
                    break;

                case 2:
                    List<Cidade> lista = dao.listar();
                    for (Cidade cidade : lista) {
                        System.out.println(cidade.getNomeCidade());
                    }
                    break;
            }

        } while (op != 0);
    }
}