# Publish this project to GitHub

1. Download and extract `GreenFund_Vercel_GitHub_Ready.zip`.
2. On GitHub, create a **new empty repository**. Do not add a README, `.gitignore`, or license during creation.
3. Open PowerShell or Terminal in the extracted `GreenFund_Product_Application` folder and run:

```bash
git init -b main
git add .
git commit -m "Prepare GreenFund application for Vercel"
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```

4. Replace the example repository URL with the HTTPS URL from your new GitHub repository. GitHub sign-in should be handled by your normal browser/credential manager; do not paste a password or access token into this project or into chat.
5. In Vercel, import the new GitHub repository and follow `VERCEL_DEPLOYMENT.md`.

The project archive deliberately has no `.git` history, no `.env` file, and no database dump.
