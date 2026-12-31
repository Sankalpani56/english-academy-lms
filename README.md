# English Academy Portal

A Spring Boot web application for managing **English Academy** (Grades 6–11) with separate portals for **Owner**, **Teacher**, and **Student**.

## Portals & Features

- **Owner Portal (`/owner/**`)**: Dashboard, account & student management, class locations, timetables & holidays, attendance reports (CSV/PDF), fees/expenses/receipts & financial summaries, announcements, teacher messages, and settings.
- **Teacher Portal (`/teacher/**`)**: Dashboard, classes & syllabus progress, academic workspace (materials, assignments, bulk assignments, attendance, results & class result PDFs), timed quiz builder & results review, assignment marking with rubric & marked PDFs, announcements, messages, and settings.
- **Student Portal (`/student/**`)**: Dashboard, timetable, lessons & completion tracking, assignments & submissions, timed quizzes with wall-clock warnings, results & PDFs, attendance summary, announcements, private messaging, profile, and settings.

## Tech Stack

- Java 21, Spring Boot 4.2, Spring Security, Spring Data JPA, Thymeleaf, Spring Mail, MySQL
- Responsive templates with light and dark mode support across all portals

## Required Environment Variables

| Variable | Description |
|---|---|
| `DB_USERNAME` | MySQL username |
| `DB_PASSWORD` | MySQL password |
| `MAIL_USERNAME` | SMTP email address (e.g. Gmail) |
| `MAIL_APP_PASSWORD` | SMTP app password |

### Optional Environment Variables

| Variable | Default | Description |
|---|---|---|
| `APP_BASE_URL` | `http://localhost:8080` | Base URL used in password reset links |
| `REMEMBER_ME_KEY` | dev default | Secret key for remember-me cookies (override in production) |
| `OWNER_EMAIL` | — | Initial owner email (used once when no owner exists) |
| `OWNER_PASSWORD` | — | Initial owner password (8+ characters) |
| `OWNER_FULL_NAME` | — | Initial owner display name |
| `OWNER_PHONE` | — | Initial owner 10-digit phone number |

## Running Locally

1. Create a MySQL database named `english_academy`.
2. Export the environment variables above.
3. Run from this folder:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```
