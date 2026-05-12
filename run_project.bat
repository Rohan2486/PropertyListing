@echo off
title PropertyHub Runner
echo -------------------------------------------
echo    PROPERTYHUB MICROSERVICES RUNNER        
echo -------------------------------------------

echo.
echo [1/5] Building all modules...
call mvn clean install -DskipTests

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ❌ Build failed!
    pause
    exit /b %ERRORLEVEL%
)

echo.
echo [2/5] Launching backend services...

start "Property-Service" cmd /k "cd property-service && mvn spring-boot:run"
start "User-Service" cmd /k "cd user-service && mvn spring-boot:run"

echo Waiting for backends...
timeout /t 10 /nobreak > nul

echo.
echo [3/5] Starting API Gateway...
start "API-Gateway" cmd /k "cd api-gateway && mvn spring-boot:run"

echo.
echo [4/5] Starting Frontend...
start "Frontend" cmd /k "cd frontend && npx -y serve -p 3000 ."

echo.
echo -------------------------------------------
echo 🎉 All services are launching!
echo -------------------------------------------
echo Frontend:     http://localhost:3000
echo API Gateway:  http://localhost:8080
echo.
echo Keep the new windows open.
pause
