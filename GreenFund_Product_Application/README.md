# GreenFund

<p align="center">
  <strong>A web application for agricultural product, distribution, and project workflows.</strong>
</p>

<p align="center">
  <a href="https://greenfund-woad.vercel.app/"><strong>Open the GreenFund Demo</strong></a>
  &nbsp;•&nbsp;
  <a href="https://github.com/ItsMeOmkar/GreenFund">View Source Repository</a>
</p>

<p align="center">
  <img alt="Java 8" src="https://img.shields.io/badge/Java-8-orange?logo=openjdk&logoColor=white">
  <img alt="Apache Tomcat 9" src="https://img.shields.io/badge/Apache%20Tomcat-9-F8DC75?logo=apachetomcat&logoColor=black">
  <img alt="MySQL" src="https://img.shields.io/badge/Database-MySQL-4479A1?logo=mysql&logoColor=white">
  <img alt="Docker" src="https://img.shields.io/badge/Container-Docker-2496ED?logo=docker&logoColor=white">
  <img alt="Vercel deployment" src="https://img.shields.io/badge/Deployment-Vercel-black?logo=vercel&logoColor=white">
</p>

---

## Overview

**GreenFund** is a Java-based web application that brings together agricultural product management and related farmer, distributor, and project workflows. The application provides JSP pages and Java servlets for account access, product information, distribution/order activity, project progress, ratings, and investment/contract records.

The application is built with Java 8, JSP/Servlets, Apache Tomcat 9, and MySQL. It is packaged as a Docker container and configured for deployment through Vercel's Container framework, with MySQL hosted separately.

