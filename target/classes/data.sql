INSERT INTO pedido (id, numero_pedido, data_criacao, status, valor_total) VALUES
(1, 'PED-001', '2023-01-01 10:00:00', 'PENDENTE', 150.00),
(2, 'PED-002', '2023-01-02 11:30:00', 'CONFIRMADO', 250.50),
(3, 'PED-003', '2023-01-02 12:00:00', 'PENDENTE', 200.00);

INSERT INTO item_pedido (id, pedido_id, produto_id, nome_produto, quantidade, preco_unitario, sub_total) VALUES
(1, 1, 'PROD-001', 'Smartphone XYZ', 1, 150.00, 150.00),
(2, 2, 'PROD-002', 'Tablet ABC', 1, 200.50, 200.50),
(3, 2, 'PROD-003', 'Capa Protetora', 2, 25.00, 50.00),
(4, 2, 'PROD-004', 'Calculadora', 3, 25.00, 50.00);