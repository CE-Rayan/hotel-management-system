# Hotel Management System

A Java application for managing hotel rooms, reservations, customers, and staff. It was built as a three-person university team project in two phases:

- **Phase 1** ([`phase-1/`](phase-1)): a console application
- **Phase 2** ([`phase-2/`](phase-2)): a version with linked lists and a Swing GUI

**Course:** CSC 113 | **Level:** 5

This README covers the parts I worked on.

## My Contribution

My contribution is the full UML design of the system, the people side and the console program in Phase 1, and the graphical interface in Phase 2.

### UML design

I designed the complete UML class diagram for Phase 1 of the project. It covers the core classes (hotel, rooms, reservations, customers, employees, and managers) with their attributes, methods, and relationships.

![UML class diagram](screenshots/uml_class_diagram.png)

Simple getters and setters are left out to keep the diagram readable.

PDF version: [Hotel_UML.pdf](phase-1/Hotel_UML.pdf)

### Phase 1: Person hierarchy, interface, and main program

| File | What I built |
| --- | --- |
| `person.java` | Abstract base class with the shared personal data, age calculation, and an abstract `display()` method |
| `customer.java` | Making and cancelling reservations, loyalty points, a 10% discount method for customers with 100+ points, and an adult check |
| `employe.java` | Salary, overtime hours, guest check-in, and bonus calculation |
| `manager.java` | Extends the employee class with adding and removing rooms |
| `interfac.java` | Interface that defines `calculateBonus()` |
| `test.java` | Main program with separate customer, manager, and employee menus |

**Concepts I used:** UML class design, abstraction, inheritance, polymorphism, interfaces, and encapsulation.

### Phase 2: GUI development

| File | What I built |
| --- | --- |
| `AdminInputFrame.java` | Input window for adding rooms and employees. It rejects duplicate room numbers and shows a message when an entry is invalid |
| `AdminDisplayFrame.java` | Read-only, scrollable window that lists all rooms and staff members |

**Tools I used:** Java Swing (`JFrame`, `JTextField`, `JButton`, `JTextArea`, `JScrollPane`, `JOptionPane`), `GridLayout`, and action listeners.

| Input window | Display window |
| --- | --- |
| ![Input window](screenshots/input_frame.png) | ![Display window](screenshots/display_frame.png) |

## How to Run

You need JDK 8 or later. Run each set of commands from the project's root folder.

**Phase 1 (console)**

```bash
cd phase-1
javac -encoding UTF-8 -d out hotel_management/*.java
java -cp out hotel_management.test
```

**Phase 2 (GUI)**

```bash
cd phase-2
javac -encoding UTF-8 -d out phase_2/*.java
java -cp out phase_2.testt
```

## Author

**Rayan Al Quwayi**
