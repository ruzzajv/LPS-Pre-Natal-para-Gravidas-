# Sistema de Pré-Natal para Gestantes

Projeto acadêmico desenvolvido em Java para apoiar o atendimento pré-natal de gestantes. A aplicação utiliza interface gráfica em Swing, Maven, JPA/EclipseLink e banco de dados MySQL.

> Observação existente no projeto:
>
> Trocar a senha para entrar no banco de dados no `persistence.xml` de acordo com a máquina (emiliano: `12345`; ruza: senha do seu PC).

## Funcionalidades

O sistema reúne telas e recursos voltados a diferentes perfis de usuários:

- Autenticação e controle de usuários;
- Cadastro de gestantes, médicos, atendentes e gerentes;
- Agendamento de consultas;
- Registro de consultas, exames e prontuários;
- Cadastro e consulta de informações da comunidade;
- Mural de informações;
- Registro de pagamentos em dinheiro, PIX, débito e crédito;
- Emissão de extratos.

## Tecnologias

- Java 8;
- Apache Maven;
- Java Swing;
- JPA / EclipseLink;
- MySQL;
- NetBeans IDE.

## Estrutura do projeto

```text
mavenproject1/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   ├── Main.java
        │   ├── controller/
        │   ├── dao/
        │   ├── entidades/
        │   ├── validacao/
        │   └── views/
        └── resources/
            ├── META-INF/persistence.xml
            └── imagens/
```

- `controller`: regras e coordenação das operações;
- `dao`: acesso e persistência dos dados;
- `entidades`: classes mapeadas pelo JPA;
- `views`: telas desenvolvidas com Swing;
- `validacao`: validações da aplicação;
- `resources`: configuração do JPA e imagens.

## Pré-requisitos

- JDK 8 ou versão compatível;
- Apache Maven;
- MySQL Server;
- NetBeans ou outra IDE Java compatível com Maven.

## Configuração do banco de dados

O projeto utiliza a unidade de persistência `com.mycompany_mavenproject1_jar_1.0-SNAPSHOTPU`, configurada em:

```text
mavenproject1/src/main/resources/META-INF/persistence.xml
```

Por padrão, a configuração aponta para:

- Host: `localhost`;
- Porta: `3306`;
- Banco: `pre_natal`;
- Usuário: `root`;
- Senha: definida no arquivo `persistence.xml`.

Certifique-se de que o MySQL está ativo e ajuste a URL, usuário e senha conforme o ambiente local. O EclipseLink está configurado com `create-or-extend-tables`, podendo criar ou atualizar as tabelas durante a inicialização.

> Não envie credenciais reais do banco em futuros commits públicos. Considere utilizar variáveis de ambiente ou um arquivo de configuração local protegido.

## Como executar

### Pelo NetBeans

1. Abra o NetBeans.
2. Selecione **File > Open Project**.
3. Escolha a pasta `mavenproject1`.
4. Ajuste o `persistence.xml` com as configurações do MySQL.
5. Execute o projeto pela IDE.

### Pelo terminal com Maven

Na raiz do projeto Maven:

```bash
cd mavenproject1
mvn clean compile
mvn exec:java -Dexec.mainClass=principal.Main
```

Caso o Maven não esteja configurado com o plugin `exec-maven-plugin`, o projeto também pode ser executado pela IDE após a compilação.

## Documentação disponível

O repositório contém artefatos de modelagem e documentos do projeto:

- Documento de requisitos / Product Backlog;
- Sprint Backlog;
- Diagramas de casos de uso;
- Diagrama de classes;
- Diagrama MER;
- Diagramas de sequência;
- Arquivos fonte dos diagramas em formato `.mdj`, `.svg`, `.png` e `.jpeg`.

## Autores

Projeto desenvolvido pelos participantes do repositório.
