# Taha's McGill Degree Planner

This is a Java Spring Boot web app I built to help plan my McGill **Computer Science Major Concentration (B.A.)**. I wanted a project that was connected to my own degree, but still showed practical software development skills like databases, controllers, services, forms, and a clean web interface.

The app lets me track courses I have completed, courses I am currently taking, courses I plan to take, missing required courses, complementary groups, and prerequisite warnings.

## Why I Built This

Degree requirements can get confusing because courses are split into required courses, complementary groups, foundations, prerequisites, and credit totals. I wanted to build something that solves a real problem I have as a student instead of making a generic beginner project.

This project helped me practice building a full Java web application with Spring Boot while keeping the idea simple enough to understand and explain in an interview.

## Features

- Dashboard showing my overall degree progress
- Course catalog for McGill B.A. Computer Science courses
- Search by course code, course title, or requirement group
- Add courses to my personal planner
- Update a course as completed, in progress, or planned
- Update the semester for each planned course
- Remove courses from the planner
- Progress page showing completed, in-progress, planned, and remaining credits
- Checklist for complementary groups A, B, C, D, and advanced COMP options
- List of required courses I still need to complete
- Prerequisite warnings on the dashboard, course catalog, and planner
- Success and error messages after form submissions
- Basic validation so the semester field cannot be empty
- Local H2 database with sample course data

## Tech Stack

- **Java**: main programming language
- **Spring Boot**: used to build and run the web app
- **Spring MVC**: handles page routes and form submissions
- **Spring Data JPA**: connects Java classes to database tables
- **Thymeleaf**: displays Java data inside HTML pages
- **H2 Database**: local database used while developing the app
- **HTML/CSS**: used for the page structure and styling
- **Maven**: manages dependencies and runs the project

## How The App Is Organized

The project follows a typical Spring Boot structure:

```text
Browser
  -> Controller
  -> Service
  -> Repository
  -> Database
  -> Thymeleaf page
  -> Browser
```

In simple terms:

- Controllers decide what happens when a user visits a page or submits a form.
- Services contain the main app logic, like progress calculations and prerequisite checks.
- Repositories talk to the database.
- Models describe the data stored in the database.
- Thymeleaf templates are the HTML pages shown in the browser.

## Folder Structure

```text
src/main/java/com/taha/degree
  config/       Adds starter course data to the database
  controller/   Handles routes like /courses, /planner, and /progress
  model/        Defines Course, PlannedCourse, and PlanStatus
  repository/   Provides database access
  service/      Contains progress and prerequisite logic

src/main/resources
  templates/    HTML pages
  static/css/   CSS file
  application.properties
```

## Pages

```text
/           Dashboard
/courses    Course catalog and search
/planner    Personal course planner
/progress   Degree progress tracker
```

## Running The Project Locally

### Option 1: IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Open the project folder:

```text
tahas-mcgill-degree-web
```

3. Open:

```text
src/main/java/com/taha/degree/TahaDegreeApplication.java
```

4. Run the `main` method.
5. Open this in your browser:

```text
http://localhost:8080
```

### Option 2: Maven

From the project folder, run:

```powershell
mvn spring-boot:run
```

Then open:

```text
http://localhost:8080
```

## Database

This project uses H2, which is a lightweight local database. The database settings are in:

```text
src/main/resources/application.properties
```

The starter McGill course data is created in:

```text
src/main/java/com/taha/degree/config/DataSeeder.java
```

The app only seeds the course data when the database is empty.

## Screenshots

Screenshots will be added here:

```text
screenshots/dashboard.png
screenshots/courses.png
screenshots/planner.png
screenshots/progress.png
```

## What I Learned

While building this project, I practiced:

- Creating a Spring Boot web app from scratch
- Using controllers, services, repositories, and models
- Saving and reading data with Spring Data JPA
- Rendering dynamic pages with Thymeleaf
- Handling form submissions and redirects
- Showing success and error messages after user actions
- Organizing code into separate responsibilities
- Turning a real-world student problem into a working software project

## Resume Bullet Points

- Built a Java Spring Boot degree planning web app to track McGill B.A. Computer Science requirements, course progress, and prerequisites.
- Designed database-backed course and planner models using Spring Data JPA and H2.
- Implemented MVC structure with controllers, services, repositories, and Thymeleaf templates.
- Added course search, planner updates, form validation, redirect messages, and progress calculations.
- Created reusable prerequisite-warning logic across the dashboard, catalog, and planner pages.

## Future Improvements

- Add user login so each student can have their own planner
- Add a semester-by-semester schedule view
- Add GPA or grade tracking
- Add prerequisite chain visualization
- Add drag-and-drop course planning
- Add screenshots to the README
- Deploy the app online
- Replace H2 with a production database for deployment
