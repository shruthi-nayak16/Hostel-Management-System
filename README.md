# Hostel Management System

A Spring Boot + Spring Data JPA + H2 + HTML/Bootstrap/JavaScript mini project.

## Requirements
- Java 21
- Maven 3.6+ (or use IntelliJ/Eclipse Maven import)
- Internet connection on first run to download Maven dependencies and Bootstrap CDN assets

## Run
1. Extract the ZIP file.
2. Open a terminal inside `HostelManagementSystem`.
3. Run: `mvn spring-boot:run`
4. Open: http://localhost:8080
5. The H2 console is at http://localhost:8080/h2-console
   - JDBC URL: `jdbc:h2:file:./data/hosteldb`
   - User: `sa`
   - Password: leave blank

## Features
- Add, view, edit and delete hostel students.
- Automatically calculates `pendingFees = totalFees - feesPaid`.
- Validates non-negative fees, prevents fees paid from exceeding total fees, and validates room number format.
- Reports: pending fee defaulters, room occupants and admissions between dates.
- H2 file database persists data in the `data` folder.

## REST API
Base URL: `/api/v1/hostel-students`

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/v1/hostel-students` | List all |
| GET | `/api/v1/hostel-students/{id}` | Get one |
| POST | `/api/v1/hostel-students` | Add student |
| PUT | `/api/v1/hostel-students/{id}` | Update student |
| DELETE | `/api/v1/hostel-students/{id}` | Delete student |
| GET | `/api/v1/hostel-students/reports/pending-fees` | Students with pending fees |
| GET | `/api/v1/hostel-students/reports/room?roomNo=A-101` | Room occupants |
| GET | `/api/v1/hostel-students/reports/admissions?start=2026-01-01&end=2026-12-31` | Admission date range |

### Sample POST JSON
```json
{
  "studentName": "Ananya Rao",
  "roomNumber": "A-101",
  "admissionDate": "2026-06-15",
  "totalFees": 50000,
  "feesPaid": 30000
}
```
The API calculates `pendingFees` as `20000`; clients do not send pendingFees.

## Project structure
- `controller`: REST API endpoints
- `service`: validation and pending fee calculation
- `repository`: Spring Data JPA query methods
- `entity`: database entity
- `dto`: validated request object
- `static/index.html`: Bootstrap frontend
