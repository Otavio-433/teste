
# CRUD com Cliente e Pedidos

Sistema CRUD desenvolvido em Java utilizando JDBC, MySQL e integração com a API ViaCEP.

## O projeto permite:

* Cadastro de clientes
* Consulta automática de endereço pelo CEP
* Cadastro de pedidos
* Listagem, atualização e remoção de dados
* Integração com banco de dados MySQL

---

## Tecnologias Utilizadas

* Java 17+
* Maven
* JDBC
* MySQL
* API ViaCEP
* IntelliJ IDEA

---

# Estrutura do Projeto

```text
src/main/java/br/com/gerenciador
│
├── app/            -> Classe principal
├── config/         -> Configuração do banco e variáveis de ambiente
├── dao/            -> Operações CRUD
├── model/          -> Classes modelo
├── service/        -> Integração com ViaCEP
└── util/           -> Utilitários
```

---

# Como Executar o Projeto

## 1. Instalar o MySQL

Baixe e instale o MySQL:

* MySQL Server
* MySQL Workbench (opcional)

Site oficial:

https://www.mysql.com/downloads/

---

# 2. Configurar o arquivo .env

Copie o arquivo:

```text
.env.example
```

Renomeie para:

```text
.env
```

Configure os dados do seu MySQL:

```env
DB_HOST=localhost
DB_PORT=3306
DB_NOME=Gerenciador_cliente_pedido
DB_USER=root
DB_SENHA=sua-senha
```

o `.gitignore` já esta configurado para não subir o `.env` para o github.

---

# 3. Abrir o Projeto no IntelliJ

1. Abra o IntelliJ IDEA
2. Clique em:

```text
Open
```

3. Selecione a pasta do projeto
4. Aguarde o Maven baixar as dependências

---

# 4. Instalar Dependências Maven

O IntelliJ normalmente faz isso automaticamente.

Caso precise:

```bash
mvn clean install
```

---

# 5. Executar o Projeto

Execute a classe:

```text
Main.java
```

Local:

```text
src/main/java/br/com/gerenciador/app/Main.java
```

---

# Funcionalidades

## Cliente

* Cadastrar cliente
* Buscar cliente
* Atualizar cliente
* Remover cliente
* Listar clientes

## Pedido

* Criar pedidos
* Vincular pedidos aos clientes
* Listar pedidos
* Atualizar pedidos
* Excluir pedidos

## ViaCEP

Ao informar o CEP, o sistema busca automaticamente:

* Rua
* Bairro
* Cidade
* Estado

API utilizada:

https://viacep.com.br/

---

# Dependências Utilizadas

Exemplo de dependências do `pom.xml`:

```xml
<dependencies>

    <!-- MySQL -->
    <dependency>
        <groupId>com.mysql</groupId>
        <artifactId>mysql-connector-j</artifactId>
        <version>8.3.0</version>
    </dependency>

    <!-- Dotenv -->
    <dependency>
        <groupId>io.github.cdimascio</groupId>
        <artifactId>dotenv-java</artifactId>
        <version>3.0.0</version>
    </dependency>

</dependencies>
```

---

# Exemplo de Uso

## Cadastro de Cliente

```text
Nome: João
CEP: 56500-000
```

O sistema automaticamente busca:

```text
Rua
Cidade
Estado
Bairro
```

---

# Conceitos Aplicados

Este projeto utiliza conceitos importantes de:

* Programação Orientada a Objetos (POO)
* JDBC
* DAO Pattern
* Integração com API REST
* Organização em camadas
* Maven
* Variáveis de ambiente

---

# Autor

Projeto desenvolvido para fins educacionais utilizando Java + JDBC + MySQL + ViaCEP.

