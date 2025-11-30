use rinconcitochinchano;
select * from categorias;
select * from productos;
select * from roles;
select * from mesas;
select * from metodo_pago;
select * from cliente;
select * from empleados;
select * from orden;
select * from detalle_orden;
select * from facturacion;
	
truncate table productos;
delete from productos where idCategoria=1;
alter table productos auto_increment=1;
alter table empleados auto_increment=1;
delete from empleados where idEmpleado=6;
alter table productos modify column nombre varchar(50);


INSERT INTO Roles (nombre) VALUES
('Administrador'),
('Mesero'),
('Cocinero');


INSERT INTO Empleados (nroDoc, tipoDoc, nombre, apellidoP, apellidoM, telefono, usuario, contraseña, idRol) VALUES
('12345678', 'DNI', 'Carlos', 'Ramirez', 'Lopez', '987654321', 'carlosR', 'pass123', 1),
('87654321', 'DNI', 'Ana', 'Torres', 'Gomez', '912345678', 'anaT', 'pass123', 1),
('11223344', 'DNI', 'Luis', 'Perez', 'Diaz', '987123456', 'luisP', 'pass123', 2),
('44332211', 'DNI', 'Maria', 'Soto', 'Vega', '976543210', 'mariaS', 'pass123', 2),
('55667788', 'DNI', 'Jose', 'Castro', 'Ruiz', '965432198', 'joseC', 'pass123', 3),
('88776655', 'DNI', 'Lucia', 'Fernandez', 'Mora', '954321987', 'luciaF', 'pass123', 3);


INSERT INTO Categorias (nombre) VALUES
('Bebidas'),
('Entradas'),
('Platillos'),
('Postres'),
('Extras');


INSERT INTO Productos (nombre, stock, precioUni, idCategoria, descripcion) VALUES
('Coca Cola', 50, 3.50, 1, 'Bebida gaseosa 500 ml'),
('Inca Kola Cola', 50, 3.50, 1, 'Bebida gaseosa 500 ml'),
('Chicha Morada', 30, 13.00, 1, 'Jugo de frutas frescas 1L'),
('Ensalada Mixta', 20, 6.50, 2, 'Ensalada con vegetales'),
('Sopa del Dia', 15, 10.00, 2, 'Sopa de la casa'),
('Carapulcra de Pollo con sopa seca', 25, 25.00, 3, 'Con tallarines, una porcion de yuca y su presa de pollo.'),
('Lomo Saltado', 20, 18.00, 3, 'Carne salteada con verduras'),
('Helado de Vainilla', 10, 4.50, 4, 'Helado artesanal'),
('Torta de Chocolate', 8, 6.00, 4, 'Porción de torta'),
('Pan Extra', 40, 1.00, 5, 'Pan adicional'),
('Salsa criolla', 50, 0.50, 5, 'Salsa casera');


INSERT INTO Mesas (numero, disponibilidad) VALUES
(1, 'Libre'),
(2, 'Libre'),
(3, 'Ocupada'),
(4, 'Libre'),
(5, 'Ocupada');


INSERT INTO Metodo_Pago (tipoPago) VALUES
('Efectivo'),
('Tarjeta'),
('Yape');


