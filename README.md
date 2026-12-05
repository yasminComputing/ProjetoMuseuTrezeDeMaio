# Trabalho Final — Museu Treze de Maio
Este trabalho foi desenvolvido para a disciplina de **Laboratório de Desenvolvimento de Software**, ministrada pelo professor Ricardo F. da Silva.

O objetivo deste README é apresentar as funcionalidades implementadas e as principais classes desenvolvidas para o projeto.

## Funcionalidades
### 1. Gerenciamento de Usuários
O sistema possui três tipos de usuários, cada um com permissões específicas:
- **ADMINISTRADOR:** possui permissão para cadastrar novos usuários com os perfis de leitor ou editor, ativar e desativar usuários existentes, além de cadastrar novas categorias no sistema.
- **EDITOR:** pode cadastrar e editar notícias, definindo sua situação como rascunho, publicada ou arquivada. Também pode consultar o histórico de registros das ações realizadas no sistema.
- **LEITOR:** possui acesso somente às notícias publicadas pelos editores, podendo visualizar seu conteúdo completo e filtrar as notícias por categoria.

**Observação:** O administrador é criado automaticamente ao executar o programa. A classe principal verifica se já existe algum administrador cadastrado no banco de dados. Caso não exista, um novo usuário administrador é criado, permitindo realizar o primeiro login e cadastrar os demais usuários.

As credenciais iniciais são:
- **E-mail:** administrador@museu.com
- **Senha:** 1234567

Essas credenciais podem ser alteradas posteriormente pelo próprio administrador após realizar o login.

---
### 2. Gerenciamento de Notícias
Conforme mencionado anteriormente, somente o editor possui permissão para cadastrar e editar notícias no sistema.As funcionalidades relacionadas às notícias incluem:
- **Cadastro de notícias:** permite informar título, resumo, texto, imagem de capa, categoria, autor e data de publicação.
- **Situação da notícia:** cada notícia pode ser definida como:
  - **Rascunho:** notícia ainda não disponibilizada no feed.
  - **Publicada:** notícia disponível para visualização pelos leitores.
  - **Arquivada:** notícia que não deve mais aparecer no feed.

A situação de uma notícia pode ser alterada a qualquer momento pelo editor.

---
### 3. Feed de Notícias
O feed é destinado aos usuários com perfil de leitor e apresenta as notícias publicadas pelos editores.
Suas funcionalidades incluem:

- Listagem das notícias publicadas, organizadas da mais recente para a mais antiga.
- Filtro de notícias por categoria.
- Visualização completa da notícia, incluindo seu conteúdo e imagem de capa.
---
### 4. Histórico de Registros (LogHistorico)
O histórico de registros tem como objetivo armazenar as ações realizadas pelos usuários dentro do sistema, permitindo acompanhar as alterações efetuadas.São registradas ações como:
- Cadastro de novos usuários.
- Edição dos dados de usuários.
- Ativação e desativação de usuários.
- Cadastro e edição de notícias.

Cada registro contém a descrição da ação realizada e, quando aplicável, o motivo informado para a alteração, permitindo manter um histórico das operações executadas no sistema.
