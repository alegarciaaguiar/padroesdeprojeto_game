# 🌾 Guardião da Lavoura

Jogo de turnos em Java (console) feito para a avaliação **VA02 – Padrões de Projeto (GoF)**.

Você é um produtor rural e precisa proteger os 3 talhões da fazenda contra pragas: a **lagarta-do-cartucho**, uma **nuvem de gafanhotos** e, por fim, a temida **ferrugem-asiática**. A cada turno você escolhe como manejar a lavoura, administra seus insumos, lida com fungos e tempestades e pode reforçar sua ferramenta com produtos da cooperativa.

- **Saúde da lavoura** funciona como a vida do jogador
- **Insumos** são gastos nas aplicações de defensivo
- **Infestação** é a vida da praga: quando chega a zero, o talhão está salvo

---

## Padrões de projeto utilizados

| Padrão | Tipo | Onde está | Para que serve no jogo |
|---|---|---|---|
| **Builder** | Criacional | `builder/ProdutorBuilder` | Monta o produtor por etapas (nome, perfil, atributos, ferramenta) sem um construtor gigante. Tem perfis prontos: Agricultor Tradicional, Agrônomo, Técnico Agrícola e Piloto de Drone |
| **Factory Method** | Criacional | `factory/FabricaDePragas` e `FabricaLagarta`, `FabricaGafanhotos`, `FabricaFerrugem` | Cada fábrica implementa `criarPraga()`. O jogo pede a praga do talhão sem saber qual classe concreta está sendo criada |
| **Decorator** | Estrutural | `decorator/Ferramenta`, `FerramentaBasica`, `ReforcoFerramenta`, `ControleBiologico`, `Adjuvante` | Os reforços "envolvem" a ferramenta e somam eficácia. Podem ser combinados: *Enxada + Controle Biológico + Adjuvante* |
| **Facade** | Estrutural | `ui/PainelFazenda` | Toda leitura do teclado e impressão na tela passam por essa classe. O resto do código não usa `System.out` nem `Scanner` |
| **Strategy** | Comportamental | `strategy/EstrategiaManejo`, `ManejoMecanico`, `AplicacaoDefensivo`, `AdubacaoRecuperacao` | Cada tipo de manejo é uma estratégia trocada a cada turno, sem `switch` dentro do produtor |
| **State** | Comportamental | `state/EstadoLavoura`, `LavouraSaudavel`, `LavouraInfectada`, `LavouraSobTempestade` | A condição da lavoura muda o início do turno: o fungo tira saúde por 3 turnos e a tempestade faz perder a vez. O próprio estado faz a transição de volta para saudável |
| **Observer** | Comportamental | `observer/ObservadorSafra`, `SistemaConquistas`, `EventoSafra` | O produtor avisa os eventos da safra e o sistema de conquistas reage, liberando troféus durante o jogo |

---

## Estrutura

```text
src/br/com/alegarcia/lavoura/
├── Main.java          fluxo da safra (talhões e turnos)
├── builder/           Builder
├── factory/           Factory Method
├── decorator/         Decorator
├── strategy/          Strategy
├── state/             State
├── observer/          Observer
├── ui/                Facade
├── modelo/            Produtor e pragas
└── util/Sorteio.java  sorteios (aceita semente)
```

## Diagrama de classes

```mermaid
classDiagram
    Main --> ProdutorBuilder
    Main --> FabricaDePragas
    Main --> PainelFazenda
    ProdutorBuilder --> Produtor : construir()
    FabricaDePragas <|-- FabricaLagarta
    FabricaDePragas <|-- FabricaGafanhotos
    FabricaDePragas <|-- FabricaFerrugem
    FabricaDePragas ..> Praga : criarPraga()
    Praga <|-- LagartaDoCartucho
    Praga <|-- NuvemDeGafanhotos
    Praga <|-- FerrugemAsiatica
    Produtor o--> Ferramenta
    Ferramenta <|.. FerramentaBasica
    Ferramenta <|.. ReforcoFerramenta
    ReforcoFerramenta <|-- ControleBiologico
    ReforcoFerramenta <|-- Adjuvante
    ReforcoFerramenta o--> Ferramenta
    Produtor o--> EstrategiaManejo
    EstrategiaManejo <|.. ManejoMecanico
    EstrategiaManejo <|.. AplicacaoDefensivo
    EstrategiaManejo <|.. AdubacaoRecuperacao
    Produtor o--> EstadoLavoura
    EstadoLavoura <|.. LavouraSaudavel
    EstadoLavoura <|.. LavouraInfectada
    EstadoLavoura <|.. LavouraSobTempestade
    Produtor o--> ObservadorSafra
    ObservadorSafra <|.. SistemaConquistas
```

---

## Como executar

**IntelliJ:** abrir a pasta do projeto, marcar `src` como *Sources Root* e executar a classe `Main` (JDK 17+).

**Terminal:**
```bash
javac -d out $(find src -name "*.java")
java -cp out br.com.alegarcia.lavoura.Main
```

### Partida de exemplo
Com uma semente fixa os sorteios são sempre iguais. Esta partida passa por todos os padrões e termina com a colheita salva:

```bash
java -cp out br.com.alegarcia.lavoura.Main --seed 18
```

Entradas: qualquer nome → `1` (Agricultor Tradicional) → talhão 1: `2` `2` → reforço `1` → talhão 2: `2` `2` `1` → reforço `2` → talhão 3: `2` `2` `1` `1`.

Nela aparecem a lavoura infectada por fungo, a tempestade que faz perder o turno, a ferramenta *Enxada + Controle Biológico + Adjuvante* e 6 conquistas.
