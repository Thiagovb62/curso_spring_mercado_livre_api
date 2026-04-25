CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    name VARCHAR(255),
    email VARCHAR(255),
    password VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS produtos (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    nome VARCHAR(255),
    preco DOUBLE PRECISION NOT NULL,
    descricao VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS carrinhos (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    user_id BIGINT UNIQUE,
    total DOUBLE PRECISION,
    CONSTRAINT fk_carrinho_user FOREIGN KEY (user_id) REFERENCES users (id)
);

CREATE TABLE IF NOT EXISTS pedidos (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    produto_id BIGINT,
    carrinho_id BIGINT,
    quantidade INTEGER NOT NULL,
    data_pedido DATE,
    CONSTRAINT fk_pedido_produto FOREIGN KEY (produto_id) REFERENCES produtos (id),
    CONSTRAINT fk_pedido_carrinho FOREIGN KEY (carrinho_id) REFERENCES carrinhos (id)
);


