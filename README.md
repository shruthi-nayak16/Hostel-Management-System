# Hostel Management System


Live Demo: [Click Here to View Hostel Management System](https://hostel-management-system-production-b3737698.up.railway.app/)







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
  "studentName": "kavya",
  "roomNumber": "A-102",
  "admissionDate": "2026-05-26",
  "totalFees": 65000,
  "feesPaid": 30000
}
```
The API calculates `pendingFees` as `35000`; clients do not send pendingFees.

## Project structure
- `controller`: REST API endpoints
- `service`: validation and pending fee calculation
- `repository`: Spring Data JPA query methods
- `entity`: database entity
- `dto`: validated request object
- `static/index.html`: Bootstrap frontend

## Technologies used
Technology	Purpose

-HTML	Creates the webpage structure

-CSS	Adds styling and design

-Bootstrap 5	Creates responsive layouts, tables, buttons and forms

-JavaScript	Handles user actions and calculations

-Fetch API	Communicates with the backend

-REST API	Sends and receives student data


## Project Screenshots

### 1. Hostel Management System
![Hostel Management System](HOSPITAL%20MANAGEMENT%20SYSTEM/hostel%20management%20system.png)

### 2. Add Hostel Details
![Add](HOSPITAL%20MANAGEMENT%20SYSTEM/Add.png)

### 3. Update Hostel Details
![Update](HOSPITAL%20MANAGEMENT%20SYSTEM/Update.png)

### 4. Report 1
![Report 1](HOSPITAL%20MANAGEMENT%20SYSTEM/report%201.png)

### 5. Report 2
![Report 2](HOSPITAL%20MANAGEMENT%20SYSTEM/report%202.png)

### 6. Report 3
![Report 3](HOSPITAL%20MANAGEMENT%20SYSTEM/report%203.png)

### 7. Report 4
![Report 4](HOSPITAL%20MANAGEMENT%20SYSTEM/report%204.png)

### 8. Update and Delete
![Update and Delete](HOSPITAL%20MANAGEMENT%20SYSTEM/update%20and%20delete.png)