> **Demo:** [https://greenfund-woad.vercel.app/](https://greenfund-woad.vercel.app/)
>
> This is a demonstration/academic project. Use test information only; review the limitations and security notes below before allowing public use.

## Application Modules

The codebase includes the following application areas:

- **Account access:** registration and login flows for user and distributor account types.
- **Product management:** create, view, and update agricultural product information.
- **Project administration:** project/product review, acceptance or rejection workflows, and administrative pages.
- **Distribution and orders:** distributor-facing product, order, and distribution views.
- **Progress tracking:** record and display project/farming progress.
- **Ratings and reviews:** submit and view farmer/project ratings and review information.
- **Investment and contracts:** investment/project records, progress views, contract calculations, and PDF contract generation utilities.
- **Chatbot support:** a database-backed response lookup with text similarity/stemming utilities. The chatbot requires a runtime `stopwords.txt` data file that is not included in this repository.

The presence of a page or servlet in the source does not guarantee that every workflow is production-ready; some modules still require integration and security testing.

## Technology Stack

| Layer | Technology |
|---|---|
| Application language | Java 8 |
| Web layer | JSP, Java Servlets, Servlet API 3.1 |
| Application server | Apache Tomcat 9 |
| Database | MySQL |
| Database driver | MySQL Connector/J 8.4.0 |
| Front-end assets | HTML, CSS, JavaScript, Bootstrap, jQuery |
| PDF generation | iText 5.5.13.3 |
| Barcode/QR support library | ZXing |
| Container packaging | Docker |
| Hosting configuration | Vercel Container framework |
| Hosted database | External MySQL service (the current demo uses Railway) |

## Live Demo and Source Code

| Resource | Link |
|---|---|
| GreenFund web application | [https://greenfund-woad.vercel.app/](https://greenfund-woad.vercel.app/) |
| GitHub source repository | [https://github.com/ItsMeOmkar/GreenFund](https://github.com/ItsMeOmkar/GreenFund) |

The deployed application is public at the demo URL. Do not put database credentials, API keys, private data, or administrator passwords in this README or in the source repository.

## Repository Structure

The GitHub repository keeps the deployable application in the `GreenFund_Product_Application/` directory. The Vercel project should therefore use that directory as its **Root Directory**.

```text
GreenFund/
├── README.md                         # Project overview shown on GitHub
└── GreenFund_Product_Application/
    ├── Dockerfile                    # Tomcat container build
    ├── docker-entrypoint.sh          # Starts Tomcat on PORT
    ├── vercel.json                   # Selects Vercel Container framework
    ├── src/                          # Java servlet and application classes
    │   ├── com/admin/
    │   ├── com/distribute/
    │   ├── com/profit/
    │   └── com/user/
    ├── WebContent/                   # JSP pages and front-end assets
    │   └── WEB-INF/web.xml
    ├── database/
    │   ├── schema.sql                # Creates the application tables
    │   └── migrations/
    │       └── 001_secure_auth.sql   # Authentication schema migration
    ├── tests/                        # Focused Java test sources
    ├── DATABASE_SETUP.md
    ├── VERCEL_DEPLOYMENT.md
    └── GITHUB_PUBLISH.md
```

## Database Setup

GreenFund requires a MySQL database that is reachable from the application container. The current demo uses a separately hosted Railway MySQL service.

For a **new, empty database**, run the SQL files in this order:

1. Execute [`GreenFund_Product_Application/database/schema.sql`](GreenFund_Product_Application/database/schema.sql) to create the application tables.
2. Execute [`GreenFund_Product_Application/database/migrations/001_secure_auth.sql`](GreenFund_Product_Application/database/migrations/001_secure_auth.sql) to apply the authentication-related column and unique-email-index changes.

The schema creates the tables but does not populate them with sample users or product records. A newly initialized database will therefore show empty tables until data is created through the application or inserted separately for testing.

**Do not import an old `finaldb.sql` dump from the original project archive.** That dump contained sample account data and plaintext passwords and is intentionally excluded from this repository.

## Deployment Configuration

The Vercel project is configured to build the Dockerfile in `GreenFund_Product_Application/`.

Recommended Vercel project settings:

| Setting | Value |
|---|---|
| Git repository | `ItsMeOmkar/GreenFund` |
| Production branch | `main` |
| Root Directory | `GreenFund_Product_Application` |
| Framework | `Container` (as configured in `vercel.json`) |

Configure the following environment variables in **Vercel → Project Settings → Environment Variables**. Use the values from your own hosted database provider; never commit the values to Git.

| Variable | Purpose |
|---|---|
| `PORT` | HTTP port used by Tomcat; this container is configured for `8080` |
| `DB_URL` | JDBC connection URL, such as `jdbc:mysql://HOST:PORT/DATABASE` |
| `DB_USER` | MySQL username |
| `DB_PASSWORD` | MySQL password |
| `APP_DATA_DIR` | Runtime data directory; the demo configuration uses `/app/data` |

For Railway, use the **public TCP proxy hostname and port** in the JDBC URL when connecting from Vercel. Keep the username and password in their separate environment variables. Add or change environment variables in Vercel, then trigger a new deployment so the new values are applied.

Additional deployment and database instructions are available in:

- [`VERCEL_DEPLOYMENT.md`](GreenFund_Product_Application/VERCEL_DEPLOYMENT.md)
- [`DATABASE_SETUP.md`](GreenFund_Product_Application/DATABASE_SETUP.md)

## Run the Container Locally

Requirements: Docker Desktop and access to a MySQL database with the GreenFund schema already initialized.

From the repository root, run:

```bash
cd GreenFund_Product_Application
docker build -t greenfund-web .
```

Start the container with your own database settings:

```bash
docker run --rm -p 8080:8080 \
  -e PORT=8080 \
  -e DB_URL='jdbc:mysql://HOST:PORT/DATABASE' \
  -e DB_USER='YOUR_DB_USER' \
  -e DB_PASSWORD='YOUR_DB_PASSWORD' \
  -e APP_DATA_DIR='/app/data' \
  greenfund-web
```

Then open [http://localhost:8080/](http://localhost:8080/). The Tomcat root context is configured to open `LoginPage.jsp`.

## Security, Runtime, and Demo Limitations

GreenFund is **not yet hardened for production or real financial/personal data**. Important limitations include:

- **SQL and authorization review:** registration/login use prepared statements and PBKDF2-based password hashing, but other database operations still contain dynamically constructed SQL. Review and fix SQL injection risks and verify authorization checks across all user roles before public production use.
- **Session persistence:** the app uses Tomcat in-memory HTTP sessions. Container restarts, scale-down, or multiple instances can interrupt session continuity. A shared session store is needed for robust multi-instance operation.
- **File persistence:** `/app/data` is container-local storage, not durable storage. Generated PDFs and uploads that must survive container replacement should be stored in persistent object storage or another durable file service.
- **Chatbot dependency:** the chatbot expects `stopwords.txt` in `APP_DATA_DIR`; that file is not included in the repository.
- **Container platform behavior:** this deployment uses Vercel's Container framework. Check current platform availability, runtime limits, and pricing before relying on it for ongoing public service.
- **Demo data only:** do not submit real personal, financial, identity, or investment information. Use test accounts and fictional data while the application is under review.

## Contributing and Support

This repository is maintained as a project/demo codebase. For a bug report or suggested improvement, open a GitHub issue with clear reproduction steps and relevant non-sensitive logs. Do not include passwords, database URLs, API keys, personal records, or other secrets in issues.

## License

No license file is currently included. All rights are reserved by the copyright holder unless a separate license is added to this repository.
