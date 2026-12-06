# TechShop

## Descripción del proyecto

TechShop es una aplicación web desarrollada con Spring Boot que permite gestionar una tienda de productos tecnológicos.

El proyecto forma parte del portafolio académico y aplica conceptos de desarrollo de aplicaciones web, programación orientada a objetos, persistencia de datos y seguridad.

## Tecnologías utilizadas

- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Spring Security
- Thymeleaf
- HTML5
- CSS3
- JavaScript
- Bootstrap
- MySQL
- Maven
- Git y GitHub

## Funcionalidades

La aplicación incluye funcionalidades para la administración de una tienda virtual, entre ellas:

- Gestión de productos.
- Gestión de categorías.
- Registro y consulta de información.
- Operaciones CRUD.
- Almacenamiento de información en una base de datos MySQL.
- Carga y visualización de imágenes de productos.
- Validación de formularios.
- Configuración de seguridad y autenticación.
- Interfaz web desarrollada con Thymeleaf.

## Estructura del proyecto

El proyecto está organizado siguiendo una estructura basada en capas para facilitar el mantenimiento y la separación de responsabilidades.

```text
portafolio_DanielaA/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── portafolio_DanielaA/
│       │       ├── controller/
│       │       ├── domain/
│       │       ├── repository/
│       │       ├── service/
│       │       ├── config/
│       │       └── PortafolioApplication.java
│       │
│       └── resources/
│           ├── static/
│           ├── templates/
│           └── application.properties
│
├── uploads/
├── techshop.sql
├── pom.xml
└── README.md
```

## Base de datos

La aplicación utiliza MySQL para almacenar la información.

El archivo `techshop.sql` contiene el script de la base de datos utilizado en el proyecto.

Para utilizar la aplicación, se debe crear la base de datos e importar el archivo SQL correspondiente.

## Instalación y ejecución

1. Clonar o descargar el repositorio.
2. Abrir el proyecto en NetBeans o en un IDE compatible con Maven.
3. Configurar la conexión a MySQL.
4. Importar el archivo `techshop.sql`.
5. Configurar las variables de entorno necesarias para la conexión.
6. Ejecutar el proyecto desde la clase principal de Spring Boot.

## Configuración

Las credenciales de conexión a la base de datos y del servicio de correo deben configurarse mediante variables de entorno.

No se deben publicar contraseñas ni datos privados en el repositorio.

## Autora

Daniela Alfaro

Proyecto académico de Ingeniería en Sistemas de Computación.
