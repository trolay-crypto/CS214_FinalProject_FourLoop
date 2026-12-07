# Canteen Ordering System

Demo and walkthrough video: [Watch on YouTube](https://www.youtube.com/)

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

Data files: The program reads and writes files in data/ (for example data/menu.csv and data/orders.csv). If a data file does not exist yet, the program starts cleanly and creates it when data is saved.

Run the tests: ./run.sh test (or run.bat test) runs the test runner/checks to verify validation rules, file persistence, and ordering logic.

The program provides a main window and supporting dialogs matching the wireframes in the SRS.

## Screen 1: Main Window

ss png HAHAAHHA

| Button | What it does |
| :--- | :--- |
| **Add Item** | Opens the item dialog to add a new menu item |
| **Edit Item** | Opens the item dialog to update the selected menu item |
| **Delete Item** | Removes the selected menu item after confirmation |
| **New Order** | Opens the order dialog to select items, quantities, and customer details |
| **Complete / Cancel Order** | Updates the status of a selected order and computes the total |
| **Order Summary / Totals** | Displays active orders, pending amounts, or daily sales totals |
| **History** | Opens the log of recorded orders |

Search results for laptop:

ss png HAHHAHAHAHA

## Screen 2: Equipment Dialog (Add and Edit)

ss HAHHAAHAHHAAH
ss HAHHAAHAHHAAH
ss HAHHAAHAHHAAH

## Screen 3: Order Dialog

ss HAHHAAHAHHAAH
ss HAHHAAHAHHAAH
ss HAHHAAHAHHAAH
ss HAHHAAHAHHAAH

## Screen 4: Order History Dialog

ss HAHHAAHAHHAAH
ss HAHHAAHAHHAAH
ss HAHHAAHAHHAAH

## How to Use

[For each screen, write what it is for and how to use it. Add a screenshot.]

### Screen 1: [Inventory]

![Inventory screen](screenshots/inventory.png)

[What the user can do here.]

### Screen 2: [Add Equipment]

![Add equipment screen](screenshots/add_equipment.png)

[What the user can do here.]

## Data Files
| File | Contents | Sample line (placeholder) |
| :--- | :--- | :--- |
| `data/menu.csv` | Menu items: ID, category/type, name, price, availability/extra fields | `M-001, Meal, Chicken Adobo w/ Rice, 65.00, Available` |
| `data/orders.csv` | Recorded orders: order ID, date/time, customer, items, total, status | `ORD-001, 2026-12-07, Juan Dela Cruz, M-001 x1, 65.00, Completed` |
| `data/menu_damaged_sample.csv` | Sample file with intentional errors used to test damaged-line handling | `M-002, Meal, Sinigang, not_a_price` |

canteen-ordering-system/
├── src/
│   ├── Main.java                 # starts the program
│   ├── model/                    # item/order domain classes, abstract base classes, interfaces, Validator
│   ├── exceptions/               # custom exception classes
│   ├── storage/                  # repository interfaces and in-memory / file-backed storage classes
│   ├── service/                  # ordering, pricing, and reporting logic
│   └── gui/                      # Swing windows and dialogs
├── test/                         # console/unit test classes
├── data/                         # CSV data files and damaged test sample
├── docs/
│   └── diagrams/                 # UML diagrams and navigation map
├── screenshots/                  # screen captures used in README/SRS
├── SRS.md, SRS.pdf               # Software Requirements Specification
├── README.md                     # this file
└── run.sh, run.bat               # build, run, and test scripts

## Project Requirements Checklist
| ID | Requirement | Where it is met |
| :--- | :--- | :--- |
| **T1** | At least 6 classes besides the GUI | `model`, `exceptions`, `storage`, and `service` packages |
| **T2** | Encapsulation | Private fields, validating setters, `Validator` |
| **T3** | Inheritance | Menu item and exception subclasses extending base classes |
| **T4** | Polymorphism | Overridden pricing/display methods and polymorphic collections |
| **T5** | Abstraction | Abstract base class(es) and interfaces (`Store`, orderable/pricing contracts) |
| **T6, T7** | File persistence and robust loading | File storage classes with damaged-line skipping and reporting |
| **T8** | Exceptions | Custom exception classes and `try-with-resources` file I/O |
| **T9** | Input validation | `Validator` and inline/dialog error messages |
| **T10** | GUI with at least 3 screens | Main window and dialogs supporting CRUD and ordering workflows |
| **T11** | Documentation | `/** */` Javadoc comments on public/protected members, `README.md`, and `SRS` |
| **T12** | Standalone | Uses standard JDK libraries only |

## Known Limitations

* There is no login. Anyone who can use the computer can use the program.
* Only one person should use the program at a time. Two copies running at once could overwrite each other's changes.
* The whole menu or order data file is rewritten after every change. If the computer loses power in the middle of a write, the file could be damaged. Keep a backup copy of the `data` folder.
* Item names and customer names cannot contain commas, because commas separate the fields in the files.
* The order history uses the computer's clock for dates and times.
* Swing draws buttons and windows a little differently on Windows, macOS, and Linux, so your screen may not look exactly like the screenshots.

## Contribution Log

| Date | Member | What I did | Files or classes |
| :--- | :--- | :--- | :--- |
| Date 1 | Member 4 | Wrote the SRS draft: scope, requirements, use cases, and wireframes | `SRS.md` |
| Date 2 | Member 1 | Wrote the model classes and validation rules | `model/*`, `Validator` |
| Date 3 | Member 2 | Wrote custom exceptions, storage classes, and ordering service | `exceptions/*`, `storage/*`, `service/*` |
| Date 4 | Member 3 | Built the main window and order/history dialogs | `gui/*` |
| Date 5 | All | Code review, testing, screenshots, and final documentation updates | All packages, `SRS.md`, `README.md` |

## Credits and Sources
* Oracle. The Java Tutorials (Basic I/O, Exceptions, Swing).
* CS 214 course materials and examples on OOP principles, file I/O, exception handling, and Swing GUIs.

## Statement of Originality

We confirm that this project is our own work, that all sources are credited above, and that all data in the program is fake.

| Member | Signature (typed name) | Date |
| :--- | :--- | :--- |
| Trisha Lei N. Olay | Trisha Lei N. Olay | 2026-12-07 | papalitan pa date
| Mary Grace B. Orcales | Mary Grace B. Orcales | 2026-12-07 | papalitan pa date
| Ma. Camille O. Resare | Ma. Camille O. Resare | 2026-12-07 | papalitan pa date
| Nicole Rhyz N. Pentecostes | Nicole Rhyz N. Pentecostes | 2026-12-07 | papalitan pa date