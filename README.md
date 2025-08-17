# Weather App (Java + React)

A minimal starter project with a **Spring Boot** backend and a **React (Vite)** frontend.

## Prerequisites
- **Java 17+**
- **Maven 3.9+**
- **Node.js 18+** and **npm**
- An **OpenWeatherMap API key** (free): https://openweathermap.org/api

## How to Run (Dev)
1) Backend (Spring Boot)
```powershell
cd server
$env:OWM_API_KEY="YOUR_API_KEY_HERE"   # Windows PowerShell
mvn spring-boot:run
```
This starts the API at http://localhost:8080

2) Frontend (Vite React)
```powershell
cd client
npm install
npm run dev
```
Open http://localhost:5173

The Vite dev server proxies `/api` to `http://localhost:8080`.

## Endpoints
- `GET /api/weather?city=London`

## Deploy/Build
- Backend: `mvn clean package`
- Frontend: `npm run build` (static files in `client/dist`)

## Git Quickstart
```powershell
git init
git add .
git commit -m "Initial commit: Java + React weather starter"
git branch -M main
git remote add origin https://github.com/<your-username>/<repo-name>.git
git push -u origin main
```
