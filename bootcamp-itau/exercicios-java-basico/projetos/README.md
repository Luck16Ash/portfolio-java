# Projetos — notas de implementação

- **Calculadora:** menu de operações básicas e potência; divisão por zero é tratada.
- **Sudoku:** versão de terminal com tabuleiro inicial de demonstração, inserção, remoção, limpeza, validação e verificação de conclusão. Não implementa interface gráfica nem leitura dos números iniciais via `args`.
- **Jogo da memória:** permite cadastrar coleções com pelo menos 10 cartas, jogar, pausar e persistir estado em `jogo-memoria.dat`. A exibição mantém as cartas ocultas durante a rodada; para um jogo real, a lógica pode ser ampliada para revelar as duas cartas por um intervalo visual.
- **Board de tarefas:** cria, lista e exclui boards em MySQL e cria as tabelas relacionais. A manipulação de colunas, cards, bloqueios, movimentação e relatórios ainda precisa ser implementada para cobrir integralmente o enunciado. Configure o Connector/J no classpath e `DB_URL`, `DB_USER`, `DB_PASSWORD`.
