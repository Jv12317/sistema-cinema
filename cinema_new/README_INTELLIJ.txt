PROJETO: CRUD básico em Java para a tabela Filme - IntelliJ IDEA

REQUISITOS
- IntelliJ IDEA
- JDK 17 (ou compatível)
- MySQL ou MariaDB
- Maven habilitado no IntelliJ

PASSO 1 - BANCO DE DADOS
- Execute o arquivo cinema.sql no seu banco.
- Verifique se o banco/schema foi criado corretamente.
- A tabela usada neste projeto é: Filme

PASSO 2 - ABRIR NO INTELLIJ
- Abra o IntelliJ IDEA
- Clique em Open
- Selecione a pasta do projeto: crud_filmes_intellij
- Aguarde o Maven baixar as dependências

PASSO 3 - CONFIGURAR CONEXÃO
- Abra o arquivo:
  src/main/java/br/com/cinema/util/Conexao.java
- Ajuste:
  URL
  USUARIO
  SENHA

PASSO 4 - EXECUTAR
- Abra a classe:
  br.com.cinema.main.Main
- Clique com o botão direito
- Run 'Main.main()'

FUNCIONALIDADES
- Inserir filme
- Listar filmes
- Buscar filme por ID
- Atualizar filme
- Excluir filme

OBSERVAÇÃO
- Projeto básico
- Java puro
- JDBC
- Menu no console com Scanner
