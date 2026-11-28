# Documentação — RoundPlay

## 1. Visão geral

O RoundPlay é um sistema desktop para gerenciamento da distribuição rotativa de turnos entre participantes de uma partida. O sistema utiliza uma lista simplesmente encadeada circular implementada manualmente.

O último nó aponta para o primeiro nó. Dessa forma, depois que o último participante recebe a vez, o próximo avanço retorna ao primeiro participante.

## 2. Requisitos funcionais (RF)

- **RF01 — Cadastrar jogador:** o sistema deve permitir adicionar um participante informando seu nome.
- **RF02 — Validar cadastro:** o sistema deve impedir nomes vazios e nomes duplicados.
- **RF03 — Remover jogador:** o sistema deve permitir remover o participante selecionado na tabela.
- **RF04 — Iniciar partida:** o sistema deve iniciar a distribuição de turnos quando existir pelo menos um participante, definindo o primeiro da lista como atual.
- **RF05 — Avançar turno:** o sistema deve passar a vez para o próximo nó da lista circular.
- **RF06 — Retornar ao início:** após o último participante, o próximo avanço deve selecionar novamente o primeiro.
- **RF07 — Consultar turno atual:** o sistema deve exibir o nome do participante que possui a vez.
- **RF08 — Listar participantes:** o sistema deve exibir todos os participantes na ordem em que estão na lista.
- **RF09 — Exibir percurso circular:** o sistema deve apresentar a sequência de participantes e indicar o retorno ao primeiro.
- **RF10 — Contar participantes:** o sistema deve informar a quantidade de participantes cadastrados.
- **RF11 — Encerrar partida:** o sistema deve permitir encerrar uma partida em andamento.
- **RF12 — Remover participante atual:** caso o participante atual seja removido, o próximo participante da lista deve assumir a vez.
- **RF13 — Tratar lista vazia:** o sistema deve informar quando não houver participantes e impedir operações de avanço inválidas.

## 3. Requisitos não funcionais (RNF)

- **RNF01 — Linguagem:** o sistema deve ser desenvolvido em Java 17 ou superior.
- **RNF02 — Interface:** a aplicação deve possuir interface gráfica desktop desenvolvida com Java Swing.
- **RNF03 — Modularidade:** o código deve separar modelo, estrutura de dados, controle da partida e interface gráfica.
- **RNF04 — Implementação manual:** a lista circular deve ser implementada com nós e referências explícitas, sem utilizar coleções prontas como estrutura principal.
- **RNF05 — Integridade:** enquanto a lista possuir elementos, o último nó deve apontar para o primeiro.
- **RNF06 — Parada determinística:** os percursos devem utilizar a quantidade de nós como limite, evitando laços infinitos.
- **RNF07 — Tratamento defensivo:** operações sobre lista vazia, entradas inválidas e seleções ausentes devem ser tratadas sem encerrar abruptamente o programa.
- **RNF08 — Usabilidade:** a interface deve apresentar mensagens claras, botões identificados e o jogador atual em destaque.
- **RNF09 — Portabilidade:** o sistema deve poder ser executado em sistemas operacionais com JDK compatível e suporte ao Swing.
- **RNF10 — Desempenho:** inserção no final e avanço de turno devem ocorrer em O(1); busca, remoção por nome e percurso completo em O(n).

## 4. Estrutura de dados utilizada

A estrutura escolhida é uma lista simplesmente encadeada circular.

Cada nó é um objeto `Jogador`, que armazena o nome e uma referência para o próximo jogador.

A classe `ListaCircular` mantém:
- `inicio`: primeiro nó.
- `fim`: último nó.
- `atual`: participante que possui a vez.
- `quantidade`: número de nós existentes.

A condição de circularidade é mantida por `fim.getProximo() == inicio`.

### Operações principais

1. **Inserção:** cria um nó e o posiciona no final. O novo nó aponta para o início e o antigo final aponta para o novo nó.
2. **Percurso:** começa no início e visita exatamente `quantidade` nós.
3. **Avanço:** atualiza `atual` para `atual.proximo`.
4. **Remoção:** localiza o nó, ajusta a referência do anterior e atualiza início, fim ou atual quando necessário.
5. **Condição de parada:** o contador `quantidade` determina o limite do percurso.

## 5. Limitações conhecidas

- Os participantes são mantidos apenas em memória.
- O sistema não possui autenticação.
- O sistema não implementa regras específicas de um jogo.
- O sistema não possui comunicação em rede ou multiplayer online.
- A pontuação e o histórico avançado de partidas não fazem parte da versão inicial.
