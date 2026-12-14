-- Base de datos de ejemplo: EMPLEADOS y DEPARTAMENTOS
-- Compatible con SQLite y MariaDB. Ejecutar en una base de datos vacía.
-- En SQLite, activar antes las claves ajenas: PRAGMA foreign_keys = ON;
-- En MariaDB, seleccionar previamente la base de datos deseada.

-- 1. Creación de tablas
CREATE TABLE DEPARTAMENTOS (
                               DEPT_NO INTEGER PRIMARY KEY,
                               DNOMBRE VARCHAR(15),
                               LOC VARCHAR(15)
);

CREATE TABLE EMPLEADOS (
                           EMP_NO INTEGER PRIMARY KEY,
                           APELLIDO VARCHAR(10),
                           OFICIO VARCHAR(10),
                           DIR INTEGER,
                           FECHA_ALT DATE,
                           SALARIO DECIMAL(10,2),
                           COMISION DECIMAL(10,2),
                           DEPT_NO INTEGER,
                           FOREIGN KEY (DEPT_NO) REFERENCES DEPARTAMENTOS (DEPT_NO)
);

-- 2. Datos de departamentos
INSERT INTO DEPARTAMENTOS (DEPT_NO, DNOMBRE, LOC) VALUES
                                                      (10, 'DIRECCION',     'VITORIA'),
                                                      (20, 'INFORMATICA',   'VITORIA'),
                                                      (30, 'VENTAS',       'BILBAO'),
                                                      (40, 'CONTABILIDAD', 'DONOSTIA'),
                                                      (50, 'LOGISTICA',    'PAMPLONA'),
                                                      (60, 'MARKETING',    'BILBAO');

-- 3. Datos de empleados
-- DIR: número del empleado que actúa como superior directo.
-- SALARIO: salario bruto mensual en euros.
-- COMISION: comisión mensual en euros; NULL indica que no aplica.
-- Se insertan primero los responsables y después sus subordinados.
INSERT INTO EMPLEADOS
(EMP_NO, APELLIDO, OFICIO, DIR, FECHA_ALT, SALARIO, COMISION, DEPT_NO)
VALUES
    (1001, 'GARCIA',            'DIRECTOR',  NULL, '2014-02-10', 4800.00, NULL,   10),
    (1002, 'AGUIRRE',           'JEFE',      1001, '2016-09-01', 3400.00, NULL,   20),
    (1003, 'LOPEZ',             'JEFE',      1001, '2017-03-15', 3200.00, 650.00, 30),
    (1004, 'MARTIN',            'JEFE',      1001, '2015-06-22', 3100.00, NULL,   40),
    (1005, 'ETXEBERRIA',        'JEFE',      1001, '2018-01-08', 2950.00, NULL,   50),
    (1006, 'RUIZ',              'SECRETARIO',1001, '2021-11-02', 1850.00, NULL,   10),
    (1007, 'SANCHEZ',           'ANALISTA',  1002, '2019-04-15', 2650.00, NULL,   20),
    (1008, 'URIBE',             'TECNICO',   1002, '2022-09-12', 2100.00, NULL,   20),
    (1009, 'PEREZ DE MENDIOLA', 'PROGRAMAD', 1002, '2020-05-04', 2500.00, NULL,   20),
    (1010, 'MENDIOLA',          'TECNICO',   1002, '2024-02-19', 1950.00, NULL,   20),
    (1011, 'GOMEZ',             'COMERCIAL', 1003, '2019-07-01', 1800.00, 420.00, 30),
    (1012, 'ALONSO',            'COMERCIAL', 1003, '2021-03-08', 1750.00, 280.00, 30),
    (1013, 'ARANA',             'COMERCIAL', 1003, '2023-10-16', 1750.00,   0.00, 30),
    (1014, 'NAVARRO',           'COMERCIAL', 1003, '2020-08-24', 1900.00, 510.00, 30),
    (1015, 'ORTIZ',             'AUXILIAR',  1003, '2024-06-03', 1600.00, NULL,   30),
    (1016, 'DIAZ',              'CONTABLE',  1004, '2018-11-05', 2400.00, NULL,   40),
    (1017, 'ROMERO',            'CONTABLE',  1004, '2022-01-17', 2200.00, NULL,   40),
    (1018, 'GIL',               'AUXILIAR',  1004, '2025-02-03', 1550.00, NULL,   40),
    (1019, 'IBANEZ',            'ALMACENERO',1005, '2020-10-05', 1800.00, NULL,   50),
    (1020, 'SERRANO',           'REPARTIDOR',1005, '2023-05-08', 1700.00, NULL,   50),
    (1021, 'MOLINA',            'ALMACENERO',1005, '2025-01-13', 1650.00, NULL,   50),
    (1022, 'SOTO',              'REPARTIDOR',1005, '2022-04-04', 1750.00, NULL,   50);

-- El departamento 60 está pendiente de incorporar personal.