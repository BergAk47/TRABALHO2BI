@echo off
REM Roda o projeto no PC (sem Docker): sobe o MySQL do projeto na porta 3307 e depois a aplicacao.
set MYSQL_BIN=C:\Program Files\MySQL\MySQL Server 8.0\bin

netstat -an | find ":3307" | find "LISTENING" >nul
if errorlevel 1 (
    echo Iniciando o MySQL do projeto na porta 3307...
    start "MySQL do projeto" /min "%MYSQL_BIN%\mysqld.exe" --datadir="C:\Users\Alex\mysql-aula\data" --port=3307 --mysqlx=OFF --console
    timeout /t 8 /nobreak >nul
)

cd /d "%~dp0"
echo Abrindo a aplicacao em http://localhost:8080/clientes  (Ctrl+C para parar)
call mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=local
