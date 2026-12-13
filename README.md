# SIA - Proyecto 2: Aplicación Web con Spring Boot

Este proyecto consiste en una aplicación web desarrollada con **Spring Boot**, **Thymeleaf** y **SQL Server**, que consume la base de datos **AdventureWorks2022**. La aplicación incluye gestión de productos, ventas, reportes dinámicos con inteligencia artificial y está optimizada para su visualización en dispositivos móviles.

## Características Implementadas

*   **Gestión de Productos:** Listado y formulario para crear nuevos productos (con validación de duplicados y SQL nativo para columnas obligatorias).
*   **Gestión de Ventas:** 
    *   Listado detallado de ventas (`SalesOrderDetail`) con paginación.
    *   Listado de órdenes de venta (`SalesOrderHeader`) con paginación.
    *   Formulario para crear nuevas órdenes de venta.
*   **Reportes Dinámicos:** Filtros individuales y combinados por:
    *   Producto
    *   Cliente (con búsqueda remota vía AJAX usando Select2).
    *   Empleado (con búsqueda remota vía AJAX).
    *   Transportista.
    *   Intervalos de fechas.
*   **Integración con IA:** Generación de recomendaciones de ventas a partir de los reportes utilizando la API de Google Gemini (Modelo Flash).
*   **Aplicación Móvil (PWA):** La aplicación es una Progressive Web App (PWA), lo que permite instalarla en la pantalla de inicio del celular y utilizarla como una app nativa.
*   **Seguridad:** Uso de variables de entorno y perfiles (`application-local.properties`) para proteger credenciales de la base de datos y API Keys.

## 🛠️ Tecnologías Utilizadas

*   **Backend:** Java 17, Spring Boot 4.x, Spring Data JPA, Hibernate.
*   **Frontend:** Thymeleaf, Bootstrap 5, Select2, jQuery, FontAwesome.
*   **Base de Datos:** Microsoft SQL Server (AdventureWorks2022).
*   **Inteligencia Artificial:** Google Gemini API.
*   **Herramientas:** Maven, IntelliJ IDEA.

## Cómo ejecutar el proyecto localmente

1.  Clonar este repositorio.
2.  Asegúrarse de tener SQL Server instalado y la base de datos `AdventureWorks2022` restaurada.
3.  Crear un archivo llamado `application-local.properties` en la carpeta `src/main/resources/` y configurar credenciales:
    ```properties
    spring.datasource.username=TU_USUARIO
    spring.datasource.password=TU_PASSWORD
    gemini.api.key=TU_API_KEY_DE_GEMINI
4. EjecutaR la clase principal DemoApplication.java desde tu IDE.
5. Abrir navegador en http://localhost:8080.