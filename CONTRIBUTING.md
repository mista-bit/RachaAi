# Contribuindo

RachaAí está em desenvolvimento. Antes de começar uma mudança maior, abra uma issue para alinhar o escopo e as regras de negócio, especialmente cálculos, arredondamento e divisão de despesas.

## Preparar o ambiente

É necessário ter JDK 21 ou superior e Maven. O projeto Maven fica em `racha-ai/`:

```shell
cd racha-ai
mvn clean verify
```

Para executar um teste específico:

```shell
mvn -Dtest=AppTest test
mvn -Dtest=AppTest#testApp test
```

## Implementar mudanças

- Crie uma branch a partir de `main`, com uma única tarefa por branch. Use nomes como `feat/descricao-curta`, `fix/descricao-curta` ou `docs/descricao-curta`.
- Mantenha cada commit em uma mudança lógica e use Conventional Commits em português, por exemplo `fix(config): validar caminho de configuração`.
- Use JUnit 5 (`org.junit.jupiter.api`) para testes. Testes não devem depender de banco de produção ou de dados pessoais.
- Nomes e termos do domínio ficam em português. Use `LocalDate` para datas.
- Siga a separação MVC + DAO planejada: models sem acesso a banco/UI, SQL em DAOs e regras de negócio fora das views. JavaFX, DAOs, controllers e views ainda não estão implementados.
- Para JDBC, use `PreparedStatement` com parâmetros e `try-with-resources`; nunca concatene valores de entrada em SQL.
- Não inclua credenciais, `config.properties`, dumps com dados reais ou arquivos gerados pela IDE/build. A configuração externa do banco contém credenciais em texto simples; mantenha-a fora do repositório.
- Fixe versões de novas dependências e justifique sua necessidade e licença.

## Pull requests

Abra um pull request direcionado a `main`. Descreva o que mudou, como validar e qualquer impacto ou risco. Atualize `CHANGELOG.md` sob `## [Unreleased]` quando a mudança merecer registro; caso contrário, explique no PR por que não se aplica.

Não faça merge sem revisão humana.
