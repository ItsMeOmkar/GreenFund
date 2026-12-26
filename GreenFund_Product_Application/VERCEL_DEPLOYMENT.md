# Vercel deployment checklist

## What this app is

This is not a static HTML site or a Node.js app. It is a Java 8 JSP/Servlet application running on Tomcat 9 and using MySQL. The root Dockerfile packages Tomcat and compiles the Java source; `vercel.json` explicitly selects Vercel's Container framework.

## Steps

1. Publish the repository to GitHub.
2. Import that repository into Vercel.
3. Keep the Framework setting as **Container** (the checked-in `vercel.json` sets this).
4. Create a managed MySQL database outside the Vercel container. Ensure the database accepts connections from the deployment and use the provider's TLS-enabled JDBC URL when required.
5. Import `database/schema.sql` into a new, empty database.
6. Review duplicate account email rows, then execute `database/migrations/001_secure_auth.sql`.
7. Add these Vercel environment variables: `PORT=8080`, `DB_URL`, `DB_USER`, `DB_PASSWORD`, and `APP_DATA_DIR=/app/data`.
8. Deploy or redeploy. Open the deployment's root URL; the Tomcat ROOT context shows `LoginPage.jsp`.

## Do not skip these cautions

- The Vercel Container runtime is in beta. Vercel routes to port 80 by default; because this image runs Tomcat as a non-root user on port 8080, set the Vercel `PORT` environment variable to `8080`.
- Instances scale down when idle. Tomcat's in-memory sessions are not a durable shared session store; session continuity across container replacement or multiple instances is not guaranteed.
- `/app/data` is container-local. It is not a persistent disk for documents. Store generated PDFs and user uploads in object storage if they must survive a redeploy or scale-down.
- `stopwords.txt` is required by the chatbot code but is not included in this source archive.
- The app's existing security notes identify remaining SQL-injection and authorization work. Do not use real personal, financial, or investment data until a full security review is completed.

## Secrets

Never commit `.env` files, database passwords, or provider tokens. Configure secrets only in Vercel Project Settings → Environment Variables.
