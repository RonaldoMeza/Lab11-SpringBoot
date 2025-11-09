@echo off
chcp 65001 >nul
echo.
echo ============================================
echo 🔨 COMPILANDO PROYECTO
echo ============================================
echo.

call mvnw.cmd clean install

echo.
echo ✅ Compilación completa
echo.
pause
