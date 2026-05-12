# 🚀 PropertyHub Project Runner
# This script builds and starts all microservices for the Property platform.

Write-Host "-------------------------------------------" -ForegroundColor Cyan
Write-Host "   PROPERTYHUB MICROSERVICES RUNNER        " -ForegroundColor Cyan
Write-Host "-------------------------------------------" -ForegroundColor Cyan

# Step 1: Build the entire project
Write-Host "`n[1/5] Building all modules with Maven..." -ForegroundColor Yellow
mvn clean install -DskipTests

if ($LASTEXITCODE -ne 0) {
    Write-Host "`n❌ Build failed! Please check the errors above." -ForegroundColor Red
    exit $LASTEXITCODE
}

# Function to start a service in a new window
function Start-ServiceWindow {
    param($Name, $Folder, $Port)
    Write-Host "Starting $Name on port $Port..." -ForegroundColor Green
    Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd $Folder; `$Host.UI.RawUI.WindowTitle = '$Name'; mvn spring-boot:run"
}

# Step 2: Start Services
Write-Host "`n[2/5] Launching backend services..." -ForegroundColor Yellow

# Start Property Service
Start-ServiceWindow "Property-Service" ".\property-service" 8081

# Start User Service
Start-ServiceWindow "User-Service" ".\user-service" 8082

# Wait a few seconds for backends to initialize before gateway
Write-Host "Waiting for backends to initialize..."
Start-Sleep -Seconds 10

# Start API Gateway
Start-ServiceWindow "API-Gateway" ".\api-gateway" 8080

# Step 3: Start Frontend
Write-Host "`n[3/5] Starting Frontend..." -ForegroundColor Yellow
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd .\frontend; `$Host.UI.RawUI.WindowTitle = 'Frontend'; npx -y serve -p 3000 ."

Write-Host "`n-------------------------------------------" -ForegroundColor Cyan
Write-Host "🎉 All services are launching!" -ForegroundColor Green
Write-Host "-------------------------------------------" -ForegroundColor Cyan
Write-Host "Frontend:     http://localhost:3000"
Write-Host "API Gateway:  http://localhost:8080"
Write-Host "Property Svc: http://localhost:8081"
Write-Host "User Svc:     http://localhost:8082"
Write-Host "`nKeep the windows open to keep the services running."
