package br.com.cinema.view;

import br.com.cinema.dao.ProgramacaoDAO;
import br.com.cinema.model.Programacao;

import java.sql.Connection;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class ProgramacaoView {

    private ProgramacaoDAO dao;
    private Scanner sc = new Scanner(System.in);

    public ProgramacaoView(Connection conn) {
        dao = new ProgramacaoDAO(conn);
    }

    public void menu() throws Exception {

        int op;

        do {
            System.out.println("\n=== PROGRAMACAO ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("0 - Voltar");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    Programacao p = new Programacao();

                    System.out.print("ID: ");
                    p.setIdProgramacao(sc.nextInt());

                    System.out.print("Filme ID: ");
                    p.setFkIdFilme(sc.nextInt());

                    System.out.print("Sala ID: ");
                    p.setFkIdSala(sc.nextInt());

                    p.setPeriodoExibicaoInicial(new Date());
                    p.setPeriodoExibicaoFinal(new Date());

                    dao.inserir(p);
                    System.out.println("Cadastrado!");
                    break;

                case 2:
                    List<Programacao> lista = dao.listar();
                    for (Programacao prog : lista) {
                        System.out.println(prog.getIdProgramacao());
                    }
                    break;
            }

        } while (op != 0);
    }
}