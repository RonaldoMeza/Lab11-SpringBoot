@echo off
chcp 65001 >nul
echo.
echo ============================================
echo 🚀 EJECUTANDO APLICACIÓN SPRING BOOT
echo ============================================
echo.
echo 📍 Puerto: 8086
echo 🌐 URL: http://localhost:8086/
echo.
echo 🔍 Verificando si el puerto está ocupado...

:: Verificar si el puerto 8086 está en uso
for /f "tokens=5" %%a in ('netstat -ano ^| findstr :8086 ^| findstr LISTENING') do (
    echo ⚠️  Puerto 8086 ocupado por proceso %%a
    echo 🔄 Liberando puerto...
    taskkill /PID %%a /F >nul 2>&1
    timeout /t 2 >nul
)

echo ✅ Puerto 8086 disponible
echo.
echo ⏳ Compilando y ejecutando...
echo.
echo ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
echo CREDENCIALES:
echo   Usuario: admin
echo   Password: 56789
echo.
echo   Consola H2: http://localhost:8086/h2-console
echo   DB User: tecsup / 1234
echo ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
echo.

call mvnw.cmd spring-boot:run

pause
