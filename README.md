# Restaurant Ordering System

A modular, object-oriented **Restaurant Ordering & Management System** built in Java. This project demonstrates clean domain modeling, custom exception handling, software design patterns, and comprehensive unit testing.

## Features

- **Menu & Item Management:** Categorized menu items (`Category`), dynamic menu operations, and duplicate/missing item validation.
- **Order Lifecycle Management:** End-to-end order processing (`Order`, `OrderLine`, `OrderStatus`) with state transition validation.
- **Real-Time Order Tracking (Observer Pattern):** Notifies subscribed listeners (`OrderObserver`) whenever an order's status changes.
- **Flexible Payment Processing (Strategy Pattern):** Supports multiple payment methods (`CardPayment`, `CashPayment`) implementing a unified `PaymentMethod` interface.
- **Customer Loyalty & Sales Ledger:** Tracks customer loyalty points (`LoyaltyProgram`) and records completed transactions (`SalesLedger`).
- **Centralized Facade:** Provides a clean entry point (`Restaurant`) coordinating menus, orders, customers, and payments.
- **Robust Error Handling:** Domain-specific exception hierarchy (`RestaurantException`, `InvalidOrderStateException`, `PaymentFailedException`, `EmptyOrderException`, etc.).

## Design Patterns Used

- **Observer Pattern:** Decouples order state changes from notification logic (`Order` & `OrderObserver`).
- **Strategy Pattern:** Encapsulates payment rules (`PaymentMethod`, `CardPayment`, `CashPayment`) so they can be swapped without changing `Order`.
- **Facade Pattern:** Simplifies subsystem interactions through the `Restaurant` class.

## Project Structure

- `src/main/java/restaurant/` — Core domain models, services, payment strategies, and custom exceptions.
- `src/test/java/restaurant/` — Comprehensive JUnit test suite covering domain logic, edge cases, and exception flows.

## Running the Tests

There is no `main` method; the code runs only through the JUnit tests.

- **VS Code:** open the Testing panel and click *Run Tests*.
- **Maven:** `mvn test`