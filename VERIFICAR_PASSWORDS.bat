@echo off
chcp 65001 >nul
echo.
echo ============================================
echo 🔐 VERIFICADOR DE CONTRASEÑAS BCRYPT
echo ============================================
echo.
echo Compilando utilidad...
echo.

call mvnw.cmd compile

echo.
echo Ejecutando verificador de contraseñas...
echo.

call mvnw.cmd exec:java -Dexec.mainClass="com.tecsup.demo.utils.PasswordGenerator"

echo.
pause
