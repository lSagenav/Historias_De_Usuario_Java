CREATE DATABASE IF NOT EXISTS corporate_talent_hub;
USE corporate_talent_hub;

CREATE TABLE IF NOT EXISTS empleados (
    id_unico VARCHAR(20) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    edad INT NOT NULL,
    genero CHAR(1) NOT NULL,
    antiguedad TINYINT NOT NULL,
    id_empleado SMALLINT NOT NULL,
    salario_base BIGINT NOT NULL,
    bono_mensual FLOAT NOT NULL,
    puntaje_test DOUBLE NOT NULL,
    es_activo BOOLEAN NOT NULL,
    id_sede INT NOT NULL,
    rol VARCHAR(30) NOT NULL,
    lenguaje_principal VARCHAR(50),
    presupuesto_mensual DOUBLE,
    correo_corporativo VARCHAR(120)
);
