CREATE SCHEMA IF NOT EXISTS `CRdb` DEFAULT CHARACTER SET utf8 ;
USE `CRdb` ;

CREATE TABLE IF NOT EXISTS `CRdb`.`RatingCredito` (
  `id_rating_credito` INT NOT NULL AUTO_INCREMENT,
  `rating_credito` VARCHAR(6) NOT NULL,
  PRIMARY KEY (`id_rating_credito`),
  UNIQUE INDEX `renting_credito_UNIQUE` (`rating_credito` ASC) VISIBLE);

CREATE TABLE IF NOT EXISTS `CRdb`.`Usuario` (
  `id_usuario` INT NOT NULL AUTO_INCREMENT,
  `nome_usuario` VARCHAR(45) NOT NULL,
  `senha_usuario` VARCHAR(255) NOT NULL,
  `tipo_usuario` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`id_usuario`),
  UNIQUE INDEX `nome_usuario_UNIQUE` (`nome_usuario` ASC) VISIBLE);

CREATE TABLE IF NOT EXISTS `CRdb`.`Empresa` (
  `id_empresa` INT NOT NULL AUTO_INCREMENT,
  `nome_empresa` VARCHAR(255) NOT NULL,
  `cnpj_empresa` VARCHAR(255) NOT NULL,
  `conta` VARCHAR(50) NOT NULL,
  `telefone` VARCHAR(16) NOT NULL,
  `email` VARCHAR(80) NOT NULL,
  `crot` ENUM("SIM", "NAO") NOT NULL,
  `id_rating_credito` INT NOT NULL,
  `id_usuario` INT NOT NULL,
  PRIMARY KEY (`id_empresa`),
  UNIQUE INDEX `cnpj_empresa_UNIQUE` (`cnpj_empresa` ASC) VISIBLE,
  INDEX `fk_Empresa_Rating_Credito1_idx` (`id_rating_credito` ASC) VISIBLE,
  INDEX `fk_Empresa_Usuario1_idx` (`id_usuario` ASC) VISIBLE,
  CONSTRAINT `fk_Empresa_Rating_Credito1`
    FOREIGN KEY (`id_rating_credito`)
    REFERENCES `CRdb`.`RatingCredito` (`id_rating_credito`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_Empresa_Usuario1`
    FOREIGN KEY (`id_usuario`)
    REFERENCES `CRdb`.`Usuario` (`id_usuario`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION);

CREATE TABLE IF NOT EXISTS `CRdb`.`Socio` (
  `id_socio` INT NOT NULL AUTO_INCREMENT,
  `nome_socio` VARCHAR(255) NOT NULL,
  `cpfcnpj_socio` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`id_socio`),
  UNIQUE INDEX `cpfcnpj_socio_UNIQUE` (`cpfcnpj_socio` ASC) VISIBLE);

CREATE TABLE IF NOT EXISTS `CRdb`.`EmpresaSocio` (
  `id_socio` INT NOT NULL,
  `id_empresa` INT NOT NULL,
  INDEX `fk_Socio_has_Empresa_Empresa1_idx` (`id_empresa` ASC) VISIBLE,
  INDEX `fk_Socio_has_Empresa_Socio_idx` (`id_socio` ASC) VISIBLE,
  PRIMARY KEY (`id_socio`, `id_empresa`),
  CONSTRAINT `fk_Socio_has_Empresa_Socio`
    FOREIGN KEY (`id_socio`)
    REFERENCES `CRdb`.`Socio` (`id_socio`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_Socio_has_Empresa_Empresa1`
    FOREIGN KEY (`id_empresa`)
    REFERENCES `CRdb`.`Empresa` (`id_empresa`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION);

CREATE TABLE IF NOT EXISTS `CRdb`.`Investimento` (
  `id_investimento` INT NOT NULL AUTO_INCREMENT,
  `investimento` VARCHAR(60) NOT NULL,
  PRIMARY KEY (`id_investimento`),
  UNIQUE INDEX `investimento_UNIQUE` (`investimento` ASC) VISIBLE);

CREATE TABLE IF NOT EXISTS `CRdb`.`EmpresaInvestimento` (
  `id_empresa` INT NOT NULL,
  `id_investimento` INT NOT NULL,
  PRIMARY KEY (`id_empresa`, `id_investimento`),
  INDEX `fk_Empresa_has_investimento_investimento1_idx` (`id_investimento` ASC) VISIBLE,
  INDEX `fk_Empresa_has_investimento_Empresa1_idx` (`id_empresa` ASC) VISIBLE,
  CONSTRAINT `fk_Empresa_has_investimento_Empresa1`
    FOREIGN KEY (`id_empresa`)
    REFERENCES `CRdb`.`Empresa` (`id_empresa`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_Empresa_has_investimento_investimento1`
    FOREIGN KEY (`id_investimento`)
    REFERENCES `CRdb`.`Investimento` (`id_investimento`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION);

CREATE TABLE IF NOT EXISTS `CRdb`.`ProdutosServicos` (
  `id_produtos_servicos` INT NOT NULL AUTO_INCREMENT,
  `produto_servico` VARCHAR(60) NOT NULL,
  PRIMARY KEY (`id_produtos_servicos`),
  UNIQUE INDEX `produto_servico_UNIQUE` (`produto_servico` ASC) VISIBLE);

CREATE TABLE IF NOT EXISTS `CRdb`.`ProdutosServicosEmpresa` (
  `id_produtos_servicos` INT NOT NULL,
  `id_empresa` INT NOT NULL,
  PRIMARY KEY (`id_produtos_servicos`, `id_empresa`),
  INDEX `fk_ProdutosServicos_has_Empresa_Empresa1_idx` (`id_empresa` ASC) VISIBLE,
  INDEX `fk_ProdutosServicos_has_Empresa_ProdutosServicos1_idx` (`id_produtos_servicos` ASC) VISIBLE,
  CONSTRAINT `fk_ProdutosServicos_has_Empresa_ProdutosServicos1`
    FOREIGN KEY (`id_produtos_servicos`)
    REFERENCES `CRdb`.`ProdutosServicos` (`id_produtos_servicos`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_ProdutosServicos_has_Empresa_Empresa1`
    FOREIGN KEY (`id_empresa`)
    REFERENCES `CRdb`.`Empresa` (`id_empresa`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION);
    
INSERT INTO Investimento(investimento) VALUES 
("CDB"),
("Fundos"),
("Poupança"),
("LCI"),
("LCA");
    
INSERT INTO RatingCredito (rating_credito)
VALUES 
('AAA'),
('AA'),
('A'),
('BBB'),
('BB'),
('B'),
('CCC'),
('CC'),
('C'),
('DDD'),
('DD');
    
INSERT INTO ProdutosServicos(produto_servico) values 
("Aciden. Pessoas/PM"),
("Aciden. Pessoas/PU"),
("Azulzinha"),
("CA/CR"),
("CAP - PM"),
("CAP - PU"),
("Cartões Ativação"),
("Consórcio"),
("Prestamista/PM"),
("Prestamista/PU"),
("Previdência/PM"),
("Previdência/Portab"),
("Previdência/PU"),
("Rapidex"),
("Residencial/PM"),
("Residencail/PU"),
("Seguro Auto"),
("Vida - PM"), 
("Vida - PU"),
("Vida Pecúlio"),
("Vida Empresarial/PJ");
    
INSERT INTO Usuario (nome_usuario, senha_usuario, tipo_usuario)
VALUES 
('adm', '$2a$12$4vybyHPBAOnl6HGL9X3vEu.ZQIQa2D2kKdLJa9hadV9WRmZ7xaKL.', 'Administrador'),
('colaborador1', '$2a$12$4vybyHPBAOnl6HGL9X3vEu.ZQIQa2D2kKdLJa9hadV9WRmZ7xaKL.', 'Colaborador'),
('colaborador2', '$2a$12$4vybyHPBAOnl6HGL9X3vEu.ZQIQa2D2kKdLJa9hadV9WRmZ7xaKL.', 'Colaborador'),
('colaborador3', '$2a$12$4vybyHPBAOnl6HGL9X3vEu.ZQIQa2D2kKdLJa9hadV9WRmZ7xaKL.', 'Colaborador');

INSERT INTO Empresa (nome_empresa, cnpj_empresa, conta, telefone, email, crot, id_rating_credito, id_usuario)
VALUES 
('TechVision LTDA', '11.222.333/0001-44', '123456-7', '(11) 98765-4321', 'contato@techvision.com', 'SIM', 1, 1),
('AgroVida Brasil', '33.444.555/0001-66', '334455-6', '(31) 98888-7777', 'info@agrovida.com', 'SIM', 3, 2),
('SmartTech Corp', '44.555.666/0001-77', '556677-5', '(41) 97777-6666', 'finance@smarttech.com', 'NAO', 4, 3),
('EcoFuture LTDA', '55.666.777/0001-88', '778899-4', '(51) 96666-5555', 'contact@ecofuture.com', 'SIM', 5, 4);

INSERT INTO Socio (nome_socio, cpfcnpj_socio)
VALUES 
('Carlos Silva', '123.456.789-00'),
('Ana Pereira', '987.654.321-00'),
('Fernando Lima', '345.678.901-11'),
('Mariana Souza', '456.789.012-22'),
('Roberto Mendes', '567.890.123-33'),
('Júlia Castro', '678.901.234-44'),
('Pedro Albuquerque', '789.012.345-55'),
('Beatriz Ramos', '890.123.456-66'),
('Lucas Oliveira', '901.234.567-77'),
('Carla Fonseca', '012.345.678-88');

INSERT INTO EmpresaSocio (id_socio, id_empresa)
VALUES 
(1, 1), (2, 1),
(3, 2), (4, 2),
(5, 3), (6, 3),
(7, 4), (8, 4);

INSERT INTO EmpresaInvestimento (id_empresa, id_investimento)
VALUES 
(1, 1), (1, 2),
(2, 3), (3, 4),
(4, 5), (4, 1);

INSERT INTO ProdutosServicosEmpresa (id_produtos_servicos, id_empresa)
VALUES 
(1, 1), (2, 1), 
(3, 2), (4, 2), 
(5, 3), (6, 3),
(7, 4), (8, 4),
(9, 4), (10, 3);