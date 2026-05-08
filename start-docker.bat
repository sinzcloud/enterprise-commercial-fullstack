@echo off
docker compose up -d --build
echo.
echo Frontend: http://localhost:3000
echo Admin:    http://localhost:5173
echo Backend:  http://localhost:8080
echo Knife4j:  http://localhost:8080/doc.html
echo MinIO:    http://localhost:9001
echo.
pause
