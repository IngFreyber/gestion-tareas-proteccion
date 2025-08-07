# 📋 Proyecto: Gestión de Tareas

****IMPORTANTE***
Se realizó el último ajuste con la API funcionando correctamente. También se desplegó en Render utilizando Docker para crear la imagen y subirla.
Estos cambios se hicieron después de la hora de entrega, pero quise completar la prueba para dejarla completamente funcional.
url del Api.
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
3. Configurar el archivo `application.properties`:
   ```properties
   spring.datasource.url=jdbc:h2:mem:testdb
   spring.datasource.driverClassName=org.h2.Driver
   spring.datasource.username=sa
   spring.datasource.password=
   spring.jpa.hibernate.ddl-auto=update
   spring.h2.console.enabled=true