INSERT INTO Cliente (nroDoc, tipoDoc, nombre, apellidoP, apellidoM, telefono, direccion, referencia) VALUES
('99911122', 'DNI', 'Pedro', 'Gomez', 'Lopez', '987111222', 'Av. Lima 123', 'Frente al parque'),
('88822233', 'DNI', 'Sofia', 'Martinez', 'Perez', '976222333', 'Jr. Arequipa 456', 'Cerca al colegio'),
('77733344', 'DNI', 'Juan', 'Torres', 'Diaz', '965333444', 'Av. Grau 789', 'Al costado del banco'),
('66644455', 'DNI', 'Lucia', 'Fernandez', 'Mora', '954444555', 'Calle Sol 321', 'Frente a la tienda'),
('55555555', 'DNI', 'Miguel', 'Castro', 'Ruiz', '943555555', 'Av. Pardo 654', 'Cerca al hospital'),
('44466677', 'DNI', 'Andrea', 'Salas', 'Vargas', '987666777', 'Av. Brasil 987', 'Frente al cine'),
('33377788', 'DNI', 'Diego', 'Rojas', 'Mendoza', '976777888', 'Jr. Junin 321', 'Cerca al mercado'),
('22288899', 'DNI', 'Valeria', 'Lopez', 'Sanchez', '965888999', 'Av. Tacna 654', 'Frente a la iglesia'),
('11199900', 'DNI', 'Fernando', 'Diaz', 'Torres', '954999000', 'Calle Luna 111', 'Cerca al parque'),
('10101010', 'DNI', 'Camila', 'Perez', 'Gomez', '943101010', 'Av. Sol 222', 'Frente al colegio'),
('20202020', 'DNI', 'Javier', 'Ramirez', 'Lopez', '932202020', 'Av. Mar 333', 'Cerca al hospital'),
('30303030', 'DNI', 'Paola', 'Soto', 'Vega', '921303030', 'Jr. Rio 444', 'Frente a la tienda'),
('40404040', 'DNI', 'Hugo', 'Fernandez', 'Mora', '910404040', 'Av. Cielo 555', 'Cerca al cine'),
('50505050', 'DNI', 'Diana', 'Castro', 'Ruiz', '999505050', 'Calle Estrella 666', 'Frente al banco'),
('60606060', 'DNI', 'Luis', 'Gomez', 'Lopez', '988606060', 'Av. Sol 777', 'Cerca al parque');


INSERT INTO Orden (idMesa, idEmpleado, fecha, hora) VALUES
(1, 3, '2025-11-20', '12:30:00'),
(2, 4, '2025-11-21', '13:00:00'),
(3, 3, '2025-11-22', '13:15:00'),
(4, 4, '2025-11-23', '13:30:00'),
(5, 3, '2025-11-24', '14:00:00'),
(1, 4, '2025-11-25', '12:45:00'),
(2, 3, '2025-11-25', '13:10:00'),
(3, 4, '2025-11-26', '13:25:00'),
(4, 3, '2025-11-26', '13:40:00'),
(5, 4, '2025-11-26', '14:00:00'),
(1, 3, '2025-11-28', '12:10:00'),
(2, 4, '2025-11-28', '12:30:00'),
(3, 3, '2025-11-28', '13:00:00'),
(4, 4, '2025-11-28', '13:20:00'),
(5, 3, '2025-11-28', '13:45:00');


