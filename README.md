# Sistema de Controle de Acesso

Sistema de controle de acesso desenvolvido em Java como projeto de estudo,
aplicando conceitos fundamentais de orientação a objetos com persistência
em banco de dados MySQL via JDBC.

## Tecnologias utilizadas

- Java 17+
- MySQL 8+
- JDBC
- IntelliJ IDEA

## Conceitos aplicados

- Herança e polimorfismo
- Classes abstratas
- Exceções customizadas
- Collections (List)
- Enum
- LocalDate e LocalTime
- JDBC com PreparedStatement
- DAO (Data Acess Object)

## Funcionalidades

- Cadastro de usuários por tipo: Funcionário, Gerente e Administrador
- Cada tipo de usuário possui permissões distintas definidas por polimorfismo
- Login e logout com registro automático de horário de entrada e saída
- Controle de acesso às funcionalidades com base no cargo do usuário
- Listagem de usuários cadastrados e acessos ao sistema
- Busca e remoção de usuários
- Validações com exceções customizadas para cada situação de erro
- Persistencia de dados em Banco MySQL

## Como rodar

- Execute os scripts da pasta `sql/` no seu MySQL na ordem: Usuarios, Acessos

