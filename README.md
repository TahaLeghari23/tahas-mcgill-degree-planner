# Taha's McGill Degree Planner

A Java Spring Boot web app for planning the McGill **Computer Science Major Concentration (B.A.)**. The app helps a student track required courses, complementary groups, planned courses, completed credits, prerequisite warnings, and overall degree progress.

This project is designed as a beginner/intermediate resume project: it is realistic, database-backed, understandable, and built around a real student problem.

## Project Overview

University degree requirements can be difficult to track manually because courses have categories, groups, prerequisites, credit totals, and completion statuses. This app organizes that information into a clean web dashboard.

The current version is customized for Taha's McGill B.A. Computer Science degree plan. It includes seeded course data, a planner, progress calculations, and feedback messages after user actions.

## Features

- Dashboard showing completed credits, selected credits, required credits, complementary credits, and progress percentage
- Course catalog with McGill B.A. Computer Science course data
- Search by course code, title, or requirement group
- Add eligible courses to a personal planner
- Planner page for updating course status and semester
- Remove courses from the planner
- Progress page with total credits, in-progress credits, planned credits, and remaining credits
- Complementary group checklist for Groups A, B, C, D, and advanced COMP options
- Missing required courses list
- Prerequisite warning system on the Dashboard, Courses page, and Planner page
- Success and error messages after form submissions
- Basic form validation for empty semester values
- H2 database with seeded sample data
- Clean multi-page layout with a sidebar

## Tech Stack

- **Java**: Main programming language
- **Spring Boot**: Java framework used to build and run the web app
- **Spring MVC**: Handles browser requests through controllers
- **Spring Data JPA**: Connects Java classes to database tables
- **Thymeleaf**: Renders dynamic HTML pages using Java data
- **H2 Database**: Lightweight local database for development
- **HTML/CSS**: Builds and styles the user interface
- **Maven**: Manages dependencies and runs the project

## Project Architecture

The app follows a simple Spring Boot structure:

```text
Browser
  -> Controller
  -> Service
  -> Repository
  -> H2 Database
  -> Thymeleaf HTML page
  -> Browser
```

### Main Folders

```text
src/main/java/com/taha/degree
  config/       Seeds the database with sample McGill course data
  controller/   Handles page routes and form submissions
  model/        Defines database entities like Course and PlannedCourse
  repository/   Reads and writes database records
  service/      Contains app logic such as progress and prerequisite checks

src/main/resources
  templates/    Thymeleaf HTML pages
  static/css/   CSS styling
  application.properties
```

## Important Pages

```text
/           Dashboard
/courses    Course catalog and search
/planner    Personal course planner
/progress   Degree progress tracker
```

## How To Run Locally

### Option 1: IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Open this folder:

```text
tahas-mcgill-degree-web
```

3. Open this file:

```text
src/main/java/com/taha/degree/TahaDegreeApplication.java
```

4. Click the green Run button beside the `main` method.
5. Open your browser and visit:

```text
http://localhost:8080
```

### Option 2: Terminal With Maven

From the project folder, run:

```powershell
mvn spring-boot:run
```

Then open:

```text
http://localhost:8080
```

If `mvn` is not recognized, install Maven or run the app through IntelliJ.

## Database

The app uses H2, a lightweight local database. Database settings are in:

```text
src/main/resources/application.properties
```

The sample course data is created in:

```text
src/main/java/com/taha/degree/config/DataSeeder.java
```

The app seeds the database only when the course table is empty.

## Screenshots

Add screenshots here after running the app:

```text
screenshots/dashboard.png
screenshots/courses.png
screenshots/planner.png
screenshots/progress.png
```

## Resume Bullet Points

- Built a Java Spring Boot degree planning web app for tracking McGill B.A. Computer Science requirements, course progress, and prerequisite warnings.
- Designed database-backed models for courses and planned courses using Spring Data JPA and H2.
- Implemented multi-page MVC architecture with controllers, services, repositories, and Thymeleaf templates.
- Added course search, planner updates, form validation, redirect flash messages, and progress calculations.
- Created a prerequisite warning system reused across dashboard, catalog, and planner pages.

## How To Push To GitHub

From the project folder:

```powershell
git init
git add .
git commit -m "Initial commit for McGill degree planner"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/tahas-mcgill-degree-planner.git
git push -u origin main
```

Replace `YOUR_USERNAME` with your GitHub username.

## Deployment Notes

This app is currently best run locally through IntelliJ or Maven.

Possible deployment options later:

- Render
- Railway
- Fly.io
- Azure App Service

For deployment, the app would eventually need:

- A production database instead of local H2
- Environment-based database settings
- A build command such as `mvn clean package`
- A start command for the generated Spring Boot `.jar`

## Future Improvements

- Add user login so each student has their own planner
- Add term-by-term schedule planning
- Add prerequisite chain visualization
- Add GPA or grade tracking
- Add drag-and-drop semester planning
- Add export to PDF
- Add admin page for editing course catalog data
- Add real McGill course offering terms
