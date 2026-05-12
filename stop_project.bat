@echo off
title Stop PropertyHub
echo -------------------------------------------
echo    STOPPING ALL PROPERTYHUB SERVICES       
echo -------------------------------------------

echo.
echo [1/2] Killing Java processes (Spring Boot)...
taskkill /F /IM java.exe /T 2>nul

echo.
echo [2/2] Killing Node processes (Frontend)...
taskkill /F /IM node.exe /T 2>nul

echo.
echo -------------------------------------------
echo ✅ All services have been stopped.
echo -------------------------------------------
pause
