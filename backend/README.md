# Intern Portal Backend - Spring Boot

This is the Spring Boot backend for the Intern Portal application.

## Technologies Used

- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **MySQL 8.0**
- **Maven**
- **Java 17**

## Project Structure

```
backend/
├── src/main/java/com/internportal/
│   ├── InternPortalApplication.java       # Main Spring Boot application
│   ├── entity/                           # JPA Entities
│   │   ├── Intern.java                   # Main intern entity
│   │   ├── Donation.java                 # Donation tracking
│   │   ├── Referral.java                 # Referral system
│   │   ├── Reward.java                   # Available rewards
│   │   └── InternReward.java             # Intern-reward relationships
│   ├── dto/                              # Data Transfer Objects
│   │   ├── InternDTO.java
│   │   ├── LeaderboardDTO.java
│   │   ├── RewardDTO.java
│   │   └── DashboardStatsDTO.java
│   ├── repository/                       # JPA Repositories
│   │   ├── InternRepository.java
│   │   ├── DonationRepository.java
│   │   ├── ReferralRepository.java
│   │   ├── RewardRepository.java
│   │   └── InternRewardRepository.java
│   ├── service/                          # Business Logic
│   │   ├── InternService.java
│   │   ├── DonationService.java
│   │   └── RewardService.java
│   ├── controller/                       # REST Controllers
│   │   ├── InternController.java
│   │   ├── DonationController.java
│   │   └── RewardController.java
│   └── exception/                        # Custom Exceptions
│       ├── InternNotFoundException.java
│       ├── DuplicateEmailException.java
│       └── GlobalExceptionHandler.java
└── src/main/resources/
    ├── application.properties            # Application configuration
    └── data.sql                         # Sample data
```

## Database Setup

1. Install MySQL 8.0+
2. Create database:
   ```sql
   CREATE DATABASE intern_portal;
   ```
3. Update `application.properties` with your MySQL credentials
4. The application will auto-create tables on startup

## API Endpoints

### Intern Management
- `POST /api/interns/register` - Register new intern
- `GET /api/interns/{id}` - Get intern by ID
- `GET /api/interns/email/{email}` - Get intern by email
- `GET /api/interns/{id}/dashboard` - Get dashboard stats
- `GET /api/interns/leaderboard` - Get leaderboard
- `PUT /api/interns/{id}/donations` - Update donation amount

### Donations
- `POST /api/donations/intern/{internId}` - Create donation
- `GET /api/donations/intern/{internId}` - Get intern's donations
- `GET /api/donations/intern/{internId}/total` - Get total donations
- `PUT /api/donations/{donationId}/status` - Update donation status

### Rewards
- `GET /api/rewards/intern/{internId}` - Get all rewards for intern
- `GET /api/rewards/intern/{internId}/unclaimed` - Get unclaimed rewards
- `POST /api/rewards/intern/{internId}/claim/{rewardId}` - Claim reward
- `POST /api/rewards/intern/{internId}/check-unlocks` - Check for new unlocks

## Running the Application

1. Navigate to backend directory
2. Run with Maven:
   ```bash
   ./mvnw spring-boot:run
   ```
3. Or build and run JAR:
   ```bash
   ./mvnw clean package
   java -jar target/intern-portal-backend-0.0.1-SNAPSHOT.jar
   ```

The API will be available at `http://localhost:8080`

## Features

- **Complete CRUD operations** for interns, donations, and rewards
- **MySQL database** with proper relationships and constraints
- **Exception handling** with custom exceptions and global handler
- **Leaderboard system** with automatic ranking updates
- **Reward system** with automatic unlock detection
- **Referral tracking** with conversion monitoring
- **CORS configuration** for frontend integration

## Sample API Calls

### Register Intern
```bash
curl -X POST http://localhost:8080/api/interns/register \
  -H "Content-Type: application/json" \
  -d '{"name": "John Doe", "email": "john.doe@example.com"}'
```

### Get Dashboard Stats
```bash
curl http://localhost:8080/api/interns/1/dashboard
```

### Get Leaderboard
```bash
curl http://localhost:8080/api/interns/leaderboard
```