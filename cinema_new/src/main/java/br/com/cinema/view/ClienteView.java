package br.com.cinema.view;

import br.com.cinema.dao.ClienteDAO;
import br.com.cinema.model.Cliente;

import java.sql.Connection;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class ClienteView {

    private ClienteDAO dao;
    private Scanner sc = new Scanner(System.in);

    public ClienteView(Connection conn) {
        dao = new ClienteDAO(conn);
    }

    public void menu() throws Exception {

        int op;

        do {
            System.out.println("\n=== CLIENTE ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("0 - Voltar");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                case 1:
                    Cliente c = new Cliente();

                    System.out.print("ID: ");
                    c.setClienteID(sc.nextInt());

                    System.out.print("Usuario ID: ");
                    c.setFkUsuarioID(sc.nextInt());

                    System.out.print("Cidade ID: ");
                    c.setFkCidadeID(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Endereco: ");
                    c.setEndereco(sc.nextLine());

                    System.out.print("CPF: ");
                    c.setCpf(sc.nextLine());

                    c.setDataNascimento(new Date());

                    dao.inserir(c);
                    System.out.println("Cadastrado!");
                    break;

                case 2:
                    List<Cliente> lista = dao.listar();
                    for (Cliente c2 : lista) {
                        System.out.println(c2.getCpf());
                    }
                    break;
            }

        } while (op != 0);
    }
}