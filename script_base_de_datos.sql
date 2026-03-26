-- ============================================================
-- SCRIPT DE BASE DE DATOS - ACTIVIDAD 3
-- Sistema de Gestión Empresarial
-- Autor: Carolina Velasquez
-- ============================================================

-- Eliminar base de datos si existe (opcional - descomentar si se necesita)
-- DROP DATABASE IF EXISTS gestion_empresarial;

-- Crear base de datos
CREATE DATABASE IF NOT EXISTS gestion_empresarial 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

-- Usar la base de datos
USE gestion_empresarial;


CREATE TABLE IF NOT EXISTS historial_auditoria (
    id INT AUTO_INCREMENT PRIMARY KEY,
    accion VARCHAR(500) NOT NULL COMMENT 'Descripción de la acción realizada',
    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT 'Fecha y hora de la acción',
    usuario VARCHAR(100) DEFAULT 'Sistema' COMMENT 'Usuario que realizó la acción',
    INDEX idx_fecha (fecha),
    INDEX idx_usuario (usuario)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci 
COMMENT='Tabla de auditoría del sistema - Actividad 3 POO';


-- ============================================================
-- CONSULTAS DE VERIFICACIÓN
-- ============================================================

-- Verificar que la tabla fue creada
   SELECT * FROM historial_auditoria;

-- Verificar estructura de la tabla
   DESCRIBE historial_auditoria;

-- Contar registros
 SELECT COUNT(*) as total_registros FROM historial_auditoria;

-- ============================================================
-- MENSAJE DE CONFIRMACIÓN
-- ============================================================

SELECT 'Base de datos gestion_empresarial creada exitosamente' as ESTADO,
       'Tabla historial_auditoria lista para usar' as MENSAJE,
       COUNT(*) as REGISTROS_EXISTENTES 
FROM historial_auditoria;