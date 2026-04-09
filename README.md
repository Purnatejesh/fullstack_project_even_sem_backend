# EduTrack Pro - Spring Boot Backend

## Setup Instructions for STS (Spring Tool Suite)

---

## STEP 1 — Import Project into STS

1. Open **Spring Tool Suite (STS)**
2. Go to: **File → Import → Maven → Existing Maven Projects**
3. Click **Browse** → select the `edutrack-backend` folder
4. Click **Finish**
5. Wait for Maven to download all dependencies (takes 2-5 minutes first time)

---

## STEP 2 — Setup MySQL Database

Open **MySQL Workbench** or MySQL command line and run:

```sql
CREATE DATABASE edutrack_pro;
```

That's it! Spring Boot will auto-create all tables when you run the app.

---

## STEP 3 — Update application.properties

Open: `src/main/resources/application.properties`

Change these two lines to match YOUR MySQL credentials:

```
spring.datasource.username=root
spring.datasource.password=your_mysql_password
```

---

## STEP 4 — Run the Application

In STS:
- Right-click `EduTrackApplication.java`
- Select **Run As → Spring Boot App**
- Backend starts at: **http://localhost:8080**

---

## API ENDPOINTS REFERENCE

### AUTH (No login required)
| Method | URL | Description |
|--------|-----|-------------|
| POST | /api/auth/register | Register new user |
| POST | /api/auth/login | Login, returns JWT token |
| POST | /api/auth/forgot-password | Send reset link |

### DASHBOARD (Login required)
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/dashboard/stats | Get all dashboard stats |

### COURSES (Login required)
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/courses | Get all courses |
| GET | /api/courses/my | Get teacher's courses |
| GET | /api/courses/{id} | Get course by ID |
| POST | /api/courses | Create new course |
| PUT | /api/courses/{id} | Update course |
| DELETE | /api/courses/{id} | Delete course |

### STUDENTS (Login required)
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/students | Get all students |
| GET | /api/students/{id} | Get student by ID |
| POST | /api/students/enroll | Enroll student in course |
| GET | /api/students/{id}/enrollments | Get student enrollments |

### ASSIGNMENTS (Login required)
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/assignments | Get all assignments |
| POST | /api/assignments | Create assignment |
| PUT | /api/assignments/{id} | Update assignment |
| DELETE | /api/assignments/{id} | Delete assignment |
| POST | /api/assignments/{id}/submit | Submit assignment |
| PUT | /api/assignments/submissions/{id}/grade | Grade submission |

### SCHEDULES (Login required)
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/schedules | Get all schedules |
| GET | /api/schedules/week?start=...&end=... | Get week schedules |
| POST | /api/schedules | Create schedule |
| DELETE | /api/schedules/{id} | Delete schedule |

---

## HOW TO CONNECT REACT FRONTEND

In your React app (VS Code), call APIs like this:

```javascript
// LOGIN EXAMPLE
const response = await fetch("http://localhost:8080/api/auth/login", {
  method: "POST",
  headers: { "Content-Type": "application/json" },
  body: JSON.stringify({ email: "teacher@test.com", password: "password123" })
});
const data = await response.json();
// data.token = your JWT token — save it to localStorage

// AUTHENTICATED REQUEST EXAMPLE
const courses = await fetch("http://localhost:8080/api/courses", {
  headers: {
    "Authorization": `Bearer ${localStorage.getItem("token")}`
  }
});
```

---

## PROJECT STRUCTURE

```
src/main/java/com/edutrack/
├── EduTrackApplication.java     ← Main entry point
├── model/                       ← Database tables (entities)
│   ├── User.java
│   ├── Course.java
│   ├── Enrollment.java
│   ├── Assignment.java
│   ├── Submission.java
│   └── Schedule.java
├── repository/                  ← Database queries
│   ├── UserRepository.java
│   ├── CourseRepository.java
│   ├── EnrollmentRepository.java
│   ├── AssignmentRepository.java
│   ├── SubmissionRepository.java
│   └── ScheduleRepository.java
├── service/                     ← Business logic
│   ├── AuthService.java
│   ├── CourseService.java
│   ├── StudentService.java
│   ├── AssignmentService.java
│   ├── ScheduleService.java
│   └── DashboardService.java
├── controller/                  ← API endpoints
│   ├── AuthController.java
│   ├── CourseController.java
│   ├── StudentController.java
│   ├── AssignmentController.java
│   ├── ScheduleController.java
│   └── DashboardController.java
├── security/                    ← JWT Security
│   ├── JwtUtil.java
│   ├── JwtFilter.java
│   └── CustomUserDetailsService.java
├── config/
│   └── SecurityConfig.java
├── dto/                         ← Request/Response objects
│   ├── RegisterRequest.java
│   ├── LoginRequest.java
│   ├── AuthResponse.java
│   ├── CourseRequest.java
│   └── GradeRequest.java
└── exception/
    └── GlobalExceptionHandler.java
```

---

## TECH STACK
- Java 17
- Spring Boot 3.2.0
- Spring Security + JWT
- Spring Data JPA
- MySQL 8
- Lombok
- Maven
