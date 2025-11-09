# 🎓 Demo MVC con Spring Boot - Sistema de Gestión Escolar

## 📋 Descripción del Proyecto

Aplicación web desarrollada con Spring Boot que implementa un sistema CRUD para gestión escolar. El proyecto incluye:

- **Framework**: Spring Boot 3.5.6
- **Java Version**: 21
- **Base de Datos**: H2 (en memoria)
- **Seguridad**: Spring Security con autenticación BCrypt
- **Frontend**: Thymeleaf
- **Características adicionales**:
  - Exportación a PDF y Excel
  - Internacionalización (i18n)
  - AOP para logging
  - Validación de datos

---

## 🔐 Credenciales de Acceso

### Acceso a la Aplicación Web

La aplicación cuenta con 2 usuarios pre-configurados:

#### Usuario 1 - Ronaldo (ROLE_USER)
- **Username**: `ronaldo`
- **Password**: `56789`
- **Rol**: USER

#### Usuario 2 - Admin (ROLE_ADMIN + ROLE_USER)
- **Username**: `admin`
- **Password**: `56789`
- **Roles**: ADMIN, USER

> ⚠️ **Nota**: Las contraseñas están encriptadas con BCrypt en la base de datos. Al iniciar la aplicación, verás las credenciales en la consola. Si necesitas cambiar las contraseñas, consulta la sección "Cambiar Contraseñas" al final de este documento.

### Acceso a la Consola H2

Para acceder a la consola de administración de H2:

1. **URL**: `http://localhost:8086/h2-console`
2. **Credenciales**:
   - **JDBC URL**: `jdbc:h2:mem:escueladb`
   - **Username**: `tecsup`
   - **Password**: `1234`
   - **Driver Class**: `org.h2.Driver`

---

## 🚀 Requisitos Previos

Antes de ejecutar el proyecto, asegúrate de tener instalado:

