# Trabalho Final — Museu Treze de Maio
Este trabalho foi desenvolvido para a disciplina de **Laboratório de Desenvolvimento de Software**, ministrada pelo professor Ricardo F. da Silva. Realizado individualmente por Yasmin Tavares.

O objetivo deste README é apresentar as funcionalidades implementadas e as principais classes desenvolvidas para o projeto.

## Funcionalidades
### 1. Gerenciamento de Usuários
O sistema possui três tipos de usuários, cada um com permissões específicas:
- **ADMINISTRADOR:** possui permissão para cadastrar novos usuários com os perfis de leitor ou editor, ativar e desativar usuários existentes, além de cadastrar novas categorias no sistema. Também acessa o painel de notícias somente as PUBLICADAS.
- **EDITOR:** pode cadastrar e editar notícias, definindo sua situação como rascunho, publicada ou arquivada. Também pode consultar o histórico de registros das ações realizadas no sistema.
- **LEITOR:** possui acesso somente às notícias publicadas pelos editores, podendo visualizar seu conteúdo completo e filtrar as notícias por categoria.

**Observação:** O administrador é criado automaticamente ao executar o programa. A classe principal verifica se já existe algum administrador cadastrado no banco de dados. Caso não exista, um novo usuário administrador é criado, permitindo realizar o primeiro login e cadastrar os demais usuários. Além de ser cadastrados 2 notícias exemplos vinculados com seu identificador.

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

---
## Classes
 
### `controller`
Controlam as telas JavaFX: recebem as ações do usuário e chamam os DAOs.
 
- `AdministradorController`: controla a tela principal do administrador e a navegação para as demais telas.
- `CategoriaController`: controla o cadastro de categorias.
- `EditarNoticiaController`: controla a edição de uma notícia já cadastrada.
- `EditarPerfilController`: controla a edição dos dados do próprio usuário.
- `EditorController`: controla a tela principal do editor.
- `FeedController`: controla a listagem do feed e o filtro por categoria.
- `FeedNoticiaController`: controla a exibição de cada notícia no feed e a visualização completa.
- `GerenciarSituacaoController`: controla a alteração da situação da notícia (rascunho, publicada ou arquivada).
- `GerenciarUsuariosController`: controla a listagem de usuários e a ativação e desativação feita pelo administrador.
- `LeitorController`: controla a tela principal do leitor.
- `LogHistoricoController`: controla a exibição do histórico de registro.
- `MinhasNoticiasController`: controla a listagem das notícias cadastradas pelo editor.
- `NoticiaController`: controla o cadastro de notícias.
- `UsuarioController`: controla o login e o cadastro de usuários.
 
---
### `model`
Classes de domínio do sistema que segue o mesmo padrão declaro no script do MySQL
- `CategoriaModel`: representa uma categoria de notícia (tabela `CATEGORIA`).
- `LogHistoricoModel`: representa um registro do histórico de ações (tabela `LOG_HISTORICO`).
- `NoticiasModel`: representa uma notícia (tabela `NOTICIAS`).
- `Perfil`: enumeração dos perfis de acesso (`ADMINISTRADOR`, `EDITOR` e `LEITOR`).
- `Sessao`: guarda o usuário que está logado enquanto o sistema está em uso.
- `Situacao`: enumeração da situação da notícia (`RASCUNHO`, `PUBLICADA` e `ARQUIVADA`).
- `UsuarioModel`: representa um usuário (tabela `USUARIO`).
 
---
### `repository`
Acesso ao banco de dados via JDBC com `PreparedStatement`.
- `CategoriaDAO`: operações de banco da tabela de categorias.
- `ConexaoBanco`: abre a conexão com o MySQL, lendo as credenciais do arquivo `database.properties`.
- `LogHistoricoDAO`: operações de banco do histórico de registro.
- `NoticiaDAO`: operações de banco da tabela de notícias.
- `UsuarioDAO`: operações de banco da tabela de usuários.
 
