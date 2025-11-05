# Atividade 3 de API e Web Services - Cadastro de Usuários com Múltiplas Representações

Desenvolver uma Web API para gerenciamento de dados de usuários, atendendo aos seguintes requisitos:
* Cadastro de Usuários:
    * Cada usuário deve possuir os seguintes campos: nome, e-mail e data
de nascimento.
    * Apenas usuários com 18 anos ou mais podem ser cadastrados.
* Listagem de Usuários:
    * Deve ser possível listar todos os registros previamente cadastrados.
    * Deve ser possível listar registros específicos por meio de busca por email.
* Edição de Usuários:
    * Deve ser possível editar registros previamente cadastrados.
* Remoção de Usuários:
    * Deve ser possível remover registros previamente cadastrados.

A implementação da Web API deve ser realizada utilizando JAX-RS e Spring Boot. A API deve oferecer negociação de conteúdo, suportando as seguintes representações: JSON, XML e texto plano. **Deve-se respeitar a semântica do protocolo HTTP, garantindo uma interface uniforme**. Não é necessário o uso de banco de dados.