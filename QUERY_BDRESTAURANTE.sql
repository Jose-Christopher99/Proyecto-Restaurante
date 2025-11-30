create database rinconcitochinchano;
use rinconcitochinchano;

create table Cliente (
idCliente int auto_increment primary key not null,
nroDoc varchar(12) unique not null,
tipoDoc varchar(3) not null,
nombre varchar(50) not null,
apellidoP varchar(25) not null,
apellidoM varchar(25) not null,
telefono varchar (9) null,
direccion varchar (50) null,
referencia varchar(50) null,
estado bit(1) default b'1'
);

create table Roles(
idRol int auto_increment primary key not null,
nombre varchar(15) not null,
estado bit(1) default b'1'
);

create table Empleados (
idEmpleado int auto_increment primary key not null,
nroDoc varchar(12) unique not null,
tipoDoc varchar(3) not null,
nombre varchar(50) not null,
apellidoP varchar(25) not null,
apellidoM varchar(25) not null,
telefono varchar(9) not null,
usuario varchar(10) unique not null,
contraseña varchar(255) not null,
idRol int not null,
estado bit(1) default b'1',
foreign key (idRol) references Roles(idRol) 
);

create table Categorias (
idCategoria int auto_increment primary key not null,
nombre varchar(10) not null,
estado bit(1) default b'1'
);

create table Productos (
idProducto int auto_increment primary key not null,
nombre varchar(50) not null,
stock tinyint null, 
precioUni decimal(5,2) not null,
imagen varchar(255) null,
idCategoria int not null,
descripcion text null,
estado bit(1) default b'1',
foreign key (idCategoria) references Categorias (idCategoria)
);

create table Mesas (
idMesa int auto_increment primary key not null,
numero tinyint unique not null,
disponibilidad varchar(10) null,
estado bit(1) default b'1'
);

create table Metodo_Pago(
idMetodo int auto_increment primary key not null,
tipoPago varchar(20) not null,
estado bit(1) default b'1'
);

create table Orden (
idOrden int auto_increment primary key not null,
idMesa int not null,
idEmpleado int not null,
fecha date not null,
hora time not null,
estado bit(1) default b'1',
foreign key (idMesa) references Mesas (idMesa),
foreign key (idEmpleado) references Empleados (idEmpleado)
);

create table Detalle_Orden(
idDetalle int auto_increment primary key not null,
idOrden int not null,
idProducto int not null,
cantidad tinyint not null,
descuento decimal(5,2) null,
subtotal decimal (5,2) not null,
estadoOrden varchar(15) not null,
estado bit(1) default b'1',
foreign key (idOrden) references Orden (idOrden),
foreign key (idProducto) references Productos (idProducto)
);

create table Facturacion (
idFacturacion int auto_increment primary key not null,
idOrden int not null,
comprobante varchar (7) not null,
idCliente int not null,
fechaEmision date not null,
horaEmision time not null,
MontoTotal decimal(6,2) not null,
idMetodo int not null,
estadoPago varchar(9),
estado bit(1) default b'1',
foreign key(idOrden) references Orden (idOrden),
foreign key(idCliente) references Cliente (idCliente),
foreign key(idMetodo) references Metodo_Pago (idMetodo)
);