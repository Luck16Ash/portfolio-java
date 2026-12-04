# Escopo e limitações conhecidas

Este pacote contém implementações didáticas para os exercícios enviados. Nem todos os requisitos opcionais dos projetos foram implementados.

1. O exercício de abstração reúne três demonstrações em um menu. A regra de taxa do cheque especial é uma simplificação didática e deve ser revisada para separar saldo, limite utilizado e cobrança.
2. A demonstração de relógio americano converte para formato de 12 horas, sem indicador AM/PM.
3. O exercício de entrada de dados em JSON/XML/YAML é uma versão introdutória: os valores são tratados como texto e não há suporte completo a objetos/arrays aninhados nem escaping de caracteres.
4. O Sudoku usa uma grade de demonstração fixa e não implementa os extras opcionais.
5. O jogo da memória persiste coleções e estado em arquivo Java serializado. A interface textual é simplificada.
6. O board de tarefas implementa persistência inicial de boards/colunas/cards e operações de criar/listar/excluir boards; os fluxos completos de movimentação, bloqueio e relatórios não estão implementados.

Revise os enunciados em `enunciados/` e complete/teste os pontos acima antes de declarar os projetos como concluídos.
