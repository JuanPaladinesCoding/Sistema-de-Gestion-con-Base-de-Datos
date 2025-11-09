#  Sistema de Gestión Empresarial Básico

Aplicación de escritorio desarrollada en **Java (Swing + SQLite)** que permite gestionar los recursos básicos de una empresa.  
Incluye módulos para **Clientes, Empleados, Productos y Facturas**, con control de stock y operaciones CRUD con borrado lógico.

---

##  Características principales

-  Registro, modificación y eliminación lógica de clientes, empleados y productos.  
-  Creación de facturas con control automático de stock.  
-  Actualización automática del inventario tras registrar una venta.  
- Base de datos local SQLite autogenerada al ejecutar el sistema.  
-  Arquitectura MVC: separación de entidades, lógica y vistas.  
-  Interfaz gráfica creada con **NetBeans GUI Builder**.

---

## ️ Tecnologías utilizadas

| Tecnología | Descripción |
|-------------|--------------|
| Java 17+ | Lenguaje de programación principal |
| Swing | Librería para interfaces gráficas |
| SQLite | Base de datos embebida |
| NetBeans IDE | Entorno de desarrollo usado |

---

##  Estructura del proyecto
Proyecto base/
├── src/
│ ├── Conexion/ # Clase para conexión SQLite
│ ├── DAO/ # Clases DAO (ClienteDAO, EmpleadoDAO, ProductoDAO, FacturaDAO...)
│ ├── Entidades/ # Modelos de datos (Cliente, Empleado, Producto, Factura...)
│ ├── Logico/ # Clases de lógica o control adicional
│ ├── Validaciones/ # Validaciones de datos
│ └── Visual/ # Formularios Swing (VentanaCliente, VentanaProducto, etc.)
├── data/
│ └── sistema.db # Base de datos SQLite (se genera automáticamente)
└── README.md

---

## ️ Cómo ejecutar

1. Abre el proyecto en **NetBeans IDE**
2. Verifica que tienes instalado **Java 17 o superior**
3. Ejecuta el archivo `Principal.java`
4. La base de datos `data/sistema.db` se creará automáticamente si no existe

---

##  Módulos disponibles

| Módulo | Funcionalidad principal |
|---------|--------------------------|
| **Clientes** | CRUD con borrado lógico |
| **Empleados** | Registro de empleados con cargos |
| **Productos** | Control de stock y gestión de inventario |
| **Facturas** | Creación de facturas y actualización automática del stock |

---

##  Autor

**Juan Paladines**  
 [teamfort540@gmail.com]
[https://github.com/JuanPaladinesCoding](https://github.com/JuanPaladinesCoding)

---

## ? Licencia

Este proyecto es de uso libre para fines académicos o personales.  
Si lo usas o lo adaptas, agradece con una mención al autor original.


