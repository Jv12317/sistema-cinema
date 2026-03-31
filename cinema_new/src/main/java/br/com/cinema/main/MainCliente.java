package br.com.cinema.main;

import br.com.cinema.dao.ClienteDAO;
import br.com.cinema.model.Cliente;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Date;

public class MainCliente {
    public static void main(String[] args) throws Exception {

        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/cinema", "root", "1234"
        );

        ClienteDAO dao = new ClienteDAO(conn);

        Cliente c = new Cliente();
        c.setClienteID(1);
        c.setFkUsuarioID(1);
        c.setFkCidadeID(1);
        c.setEndereco("Rua A");
        c.setDataNascimento(new Date());
        c.setCpf("12345678900");
        c.setCep("42800000");
        c.setBairro("Centro");
        c.setRg("1234567");
        c.setSexo("M");

        dao.inserir(c);

        conn.close();
    }
}