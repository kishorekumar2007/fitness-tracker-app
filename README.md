
# Fitness Tracker App

A web-based Fitness Tracker application built using Java Spring Boot. It helps users record daily fitness activities, monitor progress, view reports, and track achievements.

## Application Screenshot

![Fitness Tracker Dashboard](./screenshots/dashboard.png)

## Features

- Add daily fitness activities.
- Track steps, calories burned, and workout minutes.
- Daily step goal progress (10,000 steps).
- Weekly steps chart.
- Monthly fitness reports.
- Fitness history with date-wise filtering.
- Delete activity records.
- Export fitness history as CSV.
- Export monthly reports as CSV.
- Achievement badges:
  - First Steps
  - 5K Steps
  - 10K Steps
  - Workout Star

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | Application framework |
| Spring Web | REST API |
| Spring Data JPA | Database operations |
| Thymeleaf | Frontend integration |
| HTML, CSS, JavaScript | User interface |
| Chart.js | Fitness charts |
| H2 Database | Data storage |
| Maven | Build management |

## Project Structure

```text
fitness-tracker/
â”œâ”€â”€ src/
â”‚   â””â”€â”€ main/
â”‚       â”œâ”€â”€ java/
â”‚       â”‚   â””â”€â”€ com/codealpha/fitnesstracker/
â”‚       â”‚       â”œâ”€â”€ controller/
â”‚       â”‚       â”œâ”€â”€ repository/
â”‚       â”‚       â”œâ”€â”€ FitnessActivity.java
â”‚       â”‚       â””â”€â”€ FitnessTrackerApplication.java
â”‚       â””â”€â”€ resources/
â”‚           â”œâ”€â”€ static/
â”‚           â”œâ”€â”€ templates/
â”‚           â””â”€â”€ application.properties
â”œâ”€â”€ data/
â”œâ”€â”€ pom.xml
â””â”€â”€ README.md
```

## How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/kishorekumar2007/fitness-tracker-app.git
```

2. Open the project folder.

3. Run the application:

```bash
.mvnw.cmd spring-boot:run
```

4. Open your browser:

```text
http://localhost:8080
```

## Database

The application uses an H2 file-based database to store fitness activity records.

## Developer

**Kishorekumar**

GitHub: [kishorekumar2007](https://github.com/kishorekumar2007)

## License

This project is created for learning and educational purposes.





