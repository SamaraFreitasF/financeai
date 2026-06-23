CREATE TABLE categories (
                            id      BIGSERIAL PRIMARY KEY,
                            name    VARCHAR(50)  NOT NULL UNIQUE,
                            type    VARCHAR(10)  NOT NULL,
                            color   VARCHAR(7)
);

-- Categorias padrão já inseridas
INSERT INTO categories (name, type, color) VALUES
                                             ('ALIMENTAÇÃO',  'DESPESA',  '#FF6B6B'),
                                             ('TRANSPORTE',   'DESPESA',  '#4ECDC4'),
                                             ('SAÚDE',        'DESPESA',  '#45B7D1'),
                                             ('LAZER',        'DESPESA',  '#96CEB4'),
                                             ('MORADIA',      'DESPESA',  '#FFEAA7'),
                                             ('EDUCAÇÃO',     'DESPESA',  '#DDA0DD'),
                                             ('OUTROS',       'DESPESA',  '#B0B0B0'),
                                             ('SALÁRIO',      'RECEITA',  '#2ECC71'),
                                             ('VR',           'RECEITA',  '#27AE60'),
                                             ('FREELANCE',    'RECEITA',  '#1ABC9C'),
                                             ('OUTROS',       'RECEITA',  '#3498DB');