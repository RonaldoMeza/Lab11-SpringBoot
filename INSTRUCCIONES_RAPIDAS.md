# ⚡ Instrucciones Rápidas de Ejecución

## 🚀 Inicio Rápido (3 pasos)

### 1️⃣ Abrir Terminal en el directorio del proyecto

```powershell
cd "J:\_________CICLO 4 TECSUP\SEMANA__11\Desarrollo de Aplicaciones Web\LAB11-DAW"
```

### 2️⃣ Ejecutar la aplicación

```powershell
.\mvnw.cmd spring-boot:run
```

Espera a ver este mensaje:
```
Started PrjCrudSpringBootApplication in X.XXX seconds
```

### 3️⃣ Abrir el navegador

Ir a: **http://localhost:8086/**

---

## 🔐 CREDENCIALES DE ACCESO

### 🌐 Para la Aplicación Web

**Opción 1 - Usuario Admin:**
```
Username: admin
Password: 56789
```

**Opción 2 - Usuario Ronaldo:**
```
Username: ronaldo
Password: 56789
```

### 💾 Para la Consola H2 (Base de Datos)

URL: **http://localhost:8086/h2-console**

```
JDBC URL: jdbc:h2:mem:escueladb
Username: tecsup
Password: 1234
```

---

## 🎯 URLs Importantes

| Función | URL |
|---------|-----|
| Página principal | http://localhost:8086/ |
| Lista de cursos | http://localhost:8086/cursos/listar |
| Exportar a PDF | http://localhost:8086/cursos/listar.pdf |
| Exportar a Excel | http://localhost:8086/cursos/listar.xlsx |
| Consola H2 | http://localhost:8086/h2-console |

---

## ✅ Verificación Automática de Credenciales

Al iniciar la aplicación, verás las credenciales en la consola:

```
==============================================
🔐 VERIFICANDO CREDENCIALES DE USUARIOS
==============================================

Usuario: RONALDO
✅ Password: 56789

Usuario: ADMIN
✅ Password: 56789
==============================================
```

2. **Ver/Cambiar contraseñas**:
   - Ejecuta: `java -cp target/classes com.tecsup.demo.utils.PasswordGenerator`
   - O usa el generador incluido en el proyecto

---

## 🛑 Detener la Aplicación

En la terminal donde está corriendo, presiona:
```
Ctrl + C
```

---

## 🐛 Solución Rápida de Problemas

### Puerto ocupado
```powershell
netstat -ano | findstr :8086
taskkill /PID [número_de_proceso] /F
```

### Recompilar desde cero
```powershell
.\mvnw.cmd clean install
.\mvnw.cmd spring-boot:run
```

### Ver logs de error
Los errores aparecen en la terminal donde ejecutaste `spring-boot:run`

---

## ✅ Verificación de Funcionamiento

1. ✅ Aplicación inicia sin errores
2. ✅ Puedo acceder a http://localhost:8086/
3. ✅ Aparece formulario de login
4. ✅ Puedo iniciar sesión con admin/12345
5. ✅ Puedo ver la lista de cursos
6. ✅ Puedo acceder a H2 Console

Si todos los puntos funcionan: **¡TODO ESTÁ CORRECTO!** ✨
