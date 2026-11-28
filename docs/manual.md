# Manual do Usuário — RoundPlay

## 1. Requisitos para execução

- Computador com Java JDK 17 ou superior.
- Sistema operacional com suporte a aplicações Java Swing.
- Pasta do projeto RoundPlay.

## 2. Iniciando o programa

Abra o projeto na IDE ou compile os arquivos pelo terminal conforme as instruções do `README.md`. Execute a classe `Main`.

A janela principal do RoundPlay será aberta.

## 3. Cadastrando participantes

1. Localize a área **Gerenciar participantes**.
2. Digite o nome no campo de texto.
3. Clique em **Adicionar**.
4. O participante será exibido na tabela.

O sistema não permite nomes vazios ou nomes repetidos.

Exemplo: cadastre Ana, Bruno, Carla e Diego.

## 4. Iniciando uma partida

1. Cadastre pelo menos um participante.
2. Clique em **Iniciar partida**.
3. O primeiro participante da lista será definido como jogador atual.
4. O nome do jogador atual será exibido na área **Turno atual**.

## 5. Avançando os turnos

1. Com a partida em andamento, clique em **Próximo turno**.
2. O sistema passará a vez para o próximo participante.
3. A tabela será atualizada e indicará quem está com a vez.

Exemplo de ciclo:

```text
Ana -> Bruno -> Carla -> Diego -> volta para Ana
```

Depois de Diego, um novo avanço retorna automaticamente para Ana.

## 6. Removendo participantes

1. Selecione uma linha da tabela.
2. Clique em **Remover selecionado**.
3. Confirme a remoção.

Se o participante removido for o atual, o próximo participante válido assume a vez. Se o último participante for removido, a lista ficará vazia e a partida será encerrada automaticamente.

## 7. Encerrando uma partida

Clique em **Encerrar partida**. O sistema interromperá a distribuição de turnos. Os participantes permanecem cadastrados e uma nova partida pode ser iniciada.

## 8. Histórico e percurso

A área **Histórico e percurso circular** apresenta as ações realizadas e a sequência atual da lista, incluindo a indicação de retorno ao primeiro participante.

## 9. Mensagens de erro

O sistema apresenta mensagens quando:
- O usuário tenta cadastrar um nome vazio.
- O nome informado já existe.
- Não há participantes para iniciar a partida.
- O usuário tenta avançar sem uma partida ativa.
- O usuário tenta remover sem selecionar um participante.
- O usuário tenta encerrar uma partida que não está em andamento.

## 10. Encerrando o programa

Feche a janela do RoundPlay. Como a versão inicial mantém os dados em memória, os participantes não serão preservados após o encerramento.
