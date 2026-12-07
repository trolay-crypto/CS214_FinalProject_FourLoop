# Canteen Ordering System

Demo and walkthrough video: [Watch on YouTube](https://www.youtube.com/)

> **NOTE FOR STUDENTS:** Replace the video link above with your team's real walkthrough video link before submission. Update any placeholder names, menu items, file paths, and classes to match your actual implementation.

## Team Information

| Member name | Role | Main parts written |
| :--- | :--- | :--- |
| Trisha Lei N. Olay | Model Developer | `model` package, `Validator`, menu/order classes |
| Mary Grace B. Orcales | Storage and Exceptions Developer | `storage` package, `exceptions` package, order/billing service |
| Ma. Camille O. Resare | GUI Developer | Main window, order dialog, history/receipt dialog |
| Nicole Rhyz N. Pentecostes | Documentation and Quality Lead | SRS, README, item/menu dialog, tests |

* **Course:** CS 214 - Object-Oriented Programming
* **Section and school year:** BSCS 2A, AY 2026-2027
* **Instructor:** Allan O. Ibo, Jr., MSc
* **Team name:** FourLoop

## About the Project

School canteen has to manually manage food and drink orders. At peak break time, this manual process slows things down, and it is hard to track daily sales and order history. A canteen ordering system helps to manage menu items, accept customer orders, process orders, and store records between sessions.

The full requirements, use cases, class diagrams, screen designs, and data dictionary are in the SRS.

## Features

* Add, edit, and delete menu items (for example: meals, snacks, and drinks)
* Search or filter menu items by ID, name, or category
* Place and complete/cancel orders, with automatic subtotal and total calculation
* Order history log of past orders
* Summary of active or unpaid/pending orders and daily totals
* Saves changes to data files and loads them again at startup
* Handles malformed/damaged lines in data files gracefully and reports skipped lines
* Friendly validation messages for invalid input, with no crashes

## OOP Concepts Used

| Concept | Where it is in the code |
| :--- | :--- |
| **Encapsulation** | Private fields with validating setters/getters across model and order classes, with validation rules centralized in `Validator`. |
| **Inheritance** | Menu item subclasses extend a base menu/order item class (and custom exceptions extend a base application/order exception class). |
| **Polymorphism** | Price/fee calculation and item description methods are overridden in subclasses and invoked polymorphically across collections. |
| **Abstract class** | Base item/entity class defining shared state and abstract methods for item type, details/specs, and pricing. |
| **Interface** | Repository/store and orderable/pricing interfaces decoupling the GUI from concrete storage and calculation implementations. |
| **File handling** | File loading and saving use `BufferedReader` and `BufferedWriter` with try-with-resources to persist menu items and order records. |
| **Custom exceptions** | Domain-specific exceptions (such as invalid input, duplicate ID, out-of-stock/unavailable item, or invalid order state) caught by the UI to show clear dialogs. |

## How to Run

**Requirements:** JDK 11 or later (JDK 21 recommended). Any IDE works, for example NetBeans.

### Option 1: In your IDE

1. Open this project folder in your IDE (in NetBeans: **File**, **Open Project**, or create a new Java project and add the `src` folder as the source folder).
2. Run the class `Main` (the file `src/Main.java`).
3. Make sure the program runs from the project folder so it can locate the `data` folder. In NetBeans this is the default.

### Option 2: From the command line

On macOS or Linux, open a terminal in this folder and run:

```bash
./run.sh