CREATE DATABASE estacionamiento_central;

USE estacionamiento_central;

CREATE TABLE estacionamiento_central.vehiculo(
id_vehiculo INT AUTO_INCREMENT PRIMARY KEY,
patente VARCHAR(6) NOT NULL UNIQUE,
marca VARCHAR(50) NOT NULL,
modelo VARCHAR(50) NOT NULL,
color VARCHAR(30) NOT NULL,
anio_fabricacion INT NOT NULL,
fecha_ingreso DATE NOT NULL,
deja_llaves BOOLEAN NOT NULL,
estado VARCHAR(20) NOT NULL,
rut_propietario VARCHAR(10) NOT NULL,
nombre_propietario VARCHAR(100) NOT NULL,
telefono_propietario VARCHAR(9) NOT NULL,
tipo VARCHAR(20) NOT NULL,
puertas INT NULL,
tamano VARCHAR(20) NULL,
cilindrada INT NULL,
tipo_moto VARCHAR(20) NULL
);

INSERT INTO estacionamiento_central.vehiculo VALUES(NULL,'GHTK34', 'Toyota', 'Yaris', 'Gris', 2021, '2026-12-01', TRUE, 'Ingresado', '11111111-1', 'Carlos Mendoza', '987654321', 'AUTO', 4, 'Sedán', NULL, NULL);
INSERT INTO estacionamiento_central.vehiculo VALUES(NULL,'WXYZ90', 'Hyundai', 'Tucson', 'Blanco', 2023, '2026-12-02', FALSE, 'Por retirar', '11111111-1', 'Carlos Mendoza', '987654321', 'AUTO', 5, 'SUV', NULL, NULL);
INSERT INTO estacionamiento_central.vehiculo VALUES(NULL,'HJK56', 'Yamaha', 'MT-03', 'Negro', 2022, '2026-12-03', TRUE, 'Ingresado', '22222222-2', 'Valentina Rojas', '912345678', 'MOTO', NULL, NULL, 321, 'Deportiva');
INSERT INTO estacionamiento_central.vehiculo VALUES(NULL,'MNP21', 'Honda', 'Navi', 'Rojo', 2020, '2026-12-01', FALSE, 'Retirado', '22222222-2', 'Valentina Rojas', '912345678', 'MOTO', NULL, NULL, 110, 'Scooter');