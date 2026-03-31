package br.com.cinema.view;

import br.com.cinema.dao.SessaoDAO;
import br.com.cinema.model.Sessao;

import java.sql.Connection;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class SessaoView {

    private SessaoDAO dao;
    private Scanner sc = new Scanner(System.in);

    public SessaoView(Connection conn) {
        dao = new SessaoDAO(conn);
    }

    public void menu() throws Exception {

        int op;

        do {
            System.out.println("\n=== SESSAO ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("0 - Voltar");
            op = sc.nextInt();

            switch (op) {
                case 1:
                    Sessao s = new Sessao();

                    System.out.print("Programacao ID: ");
                    s.setFkIdProgramacao(sc.nextInt());

                    s.setDataHora(new Date());
                    s.setIngressosVendidos(0);

                    dao.inserir(s);
                    System.out.println("Cadastrado!");
                    break;

                case 2:
                    List<Sessao> lista = dao.listar();
                    for (Sessao sessao : lista) {
                        System.out.println(sessao.getFkIdProgramacao());
                    }
                    break;
            }

        } while (op != 0);
    }
}