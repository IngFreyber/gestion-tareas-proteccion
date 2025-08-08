# 📋 Proyecto: Gestión de Tareas

****IMPORTANTE***
Se realizó el último ajuste con la API funcionando correctamente. También se desplegó en Render utilizando Docker para crear la imagen y subirla.
Estos cambios se hicieron después de la hora de entrega, pero quise completar la prueba para dejarla completamente funcional.
url del Api, No sé por que el link solo funciona cuando lo copias y lo pegas en la web, de igual forma dejo un link en el cual se demuestra el correcto funcionamiendo cuando ya fue desplegado en el servidor.
video prueba: https://jam.dev/c/9489aa46-dcc5-4586-800c-d41bc45c22b2
URL: https://gestion-tareas-1-0.onrender.com/swagger-ui/index.html#/api/v1
-----

Aplicación web para la gestión y asignación de tareas, desarrollada con **React** en el frontend y **Spring Boot** en el backend.  
El sistema utiliza **JWT (JSON Web Tokens)** para autenticación y autorización, y persiste la información en una base de datos en memoria **H2**.

---

## 🚀 Tecnologías utilizadas

### **Frontend**
- ⚛️ React  
- 🎨 CSS 
- 📦 Axios (para consumo de API)

### **Backend**
- ☕ Spring Boot 3  
- 🔐 Spring Security con JWT  
- 🗄️ Base de datos H2 (en memoria)  
- 🛠️ JPA / Hibernate  

---

## 🔑 Características principales
- **Registro y autenticación de usuarios** con encriptación de contraseñas (BCrypt).  
- **Inicio de sesión con JWT** y asignación de roles (`adm`, `user`).  
- **Gestión de tareas**: crear, listar, actualizar y eliminar tareas.  
- **Autorización por roles**:
  - `adm`: crear, editar, eliminar y asignar tareas.
  - `user`: ver y actualizar sus tareas asignadas.
- **Swagger UI** para documentación y pruebas de la API.  
- **Base de datos H2** para almacenamiento en memoria, accesible vía `/h2-console`.

----

## ⚙️ Configuración y ejecución

### **Backend**
1. Clonar el repositorio.
2. Importar el proyecto como **Maven Project**.