- **Java JDK 21** o superior
  - Verificar: `java -version`
  - Descargar: [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) o [OpenJDK](https://adoptium.net/)

- **Maven 3.6+** (incluido en el proyecto como Maven Wrapper)
  - Verificar: `mvn -version`

- **Git** (para clonar el repositorio)
  - Verificar: `git --version`
  - Descargar: [Git](https://git-scm.com/downloads)

---

## 📥 Clonar y Configurar el Proyecto

### 1. Clonar el Repositorio

```bash
# Clona el repositorio
git clone https://github.com/RonaldoMeza/Lab11-SpringBoot.git

# Navega al directorio del proyecto
cd Lab11-SpringBoot
```

### 2. Estructura del Proyecto

```
Lab11-SpringBoot/
│
├── src/
│   ├── main/
│   │   ├── java/com/tecsup/demo/
│   │   │   ├── controllers/          # Controladores MVC
│   │   │   ├── domain/
│   │   │   │   ├── entities/         # Entidades JPA
│   │   │   │   └── persistence/      # Repositorios
│   │   │   ├── services/             # Capa de servicios
│   │   │   ├── handlers/             # Handlers de seguridad
│   │   │   ├── views/                # Exportación PDF/Excel
│   │   │   ├── aop/                  # Aspectos para logging
│   │   │   ├── MvcConfig.java        # Configuración MVC
│   │   │   ├── SpringSecurityConfig.java  # Configuración de seguridad
│   │   │   └── PrjCrudSpringBootApplication.java
│   │   │
│   │   └── resources/
│   │       ├── application.properties # Configuración principal
│   │       ├── import.sql            # Datos iniciales
│   │       ├── messages_es_ES.properties # Internacionalización
│   │       ├── static/               # Recursos estáticos (CSS, JS, imágenes)
│   │       └── templates/            # Plantillas Thymeleaf
│   │
│   └── test/                         # Tests unitarios
│
├── pom.xml                           # Dependencias Maven
├── mvnw                              # Maven Wrapper (Linux/Mac)
├── mvnw.cmd                          # Maven Wrapper (Windows)
└── README.md                         # Este archivo
```

---

## ▶️ Ejecutar el Proyecto

### Opción 1: Usando Maven Wrapper (Recomendado)

#### En Windows:
```powershell
# Compilar el proyecto
.\mvnw.cmd clean install

# Ejecutar la aplicación
.\mvnw.cmd spring-boot:run
```

#### En Linux/Mac:
```bash
# Dar permisos de ejecución
chmod +x mvnw

# Compilar el proyecto
./mvnw clean install

# Ejecutar la aplicación
./mvnw spring-boot:run
```

### Opción 2: Usando Maven instalado

```bash
# Compilar el proyecto
mvn clean install

# Ejecutar la aplicación
mvn spring-boot:run
```

### Opción 3: Ejecutar el JAR

```bash
# Compilar y empaquetar
mvn clean package

# Ejecutar el JAR generado
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

---

## 🌐 Acceder a la Aplicación

Una vez que la aplicación esté ejecutándose, verás en la consola:

```
Tomcat started on port(s): 8086 (http)
Started PrjCrudSpringBootApplication in X.XXX seconds
```

### URLs de Acceso:

1. **Página Principal**: `http://localhost:8086/`
2. **Consola H2**: `http://localhost:8086/h2-console`
3. **Lista de Cursos**: `http://localhost:8086/cursos/listar`
4. **Exportar PDF**: `http://localhost:8086/cursos/listar.pdf`
5. **Exportar Excel**: `http://localhost:8086/cursos/listar.xlsx`

> 🔒 **Importante**: Todas las rutas requieren autenticación. Usa las credenciales proporcionadas arriba.

---

## 🏗️ Tecnologías y Dependencias

### Core
- **Spring Boot 3.5.6**
- **Spring Data JPA** - Persistencia de datos
- **Spring Security** - Autenticación y autorización
- **Spring Web** - REST y MVC
- **Spring Validation** - Validación de datos

### Base de Datos
- **H2 Database** - Base de datos en memoria

### Frontend
- **Thymeleaf** - Motor de plantillas

### Otros
- **OpenPDF 1.3.22** - Generación de PDFs
- **Apache POI 3.17** - Generación de Excel
- **BCrypt** - Encriptación de contraseñas
- **Spring DevTools** - Hot reload en desarrollo

---

## 📊 Modelos de Datos

### 1. Usuario (users)
```java
- id: Long
- username: String (único, max 30)
- password: String (encriptado, max 60)
- enabled: Boolean
- roles: List<Role>
```

### 2. Role (authorities)
```java
- id: Long
- authority: String (ROLE_USER, ROLE_ADMIN)
- user_id: Long (FK a Usuario)
```

### 3. Curso (cursos)
```java
- id: Long
- nombre: String
- creditos: Integer
```

### 4. Alumno (alumnos)
```java
- id: Long
- nombre: String
- apellido: String
- email: String
```

### 5. Auditoria (auditoria)
```java
- id: Long
- fecha: Date
- accion: String
- descripcion: String
```

---

## 🔧 Configuración Personalizada

### Cambiar el Puerto

Edita `src/main/resources/application.properties`:

```properties
server.port = 8090  # Cambia 8086 por el puerto deseado
```

### Cambiar Idioma

Por defecto, la aplicación está en español. Para cambiar:

```properties
# En MvcConfig.java, línea 25
localeResolver.setDefaultLocale(new Locale("en", "US"));
```

O usa el parámetro `?lang=en` en la URL.

---

## 🔐 Cambiar Contraseñas

### Método 1: Modificar import.sql

1. Genera una nueva contraseña encriptada ejecutando este código Java:

```java
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GenerarPassword {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String password = "tu_nueva_contraseña";
        System.out.println(encoder.encode(password));
    }
}
```

2. Copia el hash generado y reemplázalo en `src/main/resources/import.sql`:

```sql
INSERT INTO users (username, password, enabled) VALUES ('admin', 'HASH_AQUI', 1);
```

### Método 2: Usar la aplicación principal

El archivo `PrjCrudSpringBootApplication.java` tiene un método que genera hashes. Modifica la línea 21 con tu contraseña:

```java
String password = "tu_contraseña";
```

Ejecuta la aplicación y copia el hash de la consola.

---

## 🧪 Verificar la Base de Datos

1. Accede a `http://localhost:8086/h2-console`
2. Conéctate con las credenciales de H2 (ver arriba)
3. Ejecuta estas consultas SQL:

```sql
-- Ver todos los usuarios
SELECT * FROM USERS;

-- Ver todos los roles
SELECT * FROM AUTHORITIES;

-- Ver usuarios con sus roles
SELECT u.username, a.authority 
FROM USERS u 
JOIN AUTHORITIES a ON u.id = a.user_id;

-- Ver todos los cursos
SELECT * FROM CURSOS;
```

---

## 🐛 Solución de Problemas

### Error: Puerto 8086 ya en uso

```bash
# Windows - Matar proceso en puerto 8086
netstat -ano | findstr :8086
taskkill /PID <PID> /F

# Linux/Mac
lsof -ti:8086 | xargs kill -9
```

O cambia el puerto en `application.properties`.

### Error: Java version incompatible

Asegúrate de tener Java 21:

```bash
java -version
# Debe mostrar: openjdk version "21" o similar
```

### Error: Maven no encontrado

Usa los scripts Maven Wrapper incluidos:
- Windows: `.\mvnw.cmd`
- Linux/Mac: `./mvnw`

### No puedo acceder a H2 Console

Verifica que:
1. `spring.h2.console.enabled = true` en `application.properties`
2. La aplicación esté ejecutándose
3. La URL sea exactamente: `http://localhost:8086/h2-console`

---

## 📝 Datos de Prueba

Al iniciar la aplicación, se cargan automáticamente:

- **3 cursos**:
  - Programmer (5 créditos)
  - Developer (5 créditos)
  - Expert (5 créditos)

- **2 usuarios**:
  - ronaldo (ROLE_USER)
  - admin (ROLE_ADMIN, ROLE_USER)

---

## Funcionalidades Principales

1. **CRUD de Cursos**
   - Listar, crear, editar y eliminar cursos
   - Exportar lista a PDF y Excel

2. **Autenticación y Autorización**
   - Login con Spring Security
   - Roles diferenciados (USER, ADMIN)

3. **Internacionalización**
   - Soporte para múltiples idiomas
   - Cambio dinámico con parámetro `?lang=es` o `?lang=en`

4. **Logging con AOP**
   - Registro automático de operaciones
   - Auditoría de acciones

5. **Exportación de Datos**
   - PDF personalizado con OpenPDF
   - Excel con Apache POI

---

## 📧 Contacto y Soporte

Para preguntas o problemas:
- Revisa la sección de "Solución de Problemas"
- Verifica los logs en la consola
- Consulta la documentación de [Spring Boot](https://spring.io/projects/spring-boot)

---

## 📄 Licencia

Este proyecto es parte del material educativo de TECSUP.

---

## ✅ Checklist de Inicio Rápido

- [ ] Java 21 instalado
- [ ] Repositorio clonado
- [ ] Ejecutar `mvnw clean install`
- [ ] Ejecutar `mvnw spring-boot:run`
- [ ] Abrir `http://localhost:8086/`
- [ ] Login con `admin` / `12345`
- [ ] Acceder a H2 Console con `tecsup` / `1234`
- [ ] Probar CRUD de cursos
- [ ] Exportar a PDF/Excel

---

**¡Listo! Tu aplicación Spring Boot está corriendo correctamente. 🚀**
