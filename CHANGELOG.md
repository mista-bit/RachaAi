# Changelog

Todas as alterações relevantes deste projeto serão documentadas neste arquivo.

## [Unreleased]

### Added

- Suporte a Windows e Linux para localizar e ler a configuração externa do PostgreSQL.
- Validação da configuração incompleta do banco com `ConfiguracaoIncompletaException`.
- Migração de `AppTest` para JUnit 5.

### Fixed

- Falha com mensagem clara quando `APPDATA` não está definida no Windows.
