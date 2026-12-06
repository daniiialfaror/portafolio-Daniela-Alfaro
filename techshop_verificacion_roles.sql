-- TechShop: verificación no destructiva y roles de las semanas 9-13.
-- Ejecutar sobre la base techshop ya existente en Aiven.
-- NO elimina ni recrea tablas ni datos.
USE techshop;

-- Asegura que existan los tres roles usados por Spring Security.
-- Si ya existen, INSERT IGNORE no duplica los registros (requiere UNIQUE en rol.nombre).
INSERT IGNORE INTO rol (nombre) VALUES ('ADMIN'), ('VENDEDOR'), ('USUARIO');

-- Verificar las tablas requeridas por el proyecto.
SHOW TABLES;

-- Verificar roles registrados.
SELECT id_rol, nombre FROM rol ORDER BY id_rol;

-- Verificar que las tablas de relación y venta estén disponibles.
SELECT COUNT(*) AS usuarios FROM usuario;
SELECT COUNT(*) AS asignaciones_roles FROM usuario_rol;
SELECT COUNT(*) AS facturas FROM factura;
SELECT COUNT(*) AS ventas FROM venta;
SELECT COUNT(*) AS constantes FROM constante;
