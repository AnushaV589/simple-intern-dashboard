🌟 Intern Portal Application
This project is a full-stack web application that helps manage interns, donations, referrals, and rewards. It includes registration, dashboards, referral tracking, and a leaderboard system to encourage engagement.

📌 Features
✅ Intern Registration
✅ Track Donations, Referrals, Rewards
✅ Intern Dashboard with stats
✅ Leaderboard Ranking System
✅ Admin Dashboard (optional)
✅ REST API (Spring Boot)
✅ Frontend in React (Vite)
✅ MySQL database integration

🛠️ Tech Stack
Frontend: React (Vite)

Backend: Java Spring Boot

Database: MySQL

Tools: VS Code, IntelliJ, Postman

📂 Project Structure
bash
Copy
Edit
intern-portal/
├── backend/
│   └── src/main/java/com/internportal/
│       ├── controller/          # REST Controllers
│       ├── dto/                 # Data Transfer Objects
│       ├── entity/              # JPA Entities
│       ├── repository/          # JPA Repositories
│       └── service/             # Business Logic
│
├── frontend/
│   ├── components/              # Reusable UI Components
│   ├── pages/                   # Main Pages (Home, Dashboard, Admin)
│   ├── services/                # API Communication
│   └── App.tsx / index.tsx      # Entry points
🔧 Setup Instructions
1. Clone the repository

git clone https://github.com/yourusername/intern-portal.git
cd intern-portal
2. Setup MySQL
Create a database named intern_portal

Update your application.properties in the Spring Boot backend:

properties

spring.datasource.url=jdbc:mysql://localhost:3306/intern_portal
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
3. Run Backend

cd backend
./mvnw spring-boot:run
# or use IntelliJ to run InternPortalApplication.java
4. Run Frontend

cd frontend
npm install
npm run dev
📡 API Endpoints
Intern
POST /api/interns/register

GET /api/interns/{id}

GET /api/interns/email/{email}

GET /api/interns/{id}/dashboard

GET /api/interns/leaderboard

PUT /api/interns/{id}/donations

Donation
POST /api/donations – Submit donation

GET /api/donations/intern/{internId} – Get all donations of intern

Referral
POST /api/referrals – Submit a referral

GET /api/referrals/intern/{internId} – Get all referrals of intern

Rewards
GET /api/rewards – List all rewards

POST /api/rewards/{rewardId}/claim?internId=... – Claim reward

🧪 Sample Test Data
You can insert mock data into MySQL manually or use Postman to hit these endpoints with sample payloads like:

POST /api/interns/register
{
  "name": "Anusha",
  "email": "anusha@example.com"
}
