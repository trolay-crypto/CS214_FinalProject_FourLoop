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

The Canteen Ordering System is a Java desktop application designed to help manage canteen menu items and customer orders. It allows users to manage food and drink items, create orders, calculate totals with an optional student discount, and monitor order history. The system uses a graphical user interface built with Java Swing and stores its records in CSV text files.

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
| **Abstract class** | MenuItem is an abstract class with an abstract computePrice() method. |
| **Interface** | Discountable is implemented by Meal, Drink, and Order. MenuStore and OrderStore define storage operations. |
| **Method Overloading** | Order provides overloaded addItem() methods. |
| **Factory Pattern** | MenuItemFactory creates menu item objects based on their types. |
| **File handling** | File loading and saving use `BufferedReader` and `BufferedWriter` with try-with-resources to persist menu items and order records. |
| **Custom exceptions** | Domain-specific exceptions (such as invalid input, duplicate ID, out-of-stock/unavailable item, or invalid order state) caught by the UI to show clear dialogs. |
| **Exception Handling** | Try-catch statements and try-with-resources are used when handling file operations and invalid data. |

## How to Run

**Requirements:** Java Development Kit (JDK) 21, Visual Studio Code or another Java-compatible IDE, Java source files included in the project

**Option 1: Using Visual Studio Code**

1. Install JDK 21 on your computer.

2. Open Visual Studio Code.

3. Select File → Open Folder.

4. Choose the extracted CS214_FinalProject_GroupieV2.java project folder.

5. Make sure the Java files and folders are visible inside src.

6. Open src/Main.java.

7. Click Run above the main() method.

Make sure the program runs with the project folder as its working directory so it can locate the data folder.

**Option 2: Using the Terminal**

1. Open a terminal in the main project folder, CS214_FinalProject_GroupieV2.java.

2. Compile all Java source files:
```bash

javac -d out $(find src -name "*.java")
 ```

3. Run the application:
```bash
java -cp out Main
```
*Important:* Run the commands from the main project folder, not from inside src, because the application uses relative paths to locate its data files.

## Screen 1: Main Window

![ss1](screen1.png)

| Button | What it does |
| :--- | :--- |
| **Add Item** | Opens the item dialog to add a new menu item |
| **Edit Item** | Opens the item dialog to update the selected menu item |
| **Delete Item** | Removes the selected menu item after confirmation |
| **New Order** | Opens the order dialog to select items, quantities, and customer details |
| **Complete / Cancel Order** | Updates the status of a selected order and computes the total |
| **Order Summary / Totals** | Displays active orders, pending amounts, or daily sales totals |
| **History** | Opens the log of recorded orders |

Example for searching an item.

Search results for sinigang:

![ss2](screen2.png)

## Screen 2: Equipment Dialog (Add and Edit)
The Menu screen allows users to manage the canteen's available food and drink items.
Users can:
View the existing menu.
Add new menu items.
Search for menu items.
Edit existing menu item information.
Change item availability.
Delete menu items.

Add:
![ss3](screen3.png)

Edit:
![ss4](screen4.png)

## Screen 3: New Order
The New Order screen allows users to create customer orders.
Users can:
Enter the customer's name.
Select an available menu item.
Set the quantity.
Add items to the order.
View the items in the cart.
Apply the 10% student discount.
View the calculated total.
Place the order.

![ss5](screen5.png)

## Screen 4: Order History
The Order History screen allows users to manage previously created orders.
Users can:
View saved orders.
Search for a specific order.
View order details.
Change an order's status to Served or Cancelled.
Delete an order.

![ss6](screen6.png)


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
| `data/menu.csv` | One menu item per line: ID, category/type, name, price, availability/extra fields | `M-001,Meal,Chicken Adobo w/ Rice,65.00,Available` |
| `data/orders.csv` | One recorded order per line: order ID, date/time, customer, items, total, status | `ORD-001,2026-12-07,Juan Dela Cruz,M-001 x1,65.00,Completed` |
| `data/menu_damaged_sample.csv` | A file with deliberate mistakes, used to test the damaged-line handling | `M-002,Meal,Sinigang,not_a_price` |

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
| Date 1 | Nicole Rhyz N. Pentecostes | Wrote the SRS draft: scope, requirements, use cases, and wireframes | `SRS.md` |
| Date 2 | Trisha Lei N. Olay | Wrote the model classes and validation rules | `model/*`, `Validator` |
| Date 3 | Mary Grace B. Orcales | Wrote custom exceptions, storage classes, and ordering service | `exceptions/*`, `storage/*`, `service/*` |
| Date 4 | Ma. Camille O. Resare | Built the main window and order/history dialogs | `gui/*` |
| Date 5 | Everyone | Code review, testing, screenshots, and final documentation updates | All packages, `SRS.md`, `README.md` |

## Credits and Sources
* Java documentation and course learning materials were used as references for Java programming concepts.
* ChatGPT (OpenAI) was used as an AI assistance tool for guidance, code review, documentation preparation, and project-related explanations.
* [Add any other tutorials, websites, tools, or references used by the group.]

## Statement of Originality

We confirm that this project is our own work, that all sources are credited above, and that all data in the program is fake.

| Member | Signature (typed name) | Date |
| :--- | :--- | :--- |
| Trisha Lei N. Olay | Trisha Lei N. Olay | 2026-12-08 | 
| Mary Grace B. Orcales | Mary Grace B. Orcales | 2026-12-08 | 
| Ma. Camille O. Resare | Ma. Camille O. Resare | 2026-12-08 | 
| Nicole Rhyz N. Pentecostes | Nicole Rhyz N. Pentecostes | 2026-12-08 |