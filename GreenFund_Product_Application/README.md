# GreenFund / Product Application

A Java 8, JSP/Servlet web application served by Apache Tomcat 9 and backed by MySQL.

## Publish to GitHub

Follow [`GITHUB_PUBLISH.md`](GITHUB_PUBLISH.md) to create a new GitHub repository and push this folder.

## Deploying to Vercel

This repository includes a root `Dockerfile` and `vercel.json` configured for Vercel's Container runtime. Vercel's Container runtime is currently in beta and supports Dockerfile-based HTTP applications.

1. Push this repository to GitHub.
2. In Vercel, select **Add New → Project**, import the GitHub repository, and deploy it. The included `vercel.json` selects the Container framework.
3. Before the first successful login or registration, create an external MySQL database reachable from Vercel. Import `database/schema.sql`, then apply `database/migrations/001_secure_auth.sql` after resolving any duplicate account email addresses.
4. In Vercel **Project Settings → Environment Variables**, add the variables below for the environments you intend to deploy. Redeploy after adding or changing them.

| Variable | Value |
|---|---|
| `PORT` | `8080` (Tomcat's non-root HTTP port; Vercel must route to this port) |
| `DB_URL` | Your provider's JDBC URL, for example `jdbc:mysql://HOST:3306/DATABASE` (include provider-required TLS options) |
| `DB_USER` | The database username |
| `DB_PASSWORD` | The database password |
| `APP_DATA_DIR` | `/app/data` |

The container starts Tomcat as a non-root user. It reads `PORT` at startup and serves the application at `/`, with `LoginPage.jsp` as the welcome page.

## Database setup

See [`DATABASE_SETUP.md`](DATABASE_SETUP.md) for local development and database migration notes. Do not upload or import the separate `finaldb.sql` dump from the original parent folder: it contains sample account records and plaintext passwords. That dump is intentionally not part of this repository.

## Important limitations before public use

- The Container runtime is in beta. Check Vercel's current container/runtime limits and pricing before using it for a real service.
- The application uses Tomcat in-memory HTTP sessions. Serverless container instances can scale down or run more than one instance, so users may need to sign in again. A shared session store is needed for robust multi-instance sessions.
- Files written under `/app/data` are container-local, not durable application storage. Generated PDFs or uploaded files that must survive restarts should be moved to durable object storage or another persistent file service.
- The chatbot expects a `stopwords.txt` file in `APP_DATA_DIR`; that file is not included. The chatbot feature may not work until the file is provided at runtime.
- The codebase has not had a full production security review. Some JSP pages and servlets still build SQL statements by concatenating input, and authorization checks need further review. Do not collect real personal, financial, or investment data until those issues are fixed and independently tested. Use only test data for a demo.

## Local container run

Build from the repository root:

```bash
docker build -t greenfund-web .
```

Run it (replace the database values with a reachable MySQL service):

```bash
docker run --rm -p 8080:8080 \
  -e PORT=8080 \
  -e DB_URL='jdbc:mysql://HOST:3306/DATABASE' \
  -e DB_USER='YOUR_DB_USER' \
  -e DB_PASSWORD='YOUR_DB_PASSWORD' \
  -e APP_DATA_DIR='/app/data' \
  greenfund-web
```

Open `http://localhost:8080/`.
