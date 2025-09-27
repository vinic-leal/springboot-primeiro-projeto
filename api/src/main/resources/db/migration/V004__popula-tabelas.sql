INSERT INTO cliente (nome, email, telefone) VALUES
('Ana Silva', 'ana.silva@example.com', '11987654321'),
('Bruno Souza', 'bruno.souza@example.com', '21987654321'),
('Carla Pereira', 'carla.pereira@example.com', '31987654321'),
('Diego Costa', 'diego.costa@example.com', '41987654321'),
('Eliana Ramos', 'eliana.ramos@example.com', '51987654321');

INSERT INTO entrega (cliente_id, taxa, status, data_pedido, data_finalizacao, data_cancelamento, destinatario_nome, destinatario_logradouro, destinatario_numero, destinatario_complemento, destinatario_bairro) VALUES
(1, 20.50, 'FINALIZADA', '2024-08-01 10:00:00', '2024-08-02 14:00:00', NULL, 'Roberto Lima', 'Rua A, 123', '123', 'Apt 101', 'Centro'),
(2, 15.00, 'CANCELADA', '2024-08-03 11:30:00', NULL, '2024-08-03 13:00:00', 'Mariana Alves', 'Rua B, 456', '456', 'Casa 2', 'Jardim'),
(3, 30.00, 'FINALIZADA', '2024-08-04 09:15:00', '2024-08-05 12:00:00', NULL, 'Felipe Gomes', 'Rua C, 789', '789', 'Bloco 3', 'Vila'),
(4, 12.75, 'PENDENTE', '2024-08-06 16:45:00', NULL, NULL, 'Juliana Torres', 'Rua D, 101', '101', 'S/Complemento', 'Bairro Novo'),
(5, 25.00, 'FINALIZADA', '2024-08-07 14:00:00', '2024-08-08 17:00:00', NULL, 'Renato Farias', 'Rua E, 202', '202', 'Apt 305', 'Alvorada');

INSERT INTO ocorrencia (entrega_id, descricao, data_registro) VALUES
(1, 'Entrega realizada com sucesso', '2024-08-02 14:15:00'),
(2, 'Entrega cancelada pelo cliente', '2024-08-03 13:05:00'),
(3, 'Destinatário ausente, entrega realizada no dia seguinte', '2024-08-04 18:00:00'),
(4, 'Entrega aguardando confirmação de endereço', '2024-08-06 17:00:00'),
(5, 'Entrega realizada com sucesso', '2024-08-08 17:15:00');
