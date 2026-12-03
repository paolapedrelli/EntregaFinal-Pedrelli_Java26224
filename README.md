# TP Final - Gestión de Productos y Pedidos

Este proyecto lo realicé como trabajo práctico final del curso de Back End - Java. 
Es una aplicación para gestionar productos y pedidos, utilizando Spring Boot y una base de datos MySQL.

## Tecnologías utilizadas

- Java 17
- Spring Boot
- Maven
- MySQL
- Spring Data JPA

## Funcionalidades

- Agregar, listar, buscar, modificar y eliminar productos.
- Validar los datos de los productos.
- Crear pedidos.
- Agregar productos a los pedidos.
- Calcular el total de los pedidos.
- Confirmar pedidos.
- Actualizar el stock al confirmar un pedido.
- Guardar los datos en la base de datos.

## Organización del proyecto

El proyecto está organizado en paquetes:

- `controller`: controla las solicitudes.
- `service`: contiene la lógica del sistema.
- `repository`: trabaja con la base de datos.
- `model`: contiene las clases del proyecto.
- `exception`: manejo de errores.
- `util`: validaciones y utilidades.

## Base de datos

Se utiliza MySQL. La base de datos se llama `entrega_final_java`.

## Cómo ejecutar el proyecto

Para ejecutar la aplicación se utiliza Maven desde la terminal:

```bash
mvn spring-boot:run
```

La aplicación se ejecuta en `http://localhost:8080`.

## Autor

Paola Alejandra Pedrelli
Trabajo práctico final de Java.