CREATE DATABASE banco_museu_treze_maio;
USE banco_museu_treze_maio;
CREATE TABLE USUARIO(
	id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(50) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    perfil_acesso VARCHAR(20) NOT NULL CHECK (perfil_acesso IN('ADMINISTRADOR','EDITOR','LEITOR')),
    ativo VARCHAR(10) NOT NULL CHECK (ativo IN ('Ativo','Desativo'))
);

CREATE TABLE CATEGORIA(
	id INT AUTO_INCREMENT PRIMARY KEY,
    nome_categoria VARCHAR(100) NOT NULL,
    descricao VARCHAR(200)
);

CREATE TABLE NOTICIAS(
	id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(250) NOT NULL,
    resumo VARCHAR(250),
    texto VARCHAR(250) NOT NULL,
    nome_capa_imagem VARCHAR(150) NOT NULL,
    autor VARCHAR(100) NOT NULL,
    usuario_id INT NOT NULL,
    categoria_id INT NOT NULL,
    data_publicacao DATETIME,
    situacao VARCHAR(20) NOT NULL DEFAULT 'RASCUNHO'CHECK (situacao IN ('RASCUNHO', 'PUBLICADA', 'ARQUIVADA')),
    destaque BOOLEAN NOT NULL DEFAULT FALSE,

    FOREIGN KEY (usuario_id) REFERENCES USUARIO(id),
    FOREIGN KEY (categoria_id) REFERENCES CATEGORIA(id)
);
CREATE TABLE LOG_HISTORICO(
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT NOT NULL,
    acao VARCHAR(20) NOT NULL CHECK (acao IN ('CRIAR','EDITAR','ARQUIVAR','ATIVAR','DESATIVAR')),
    entidade VARCHAR(20) NOT NULL CHECK (entidade IN ('USUARIO','CATEGORIA','NOTICIA')),
    entidade_id INT,
    descricao VARCHAR(255),
    data_hora DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (usuario_id) REFERENCES USUARIO(id)
);

-- INSERINDO AS CATEGORIAS BASES INFORMADA NO ARQUIVO DO PDF
INSERT INTO CATEGORIA (nome_categoria,descricao)
VALUES('Exposições','Exposições do museu'),
	  ('Eventos','Eventos do museu'),
	  ('Acervo','Acervo do museu'),
	  ('Comunidade','Informações da comunidade'),
	  ('Oficinas','Oficinas no museu');
