📚 Library Management System — Phase 1 (Software Engineering Project)

Students:

Mohammad Dawabsheh

Mohammad Khalil

✅ Project Overview

This project is a Library Management System implemented using Java, Maven, JUnit, JaCoCo, and essential Software Engineering principles.
The system was built incrementally following Agile Sprints, including design patterns and layered architecture.

🚀 Completed Features (Phase 1)
🔵 Sprint 1 – Admin & Book Management

Admin Login

Admin Logout

Add Book (title, author, ISBN)

Search Book (by title, author, or ISBN)

🔵 Sprint 2 – Borrowing & Overdue Logic

Borrowing books for 28 days

Automatic overdue detection

Fine calculation for overdue items

Pay fine (full/partial)

🔵 Sprint 3 – Reminder System (Observer Pattern)

Send reminder emails to users with overdue items

Implemented using Observer Pattern

Email notifications via a RealEmailService (or mocked service in tests)

🔵 Sprint 4 – Borrow Restrictions & User Management

Borrowing is blocked when:

User has unpaid fines

User has overdue items

Unregister User (Requires):

Admin role

No unpaid fines

No active borrowings

🔵 Sprint 5 – Media Extensions (Polymorphism & Strategy Pattern)

System supports multiple media types:

Book

CD

DVD

Each media type has its own fine strategy using Strategy Pattern:

BookFineStrategy → 10 NIS/day

CDFineStrategy → 20 NIS/day

DVDFineStrategy → 3 NIS/day

Also includes:

Mixed overdue reports

Total accumulated fines per user

🧪 Testing & Coverage

Implemented using JUnit 5

Mocking (Mockito) used where needed

Achieved 91% overall test coverage

Coverage Breakdown:

Total Coverage: 91%

Service Layer: 82%+
Domain Layer: 96%
Repository Layer: 100%
Observer Layer: 100%
Fine Strategies: 100%

🏛️ Architecture Used

The project follows Layered Architecture:

1️⃣ Presentation Layer

Console-based CLI (App.java)

2️⃣ Service Layer

Application logic (BorrowingService, AuthService, FineService, etc.)

3️⃣ Repository Layer

In-memory data storage (UserRepository, MediaRepository, BorrowingRepository)

4️⃣ Domain Layer

Core entities: User, Book, CD, DVD, Borrowing, Fine, OverdueReport

🧩 Design Patterns Implemented
✔ Strategy Pattern

For flexible fine calculation per media type.

✔ Observer Pattern

For sending overdue reminders via email.

🔧 Technologies Used

Java 17

Maven

JUnit 5

JaCoCo

Mockito

Gmail SMTP (RealEmailService)

IntelliJ IDEA IDE

👥 Team Members

Mohammad Dawabsheh — Developer

Mohammad Khalil — Developer

📄 Status

🔵 Phase 1 — Completed successfully with High Test Coverage (91%)
