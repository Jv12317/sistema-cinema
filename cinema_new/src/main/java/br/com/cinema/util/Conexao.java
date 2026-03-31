package br.com.cinema.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Centraliza os parâmetros de conexão com o banco de dados MySQL via JDBC.
 * <p>
 * <b>Tecnologias:</b>
 * <ul>
 *   <li><b>JDBC</b> (Java Database Connectivity) — API padrão Java ({@link java.sql}) para acesso relacional;</li>
 *   <li><b>MySQL Connector/J</b> — driver JDBC incluído no projeto pelo Maven ({@code mysql-connector-j});</li>
 *   <li><b>URL JDBC</b> — string {@code jdbc:mysql://...} que indica host, porta, nome do banco e parâmetros (SSL, fuso horário).</li>
 * </ul>
 * <p>
 * <b>Papel no projeto:</b> um único método estático devolve uma {@link Connection} para o {@code FilmeDAO} abrir
 * consultas e comandos SQL.
 */
public class Conexao {

    /**
     * URL de conexão JDBC com o servidor MySQL.
     * Ajuste host/porta se o MySQL não estiver em {@code localhost:3306}.
     * {@code useSSL=false} e {@code serverTimezone} evitam avisos/erros comuns do driver 8.x.
     */
    private static final String URL = "jdbc:mysql://localhost:3306/cinema?useSSL=false&serverTimezone=America/Bahia";

    /** Nome de usuário do MySQL (ex.: root). */
    private static final String USUARIO = "root";

    /** Senha do usuário — deve coincidir com a configurada no servidor MySQL. */
    private static final String SENHA = "";

    /**
     * Abre uma nova conexão com o banco {@code cinema}.
     * <p>
     * <b>Tecnologia:</b> {@link DriverManager#getConnection(String, String, String)} carrega o driver JDBC
     * registrado (MySQL Connector) e negocia autenticação com o servidor.
     *
     * @return conexão JDBC ativa (fechar com try-with-resources nos DAOs)
     * @throws SQLException se o servidor estiver inacessível ou usuário/senha inválidos
     */
    public static Connection obterConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
