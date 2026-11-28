# RoundPlay — Gerenciador de Turnos

Projeto acadêmico de Estrutura de Dados I desenvolvido em Java com interface gráfica Swing.

## Objetivo

O RoundPlay organiza a distribuição rotativa de turnos entre participantes de uma partida. Cada jogador é um nó de uma lista simplesmente encadeada circular. O último jogador aponta para o primeiro, permitindo que a sequência continue sem reiniciar manualmente a lista.

O recurso distribuído pelo sistema é o direito de realizar a próxima jogada.

## Tecnologias

- Java 17 ou superior
- Java Swing
- IntelliJ IDEA (recomendado) ou outra IDE Java
- Git/GitHub para versionamento

Não é necessária biblioteca externa nem banco de dados.

## Estrutura de pastas

```text
RoundPlay/
├── src/
│   ├── modelo/
│   │   └── Jogador.java
│   ├── estrutura/
│   │   └── ListaCircular.java
│   ├── controle/
│   │   └── Partida.java
│   ├── interfacegrafica/
│   │   └── TelaPrincipal.java
│   └── Main.java
├── docs/
│   ├── requisitos.md
│   └── manual.md
└── README.md
```

## Como executar pela IDE

1. Instale o JDK 17 ou superior.
2. Extraia a pasta do projeto.
3. Abra a pasta `RoundPlay` no IntelliJ IDEA.
4. Marque `src` como Sources Root, caso a IDE não faça isso automaticamente.
5. Abra `src/Main.java`.
6. Execute o método `main`.

## Como executar pelo terminal

Na pasta raiz do projeto:

### Linux

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out Main
```

### Windows PowerShell

```powershell
New-Item -ItemType Directory -Force out
$arquivos = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $arquivos
java -cp out Main
```

## Funcionalidades

- Inserir jogadores no final da lista.
- Impedir nomes vazios e nomes duplicados.
- Remover jogador selecionado.
- Iniciar e encerrar uma partida.
- Avançar para o próximo jogador.
- Voltar automaticamente ao primeiro após o último.
- Visualizar a ordem dos participantes.
- Visualizar o jogador atual.
- Consultar o percurso completo do ciclo no histórico.
- Verificar a integridade circular da estrutura.

## Estrutura de dados

A classe `ListaCircular` implementa manualmente os nós e as referências. Não utiliza `ArrayList`, `LinkedList` ou outra coleção como estrutura principal.

Cada objeto `Jogador` contém uma referência `proximo`. A lista mantém referências para `inicio`, `fim` e `atual`, além de um contador `quantidade`.

Invariante principal:

```java
fim.getProximo() == inicio
```

Quando há somente um nó, ele aponta para si mesmo.

## Complexidade esperada

| Operação | Complexidade |
|---|---:|
| Inserir no final | O(1) |
| Avançar turno | O(1) |
| Consultar atual | O(1) |
| Buscar nome | O(n) |
| Remover por nome | O(n) |
| Percorrer a lista | O(n) |

## Observação

Os dados ficam em memória e são perdidos quando o programa é encerrado. Persistência em arquivo ou banco de dados não faz parte do escopo inicial.
