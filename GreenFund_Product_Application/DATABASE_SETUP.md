# Database and deployment setup

## Local development

The app connects using `DB_USER`, `DB_PASSWORD`, and `DB_URL`. For the bundled
local MariaDB instance, use:

```text
DB_URL=jdbc:mysql://127.0.0.1:3307/2026_product_db
```

Set the database username and password in your Windows user environment, not
in Java source or a committed `.env` file. Restart VS Code after changing
Windows environment variables.

Start MariaDB in one VS Code PowerShell terminal:

```powershell
$runtime = Join-Path $env:LOCALAPPDATA 'ProductApplicationRuntime'
$maria = Join-Path $runtime 'mariadb-10.11.14-winx64\bin\mariadbd.exe'
$ini = Join-Path $runtime 'data\my.ini'
& $maria "--defaults-file=$ini" '--bind-address=127.0.0.1' '--console'
```

Start Tomcat in a second terminal:

```powershell
$runtime = Join-Path $env:LOCALAPPDATA 'ProductApplicationRuntime'
$tomcat = Join-Path $runtime 'apache-tomcat-9.0.125'
$env:JAVA_HOME = [Environment]::GetEnvironmentVariable('JAVA_HOME', 'User')
$env:DB_USER = [Environment]::GetEnvironmentVariable('DB_USER', 'User')
$env:DB_PASSWORD = [Environment]::GetEnvironmentVariable('DB_PASSWORD', 'User')
$env:DB_URL = [Environment]::GetEnvironmentVariable('DB_URL', 'User')
$env:CATALINA_HOME = $tomcat
$env:CATALINA_BASE = $tomcat
& (Join-Path $tomcat 'bin\catalina.bat') run
```

Open `http://localhost:8080/Product_Application/LoginPage.jsp`. Leave both
terminals open while using the app; press Ctrl+C in each to stop its server.

## Managed demo deployment

GitHub stores the source; it does not run this JSP/Servlet app. The root
`Dockerfile` builds it on Tomcat 9 and Java 8 for a container host such as
Railway. The host must provide a private MySQL service and inject these
environment variables into the app service:

- `DB_URL`: JDBC URL for the private MySQL service
- `DB_USER`: database service user
- `DB_PASSWORD`: database service password
- `PORT`: HTTP port assigned by the host (Tomcat defaults to 8080 locally)

Create an empty hosted database, import `database/schema.sql` into that
database, then run `database/migrations/001_secure_auth.sql`. The schema file
contains table definitions only; do not use the parent-folder `finaldb.sql`
for a hosted demo because it includes sample account data and plaintext
passwords. Resolve duplicate account emails before applying the unique-index
migration.

Store secrets in the hosting provider's variable settings, never in GitHub.
Keep the database private, use only fake demo data, and configure persistent
storage if generated contracts/PDFs need to survive container restarts.

## Public-launch status

The registration/login flows now use prepared statements and PBKDF2 password
hashes. Existing plaintext passwords are upgraded after a successful login.
This is not yet a production-readiness certification: other JSP pages and
servlets still contain dynamically concatenated SQL, and the chatbot expects a
`stopwords.txt` file in `APP_DATA_DIR` that is not included in this project.
Do not expose the app to real users or collect real personal/financial data
until the remaining SQL, authorization, and runtime-data requirements have
been reviewed and secured.
