# RachaAí

Aplicação Java para organizar despesas compartilhadas, faturas e compras parceladas. O projeto está em desenvolvimento: atualmente inclui modelos de domínio, DAOs, regras para divisão de despesas e infraestrutura de conexão com PostgreSQL; a interface desktop e os fluxos completos da aplicação ainda não estão implementados.

## Tecnologias

- Java 21
- Maven
- PostgreSQL
- JUnit 5

O projeto prevê uma arquitetura MVC + DAO. JavaFX é uma tecnologia planejada, mas ainda não está configurada no Maven.

## Requisitos

- JDK 21 ou superior
- Maven instalado e disponível no `PATH`
- PostgreSQL, para testar uma conexão real com o banco

## Compilar e testar

O projeto Maven fica no diretório `racha-ai`. A partir da raiz do repositório:

```shell
cd racha-ai
mvn clean compile
mvn test
mvn clean package
```

Para executar um teste específico:

```shell
mvn -Dtest=AppTest test
mvn -Dtest=AppTest#applicationPrintsGreeting test
```

O ponto de entrada atual ainda é um placeholder de console, não uma aplicação desktop pronta. Depois de empacotar, ele pode ser executado com:

```shell
java -cp target/racha-ai-1.0-SNAPSHOT.jar com.rachaai.App
```

## Configuração do PostgreSQL

`ConexaoDB` lê as propriedades `host`, `porta`, `banco`, `usuario` e `senha` de `config.properties`, fora do repositório:

| Sistema | Caminho |
| --- | --- |
| Windows | `%APPDATA%\RachaAi\config.properties` |
| Linux com `XDG_CONFIG_HOME` definido | `$XDG_CONFIG_HOME/RachaAi/config.properties` |
| Linux sem `XDG_CONFIG_HOME` | `~/.config/RachaAi/config.properties` |

Na primeira chamada a `ConexaoDB.getConnection()`, o código cria o diretório e um arquivo de configuração com valores iniciais, caso ainda não existam. Preencha as propriedades com os dados do seu banco. O host, a porta, o banco e o usuário são obrigatórios; a senha é enviada ao driver JDBC e pode ficar vazia se a configuração do PostgreSQL permitir.

```properties
host=localhost
porta=5432
banco=nome_do_banco
usuario=seu_usuario
senha=sua_senha
```

Não versionar credenciais. A aplicação atualmente não chama `ConexaoDB` ao iniciar; a conexão é usada diretamente pelo código que invocar esse método. Sistemas além de Windows e Linux não são suportados pela detecção atual.

## Estrutura atual

- `racha-ai/src/main/java/com/rachaai/model/`: modelos `Pessoa`, `Fatura` e `Lancamento`.
- `racha-ai/src/main/java/com/rachaai/config/`: conexão PostgreSQL e exceção de configuração incompleta.
- `racha-ai/src/main/java/com/rachaai/dao/`: acesso a dados de pessoas e faturas.
- `racha-ai/src/main/java/com/rachaai/service/`: divisão de despesas.
- `racha-ai/src/test/java/com/rachaai/`: testes JUnit 5.

As camadas `view` e `controller` fazem parte da arquitetura planejada, mas ainda não existem no código. Quando implementadas, a view deve encaminhar eventos ao controller.

## Ajuda e contribuições

Para relatar um problema ou propor uma melhoria, abra uma [issue](https://github.com/mista-bit/RachaAi/issues). Consulte [`CONTRIBUTING.md`](CONTRIBUTING.md) antes de enviar mudanças, [`CHANGELOG.md`](CHANGELOG.md) para alterações recentes e [`LICENSE`](LICENSE) para os termos de licença do repositório.