---
### `executáveis`
- `HelloApplication`: classe principal do JavaFX. Inicia a aplicação, abre a tela de login e verifica se já existe um administrador,caso não exista será criado.
- `Laucher`: classe que chama o `main` para iniciar a aplicação.
 
---
### Pasta `resources`
 
- `imagens`: armazena as capas das notícias. Ao selecionar uma imagem, o sistema faz uma cópia dela nessa pasta, para que ela possa ser visualizada quando o leitor clicar na notícia.
- `database.properties.example`: modelo do arquivo de configuração do banco. Nele é colocada a senha do MySQL para que o sistema consiga acessar as tabelas.
 
`view` (telas em FXML):
- `CadastroNoticia`: tela de cadastro de notícias.
- `CadastroCategorias`: tela de cadastro de categorias.
- `EditarNoticias`: tela de edição de notícias.
- `EditarPerfil`: tela de edição dos dados do usuário.
- `FeedNoticias`: tela do feed com as notícias publicadas.
- `GerenciarSituacao`: tela para alterar a situação das notícias.
- `GerenciarUsuario`: tela de gerenciamento de usuários (ativar e desativar).
- `LogHistorico`: tela do histórico de registro.
- `Login`: tela de login.
- `MinhasNoticias`: tela com as notícias do editor.
- `TelaAdministrador`: tela principal do administrador.
- `TelaEditor`: tela principal do editor.
- `TelaLeitor`: tela principal do leitor.
- `VisualizarNoticia`: tela de visualização completa da notícia.

---
## Banco de dados
 
Banco: `banco_museu_treze_maio` (MySQL).
 
**Script SQL:** `criacao_banco_projeoMuseuTrezeDeMaio.sql`
 
**Diagrama entidade-relacionamento:**
 
<p align ="center">
  <img src="diagrama_museu/imagem_diagrama.png" alt="Diagrama entidade-relacionamento" width="600"><br>
</p>
 
Tabelas:
 
- `USUARIO`: usuários do sistema, com perfil de acesso e situação (ativo ou desativo).
- `CATEGORIA`: categorias das notícias.
- `NOTICIAS`: notícias, ligadas a um usuário e a uma categoria.
- `LOG_HISTORICO`: histórico das ações realizadas pelos usuários.
  
---
### Tecnologias usadas
- **Java versão:** 17
- **JavaFX versão:** 0.0.8
- **MySQL (JDBC):** 8.4.0
- **BootstrapFX versão:** 0.4.0
- **Maven versão: Bundled (Maven 3)** - 3.9.16
- **MySQL Workbench versão:** 8.0.46
- **IntelliJ IDEA versão:**: 2026.3.0.1
---
## Como rodar?
 
### 1. Clonar o repositório
 
```bash
git clone https://github.com/yasminComputing/ProjetoMuseuTrezeDeMaio.git
```
 
### 2. Preparar o banco de dados
No MySQL Workbench, execute o script de criação do banco e das tabelas:
  - `CREATE DATABASE banco_museu_treze_maio;`
  - `USE banco_museu_treze_maio;`
  - `CREATE TABLE....`
 
 ---
### 3. Configurar a senha do banco
 
1. Na pasta `src/main/resources`, o aqruivo `database.properties.example` deve ser retirado o `.example` ficando`database.properties`.
2. Abra o `database.properties` e coloque os seus dados do MySQL:
 
```properties
db.url=jdbc:mysql://localhost:3306/banco_museu_treze_maio?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
db.user=root
db.password=SUA_SENHA_DO_MYSQL
```
---
### 4. Executar o projeto
 
Pela linha de comando, na pasta do projeto:
 
```bash
mvn clean javafx:run
```
 
Ou, pela IDE, execute a classe `Laucher`.
 
### 5. Fazer login
 Usar o administrador criado automaticamente pelo sistema:
- E-mail: administrador@museu.com
- Senha: 1234567
A partir dele cadastre os editores e leitores.
