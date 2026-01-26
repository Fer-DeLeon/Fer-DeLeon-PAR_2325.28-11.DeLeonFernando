🎬 Sistema de Gestión de Cine - Java

Proyecto desarrollado para el Segundo Parcial de Programación II (UTN Avellaneda).

Este sistema es una aplicación de escritorio integral diseñada para la gestión de ventas de entradas, permitiendo la interacción entre clientes y la administración de salas en tiempo real.


🏗️ Arquitectura y Patrones de Diseño

El proyecto fue implementado bajo el patrón MVC (Modelo-Vista-Controlador) para garantizar una separación clara de responsabilidades:

- Modelo: Gestión de la lógica de negocio y entidades como Cliente, Sala, Butaca y Entrada.

- Vista: Interfaz gráfica desarrollada con JavaFX, permitiendo una experiencia de usuario intuitiva.

- Controlador: Orquestación de la lógica de login, navegación entre pantallas y el proceso de compra.


🛠️ Funcionalidades Principales

- Gestión de Usuarios: Sistema de registro e inicio de sesión para clientes.

- Visualización de Salas: Interfaz visual para ver el estado de butacas (libres/ocupadas) mediante una matriz interactiva.

- Proceso de Compra: Selección de películas, butacas y confirmación de entradas.

- Persistencia de Datos: Implementación de Serialización de objetos para guardar y recuperar el estado completo del cine (salas y clientes) al cerrar y abrir la aplicación.


💻 Tecnologías Utilizadas

- Lenguaje: Java.

- Interfaz Gráfica: JavaFX.

- Persistencia: Serialización nativa de Java (cine.ser).

- Entorno: NetBeans
