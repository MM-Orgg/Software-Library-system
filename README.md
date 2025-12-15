📚 Library Management System
Software Engineering Project — Final Version (Phase 1 & Phase 2)

Students:

Mohammad Dawabsheh

Mohammad Khalil

✅ Project Overview

This project is a Library Management System (LMS) implemented in Java following modern Software Engineering practices.
The system was developed incrementally using Agile Sprints, and later enhanced in Phase 2 with static analysis, refactoring, testing improvements, and documentation.

The project demonstrates:

Clean Architecture

Design Patterns

Automated Testing & Coverage

Static Code Analysis using SonarCloud

Refactoring based on real code smells

🚀 Implemented Features
🔵 Phase 1 — Core Functionality
Sprint 1 – Admin & Media Management

Admin login & logout

Add media items (Book, CD, DVD)

Search items by title, author, or ID

Sprint 2 – Borrowing & Overdue Logic

Borrow media items for a fixed period

Automatic overdue detection

Fine calculation for overdue items

Pay fines (full or partial)

Sprint 3 – Reminder System (Observer Pattern)

Automatic reminder emails for overdue users

Observer Pattern implementation

Email sending via RealEmailService (mocked in tests)

Sprint 4 – Borrow Restrictions & User Management

Borrowing blocked if:

User has unpaid fines

User has overdue items

User unregistration rules enforced

Sprint 5 – Media Extensions (Polymorphism & Strategy Pattern)

Supported media types:

Book

CD

DVD

Fine calculation using Strategy Pattern:

Book → 10 NIS/day

CD → 20 NIS/day

DVD → 3 NIS/day

Unified overdue reports with total accumulated fines

🔵 Phase 2 — Quality Improvement & Refactoring
🔍 Static Code Analysis (SonarCloud)

Integrated SonarCloud with GitHub Actions

Analyzed code quality metrics:

Maintainability

Reliability

Security

Code Coverage

Duplications

🛠 Refactoring Performed (Code Smells)
3.1 Smell #1 — High Cognitive Complexity (App.main)

Problem:
main() method exceeded Sonar’s cognitive complexity limit (30 > 15)

Refactoring:

Extracted reusable print() method

Replaced nested if statements with switch expressions

Reduced deep nesting using guard clauses

Impact:
✔ Complexity reduced below threshold
✔ Improved readability and testability

3.2 Smell #2 — Improper Use of System.out.println

Problem:
Direct usage of System.out.println in service logic

Refactoring:

Replaced with java.util.logging.Logger

Impact:
✔ Better logging practice
✔ Improved maintainability

3.3 Smell #3 — Constructor Visibility Issue

Problem:
Public constructor in abstract MediaItem

Refactoring:

Changed constructor visibility to protected

Impact:
✔ Enforced correct inheritance usage
✔ Better encapsulation

🧪 Testing & Coverage

Testing framework: JUnit 5

Mocking: Mockito

CLI behavior tested using input/output stream simulation

📊 Coverage Results (JaCoCo)

Overall Coverage: 91–92% ✅

Coverage per layer:

Domain Layer: ~96%

Service Layer: ~82%

Repository Layer: 100%

Observer & Fine Strategies: 100%

📌 JaCoCo Report generated using:

mvn test jacoco:report

📐 UML Diagram

UML class diagram generated using IntelliJ IDEA (Reverse Engineering)

Included in the final report PDF

Shows relationships between:

Domain entities

Services

Repositories

Design patterns usage

📘 JavaDoc Documentation

Full JavaDoc generated for:

Domain classes

Services

Repositories

Documents responsibilities, parameters, return values, and design intent

Generated using IntelliJ & Maven

🏛 Architecture Used

The system follows Layered Architecture:

1️⃣ Presentation Layer

Console-based CLI (App.java)

2️⃣ Service Layer

Business logic (AuthService, BorrowingService, FineService, etc.)

3️⃣ Repository Layer

In-memory data storage

4️⃣ Domain Layer

Core entities (User, MediaItem, Borrowing, Fine, OverdueReport)

🧩 Design Patterns Implemented

✔ Strategy Pattern

Fine calculation per media type

✔ Observer Pattern

Email reminders for overdue users

🔧 Technologies Used

Java 17

Maven

JUnit 5

JaCoCo

Mockito

SonarCloud

GitHub Actions

Gmail SMTP

IntelliJ IDEA

📄 Project Status

✅ Final Version Completed

Phase 1: Functional Requirements

Phase 2: Quality, Refactoring, Testing, Documentation

High coverage (>90%)

SonarCloud quality gate satisfied
