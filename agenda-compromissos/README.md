# Agenda de Compromissos

Projeto em Java Swing com cadastro de contatos, locais e compromissos.

## Funcionalidades

- **Contatos:** nome, celular e e-mail.
- **Locais:** nome do local, endereço, nome, celular e e-mail do responsável.
- **Compromissos:** escolha do contato e do local, data, hora e observação.

Todos os cadastros permitem incluir, listar, alterar (clique na linha da tabela,
edite e salve) e excluir. Contato ou local usado em um compromisso não pode ser excluído.

## Requisitos

JDK 17 ou superior.

## Como executar

Na IDE (NetBeans, IntelliJ ou Eclipse): abra como projeto Maven e execute `br.com.agenda.Main`.

Pelo terminal (Linux, macOS ou Git Bash), na pasta do projeto:

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out br.com.agenda.Main
```

## Dados

São gravados em `dados/agenda.dat`, criado automaticamente na pasta de execução.

## Estrutura

```
src/main/java/br/com/agenda
├── Main.java
├── model   (Registro, Contato, Local, Compromisso)
├── dao     (Repositorio)
└── view    (telas Swing e validações)
```

## Exemplo de uso

1. Cadastre o contato **Paulo**.
2. Cadastre o local **Clube XV**.
3. Em Compromissos, selecione os dois, informe data e hora e a observação
   **Jogo de bola da patota**.
