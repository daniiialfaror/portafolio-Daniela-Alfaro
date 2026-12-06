# TechShop — proyecto Maven / Spring Boot

Proyecto existente conservado con su nombre `portafolio_DanielaA`. La base de datos Aiven se mantiene como la conexión configurada en el proyecto original.

## Funcionalidades incorporadas

- Relación JPA `Producto`–`Categoria` con `@ManyToOne` y `@OneToMany` (Semana 6).
- Consulta de productos por rango de precio mediante consulta derivada, JPQL y SQL nativo (Semana 8).
- Spring Security con autenticación desde la tabla `usuario` y permisos por roles `ADMIN`, `VENDEDOR` y `USUARIO` (Semanas 9–10).
- CRUD de usuarios y asignación de rol desde el formulario de administración (Semana 11).
- Carrito de compras en sesión, actualización de cantidades, confirmación de compra, creación de factura/ventas y rebajo de existencias (Semana 12).
- CRUD de constantes y mantenimiento de roles (Semana 13).
- Integración opcional con Firebase Storage para subir imágenes de productos y categorías; cuando Firebase no está configurado, se conserva el almacenamiento local original.

## Abrir en NetBeans

1. Descomprimir el ZIP.
2. En NetBeans seleccionar **File > Open Project** y abrir la carpeta `portafolio_DanielaA` (la que contiene `pom.xml`).
3. Esperar a que Maven descargue las dependencias.
4. Ejecutar `PortafolioApplication.java`.
5. Abrir `http://localhost:8080`.

## Aiven

La configuración de Aiven se conserva en `src/main/resources/application.properties`. No ejecutar scripts que eliminen o recreen la base de datos. El archivo `techshop_verificacion_roles.sql` es no destructivo y únicamente asegura los roles y muestra verificaciones.

**Seguridad:** el ZIP original incluía una contraseña de Aiven en texto plano. Debe rotarse en Aiven y luego actualizarse en `application.properties` antes de compartir o publicar el ZIP. No subir contraseñas al repositorio Git.

## Firebase Storage

La integración queda preparada, pero para realizar subidas remotas se requiere el archivo privado de cuenta de servicio de Firebase, que no debe incluirse en el ZIP ni en Git.

Configurar las variables de entorno de ejecución:

- `FIREBASE_STORAGE_BUCKET`: nombre del bucket de Firebase Storage.
- `FIREBASE_SERVICE_ACCOUNT`: ruta local al JSON de cuenta de servicio descargado desde Firebase.

Si no se definen, las imágenes siguen guardándose en `uploads/productos` y `uploads/categorias`.

## Usuarios y roles

El inicio de sesión usa los registros de las tablas `usuario`, `rol` y `usuario_rol` existentes en Aiven. Ejecutar `techshop_verificacion_roles.sql` si faltan los roles. El administrador debe existir en la base de datos y tener asignado el rol `ADMIN`; el proyecto no crea ni cambia usuarios existentes automáticamente.

Las contraseñas deben estar cifradas con BCrypt para una configuración de producción. Si los registros actuales usan otro formato, revisar y migrar sus contraseñas antes de probar el inicio de sesión.

## Alcance de las instrucciones

Los PDF disponibles para este trabajo cubren Semana 4 (Firebase), Semana 5 (base del proyecto/Aiven), Semana 6 y Semanas 8–13. No se recibieron los PDF de Semana 7, Semana 14 ni Semana 15 en los archivos de esta conversación; por eso no se pueden afirmar funcionalidades específicas de esas semanas sin sus instrucciones.

## Pruebas de aceptación sugeridas

- Abrir el catálogo y revisar categorías y productos existentes en Aiven.
- Entrar con una cuenta con rol `ADMIN`: crear/editar productos, categorías, usuarios, roles y constantes.
- Entrar con rol `VENDEDOR`: consultar catálogo y no modificar inventario.
- Entrar con rol `USUARIO`: agregar productos al carrito, actualizar cantidades y confirmar una compra.
- Verificar en Aiven que la factura y sus ventas se guardaron y que las existencias bajaron.
- Probar consulta de precios seleccionando Derivada, JPQL y SQL nativo.
- Configurar Firebase y subir una imagen para comprobar la URL remota.
