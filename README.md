# Proyecto Intermodular II — Gestión de Clínica Dental (v2.0)

Aplicación de escritorio desarrollada en **Java 25**, **Spring Boot 4.2.0**, **Spring Data JPA (Hibernate)**, **JavaFX 25** y **MySQL** bajo arquitectura MVC.

## Requisitos previos e instalación

1. Iniciar **MySQL** (por ejemplo, desde el panel de control de **XAMPP**).
2. Importar el script de base de datos situado en:
   `src/main/resources/clinica_victorrivera.sql`
3. Verificar la conexión en `src/main/resources/application.properties` (por defecto `root` sin contraseña en `localhost:3306/clinica_victorrivera`).

## Cómo ejecutar la aplicación

Ejecutar la clase principal **`Lanzador.java`** (`com.clinica.es.proyecto_riveralopez_victor.Lanzador`) como *Java Application* desde Eclipse.

## Credenciales de prueba (v2.0)

| Rol | Usuario | Contraseña | Origen |
| :--- | :--- | :--- | :--- |
| Administrador | `admin` | `admin` | `application.properties` |
| Secretariado | `camila` | `cam1las` | MySQL (`empleado`) |
| Enfermería | `patrigc` | `patri` | MySQL (`empleado`) |
| Cirugía | `carlosm` | `carlos123` | MySQL (`empleado`) |