# API Rest - To do list

## Tecnologias
- Java 17;
- Spring Boot 3.5.5;
- Banco de addos MySQL.

## Objetivo

<p>API Rest para gerenciar um lista de tarefas!</p>

## Como usar

### Para listar todas as tarefas usamos a requisição GET, com a URL parão:

>__GET__: /api/todos

### Para registrar uma ou mais tarefas deve-se informar:

- Nome;
- Descrição;
- prioridade.

>__POST__: /api/todos

### Para atualização de qualquer informação de uma terefa será obrigatório informar o "id" e o(s) parâmetro(s) a serem atualizados:

>__PUT__: /api/todos

### Para remover uma terefa será necessário informar o "id" da tarefa:

>__DELETE__: /api/todos/__id__

## Próximas implementações
<p>Paginação dos dados retornados;</p>
<p>Pesquisar tarefa por id;</p>
<p>Testes automatizados.</p>