INSERT INTO Detalle_Orden (idOrden, idProducto, cantidad, descuento, subtotal, estadoOrden) VALUES
(1, 1, 2, 0.00, 7.00, 'PENDIENTE'),
(1, 5, 1, 0.00, 15.00, 'PENDIENTE'),
(2, 2, 1, 0.00, 4.00, 'PENDIENTE'),
(2, 6, 1, 0.00, 18.00, 'PENDIENTE'),
(3, 3, 1, 0.00, 6.50, 'PENDIENTE'),
(3, 7, 2, 0.00, 9.00, 'PENDIENTE'),
(4, 4, 1, 0.00, 5.00, 'PENDIENTE'),
(4, 8, 1, 0.00, 6.00, 'PENDIENTE'),
(5, 9, 3, 0.00, 3.00, 'PREPARANDO'),
(5, 10, 2, 0.00, 1.00, 'PREPARANDO'),
(6, 1, 1, 0.00, 3.50, 'PREPARANDO'),
(6, 3, 1, 0.00, 6.50, 'PREPARANDO'),
(7, 2, 2, 0.00, 8.00, 'PREPARANDO'),
(7, 6, 1, 0.00, 18.00, 'PREPARANDO'),
(8, 5, 1, 0.00, 15.00, 'PREPARANDO'),
(8, 7, 1, 0.00, 4.50, 'PREPARANDO'),
(9, 8, 1, 0.00, 6.00, 'PREPARANDO'),
(9, 9, 2, 0.00, 2.00, 'PREPARANDO'),
(10, 10, 3, 0.00, 1.50, 'PREPARANDO'),
(10, 4, 1, 0.00, 5.00, 'ENTREGADO'),
(16, 1, 2, 0.00, 7.00, 'ENTREGADO'),
(16, 2, 1, 0.00, 4.00, 'ENTREGADO'),
(16, 5, 1, 0.00, 15.00, 'ENTREGADO'),
(16, 7, 2, 0.00, 9.00, 'ENTREGADO'),
(16, 9, 3, 0.00, 3.00, 'ENTREGADO'),
(17, 1, 1, 0.00, 3.50, 'ENTREGADO'),
(17, 3, 1, 0.00, 6.50, 'ENTREGADO'),
(17, 6, 1, 0.00, 18.00, 'ENTREGADO'),
(17, 8, 1, 0.00, 6.00, 'ENTREGADO'),
(17, 10, 2, 0.00, 1.00, 'ENTREGADO'),
(18, 2, 2, 0.00, 8.00, 'ENTREGADO'),
(18, 4, 1, 0.00, 5.00, 'ENTREGADO'),
(18, 5, 1, 0.00, 15.00, 'ENTREGADO'),
(18, 7, 1, 0.00, 4.50, 'ENTREGADO'),
(18, 8, 1, 0.00, 6.00, 'ENTREGADO'),
(19, 1, 3, 0.00, 10.50, 'ENTREGADO'),
(19, 3, 2, 0.00, 13.00, 'ENTREGADO'),
(19, 6, 1, 0.00, 18.00, 'ENTREGADO'),
(19, 9, 2, 0.00, 2.00, 'ENTREGADO'),
(19, 10, 3, 0.00, 1.50, 'ENTREGADO'),
(20, 2, 1, 0.00, 4.00, 'ENTREGADO'),
(20, 4, 1, 0.00, 5.00, 'ENTREGADO'),
(20, 5, 2, 0.00, 30.00, 'ENTREGADO'),
(20, 7, 2, 0.00, 9.00, 'ENTREGADO'),
(20, 8, 1, 0.00, 6.00, 'ENTREGADO');


INSERT INTO Facturacion (idOrden, comprobante, idCliente, fechaEmision, horaEmision, MontoTotal, idMetodo, estadoPago) VALUES
(1, 'B000001', 1, '2025-11-20', '12:45:00', 22.00, 1, 'PENDIENTE'),
(2, 'B000002', 2, '2025-11-21', '13:15:00', 22.00, 2, 'PENDIENTE'),
(3, 'B000003', 3, '2025-11-22', '13:30:00', 15.50, 3, 'ANULADO'),
(4, 'B000004', 4, '2025-11-23', '13:45:00', 11.00, 1, 'CANCELADO'),
(5, 'B000005', 5, '2025-11-24', '14:15:00', 4.00, 2, 'PENDIENTE'),
(6, 'B000006', 6, '2025-11-25', '13:00:00', 10.00, 3, 'PENDIENTE'),
(7, 'B000007', 7, '2025-11-25', '13:20:00', 26.00, 1, 'PENDIENTE'),
(8, 'B000008', 8, '2025-11-26', '13:40:00', 19.50, 2, 'PENDIENTE'),
(9, 'B000009', 9, '2025-11-26', '13:55:00', 8.00, 3, 'PENDIENTE'),
(16, 'B000016', 11, '2025-11-28', '12:30:00', 38.00, 1, 'PENDIENTE'),
(17, 'B000017', 12, '2025-11-28', '12:50:00', 35.00, 2, 'PENDIENTE'),
(18, 'B000018', 13, '2025-11-28', '13:15:00', 38.50, 3, 'PENDIENTE'),
(19, 'B000019', 14, '2025-11-28', '13:35:00', 45.00, 1, 'PENDIENTE'),
(20, 'B000020', 15, '2025-11-28', '14:00:00', 54.00, 2, 'PENDIENTE'),
(10, 'B000010', 10, '2025-11-26', '14:10:00', 6.50, 1, 'PENDIENTE');

UPDATE Empleados 
SET contraseña = '$2a$10$A.3S60/CJU.YjX2A/vNyU.YOAISwCwkAs/ELgR9DpBJ36jzbLni5q' 
WHERE idEmpleado IN (1, 2, 3, 4, 5, 6);




