# Smart Healthcare Management System
React + Spring Boot + JWT + PostgreSQL (Aiven). Deploy frontend to Vercel and API to Railway.

## Features
Patient registration/login, BCrypt password hashing, JWT-protected routes, roles PATIENT/DOCTOR/ADMIN, doctor directory, appointment booking/history, doctor appointment queue/status/notes, admin overview and doctor creation, Flyway schema migration, health endpoint.

This is a college-project MVP, not a certified clinical system. Use fictional data only. It does not provide diagnosis, prescriptions or emergency care.

## Local setup
- Java 21, Maven 3.9+, Node 20+, PostgreSQL.
- Create a PostgreSQL database.
- Backend: `cd backend`, set variables from `.env.example` in your terminal/IDE (Spring does not auto-load `.env`), run `mvn spring-boot:run`.
- Frontend: `cd frontend`, copy `.env.example` to `.env`, run `npm install && npm run dev`.
- API: `http://localhost:8080/api`; health: `/api/health`.

## Aiven PostgreSQL
Create Aiven PostgreSQL, wait for Running, copy exact Host/Port/Database/User/Password. Set `DB_URL=jdbc:postgresql://HOST:PORT/DATABASE?sslmode=require`, `DB_USERNAME`, `DB_PASSWORD`. Do not add credentials to URL. For stricter certificate identity verification configure Aiven CA/truststore and `verify-full`; `require` encrypts but does not validate server identity.

## Railway backend
Deploy repo from GitHub. Set service root directory to `backend` (or Dockerfile path `backend/Dockerfile` from repo root). Dockerfile builds Java 21 app. Add all backend variables from `backend/.env.example`. Railway supplies `PORT`; app listens on it. Generate public domain and set Railway healthcheck `/api/health`. Set `CORS_ALLOWED_ORIGINS` to exact Vercel origin, e.g. `https://your-app.vercel.app`.

## Vercel frontend
Import repo, root directory `frontend`, framework Vite, build `npm run build`, output `dist`. Set `VITE_API_BASE_URL=https://YOUR-RAILWAY-DOMAIN.up.railway.app/api`. `vercel.json` handles SPA deep links. After frontend deployment, update Railway CORS origins and redeploy.

## Environment variables
Railway: `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET` (base64 random 32+ bytes), `JWT_EXPIRATION_MS` (optional, default 86400000), `CORS_ALLOWED_ORIGINS`, optional `ADMIN_EMAIL`, `ADMIN_PASSWORD`, `ADMIN_NAME`. Railway provides `PORT`.
Vercel: only `VITE_API_BASE_URL`. Never put database credentials/JWT secret/admin password in Vercel or any VITE_ variable.

Generate JWT secret: `openssl rand -base64 48`.

## API
POST `/api/auth/register`, POST `/api/auth/login`, GET `/api/auth/me`, GET `/api/doctors`, POST `/api/appointments`, GET `/api/appointments/mine`, GET `/api/appointments/doctor`, PATCH `/api/appointments/{id}/status`, GET `/api/admin/overview`, POST `/api/admin/doctors`, GET `/api/health`.

## Before real patient data
This prototype uses bearer JWT in browser localStorage for simplicity. For real patient data, use HttpOnly Secure cookies/BFF, rate limiting, email verification, password reset, audit logging, backups, retention controls, monitoring, security review and applicable privacy/legal compliance. Not production-certified.
