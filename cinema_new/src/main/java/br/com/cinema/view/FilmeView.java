package br.com.cinema.view;

import br.com.cinema.dao.FilmeDAO;
import br.com.cinema.model.Filme;

import java.util.List;
import java.util.Scanner;

public class FilmeView {

    private FilmeDAO dao;
    private Scanner sc = new Scanner(System.in);

    public FilmeView() {
        dao = new FilmeDAO();
    }

    public void menu() throws Exception {

        int op;

        do {
            System.out.println("\n=== FILMES ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("0 - Voltar");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                case 1:
                    Filme f = new Filme();

                    System.out.print("Titulo: ");
                    f.setTitulo(sc.nextLine());

                    System.out.print("Site: ");
                    f.setSiteOficial(sc.nextLine());

                    System.out.print("Sinopse: ");
                    f.setSinopse(sc.nextLine());

                    dao.inserir(f);
                    System.out.println("Cadastrado!");
                    break;

                case 2:
                    List<Filme> lista = dao.listarTodos();
                    for (Filme filme : lista) {
                        System.out.println(filme);
                    }
                    break;
            }

        } while (op != 0);
    }
}