# Course management system (Java Swing)

A desktop course management system in Java, written for the PL2 (Programming Language 2) course to demonstrate object-oriented design with an actual interface rather than a console menu. Students, instructors and an admin each get their own panel after login, and the data survives between runs in text files.

## What it does

- **Login** with a username and password, then routing by account type.
- **Student panel:** view available courses, enrol, see enrolled courses and grades, submit a course survey.
- **Instructor panel:** see the courses they teach, view enrolled students and their grades.
- **Admin panel:** add, edit and delete users (role and branch included), and add or delete courses, choosing the instructor and branch for each.
- **Surveys:** students submit a short comment per course, stored with the student name.
- **Persistence:** `users.txt`, `courses.txt` and `surveys.txt` in the project folder, read at startup and rewritten on change. The format is comma-separated, one record per line.
- Error dialogs are shown in Arabic, which matches the course language.

## Design

| Class | Role |
| --- | --- |
| `Person` | Abstract base: name and id |
| `User` | Extends `Person`: username, password, role, department |
| `Course` | Course name, instructor, department, enrolled students and grades |
| `StudentPanel`, `InstructorPanel`, `AdminPanel` | One Swing panel per role |
| `Survey` | A student comment attached to a course |
| `CoursesManagementSystem` | `main`, the login window and the routing between panels |

Inheritance is used where it earns its place (`Person` to `User`), and the role panels are separate classes instead of one panel full of conditionals.

## Build and run

JDK 8 or newer (the code uses no features beyond Swing):

```bash
javac *.java
java CoursesManagementSystem
```

Compiled `.class` files are committed in the repository; delete them and recompile if your JDK differs.

Demo accounts are in `users.txt`, for example `ahmmed` (admin), `rana` (instructor) and `ranona` (student).

## Files

| File | Contents |
| --- | --- |
| `*.java` | Source: the classes above |
| `users.txt`, `courses.txt`, `surveys.txt` | Persisted data |
| `*.class` | Compiled output, committed with the original submission |

## Limits

- Passwords are stored in plain text in `users.txt`, and the demo accounts are committed. This is coursework data, not a login system to reuse.
- File writes rewrite the whole file; there is no locking, so two running copies would overwrite each other.
- No automated tests.
