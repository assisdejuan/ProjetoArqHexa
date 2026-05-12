# Clinica Veterinaria - Arquitetura Hexagonal

Sistema de gerenciamento de consultas para clinica veterinaria, implementado em Java puro com Arquitetura Hexagonal (Ports and Adapters).

## Compilacao e Execucao

**Requisito:** Java 11 ou superior.

### Windows (Prompt de Comando)

```cmd
mkdir out
for /r src %f in (*.java) do @echo %f >> fontes.txt
javac -encoding UTF-8 -d out @fontes.txt
del fontes.txt
java -cp out Main
```

### Linux / macOS

```bash
mkdir -p out
find src -name "*.java" > fontes.txt
javac -encoding UTF-8 -d out @fontes.txt
java -cp out Main
```

## Estrutura de Pacotes

```
src/
├── dominio/
│   ├── enumeracao/        SituacaoConsulta, SituacaoVeterinario, TipoConsulta
│   ├── excecao/           AnimalNaoEncontradoException, VeterinarioIndisponivelException
│   ├── modelo/            Animal, Consulta, Veterinario
│   ├── porta/
│   │   ├── entrada/       PortaAgendaConsulta
│   │   └── saida/         PortaNotificacaoTutor, PortaRepositorioAnimal,
│   │                      PortaRepositorioConsulta, PortaRepositorioVeterinario
│   └── servico/           ServicoAgendaConsulta
├── infraestrutura/
│   └── adaptador/
│       ├── notificacao/   NotificacaoConsole, NotificacaoCsv
│       └── persistencia/  RepositorioAnimalEmMemoria, RepositorioConsultaEmMemoria,
│                          RepositorioVeterinarioEmMemoria
└── Main.java
```

## Decisoes Arquiteturais

O dominio nao importa nenhuma classe de infraestrutura. As entidades sao POJOs sem anotacoes de framework e contem as proprias regras de negocio (transicoes de estado, validacoes de construtor). O `ServicoAgendaConsulta` orquestra os casos de uso dependendo exclusivamente de interfaces de porta, recebidas por injecao no construtor — nenhuma classe concreta de infraestrutura e referenciada no pacote `dominio`.

A troca de adaptador de notificacao e demonstrada no `Main.java`: os repositorios sao compartilhados entre dois servicos configurados com adaptadores distintos (`NotificacaoConsole` e `NotificacaoCsv`), mostrando que o servico de dominio nao precisa ser alterado para mudar o canal de notificacao.

## Portas e Adaptadores

| Porta (interface) | Adaptador | Responsabilidade |
|---|---|---|
| `PortaRepositorioAnimal` | `RepositorioAnimalEmMemoria` | Persistir e recuperar animais |
| `PortaRepositorioVeterinario` | `RepositorioVeterinarioEmMemoria` | Persistir e recuperar veterinarios |
| `PortaRepositorioConsulta` | `RepositorioConsultaEmMemoria` | Persistir e buscar consultas |
| `PortaNotificacaoTutor` | `NotificacaoConsole` | Exibir notificacoes no terminal |
| `PortaNotificacaoTutor` | `NotificacaoCsv` | Registrar notificacoes em arquivo CSV |
| `PortaAgendaConsulta` | `ServicoAgendaConsulta` | Expor casos de uso ao exterior |
