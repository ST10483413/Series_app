# Series_app

# Series Management Application

A console-based Java application for managing TV series information. The application allows users to capture, search, update, delete, and generate reports for series records, with built-in input validation for age restrictions.

---

## Project Overview

The Series Management Application is a menu-driven Java console program developed as part of a programming module. It demonstrates core Object-Oriented Programming (OOP) principles, data structures, input validation, and console user interface design. All series data is stored in memory using an `ArrayList` for the duration of the program's runtime.

---

## Features

- **Capture a new series** – Add a new series with an ID, name, age restriction, and number of episodes.
- **Search for a series** – Find and display a series by its unique ID.
- **Update series information** – Change the name, age restriction, and number of episodes of an existing series.
- **Delete a series** – Remove a series from the system with a confirmation prompt.
- **Print series report** – Display a formatted report of all series currently stored.
- **Input validation** – Age restriction must be numeric and between 2 and 18; invalid input is rejected with re-entry prompts.
- **Welcome screen and menu navigation** – Clean, user-friendly console interface with clear prompts.

---

## Technologies Used

- **Language:** Java
- **Data Structure:** `ArrayList` (in-memory storage)
- **Input Handling:** `Scanner`
- **Paradigm:** Object-Oriented Programming (OOP)
- **IDE:** Apache NetBeans (project name: `Series`)

---

## File Structure

```
Series/
└── src/
    └── com/
        └── mycompany/
            └── series/
                └── Series.java
```

The entire application is contained in a single class file, `Series.java`, which includes:

- `SeriesModel` – an inner static class that models a TV series (ID, name, age restriction, number of episodes).
- `Series` – the main application class containing the menu, CRUD methods, validation, and reporting logic.

---

## How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher installed.
- Apache NetBeans IDE (recommended) or any Java IDE / command-line compiler.

### Option 1: Run in NetBeans
1. Open the project in **Apache NetBeans**.
2. Right-click the project and select **Run** (or press `F6`).
3. The console will display the welcome screen.

### Option 2: Compile and Run from Command Line
1. Navigate to the `src` folder containing `Series.java`.
2. Compile:
   ```bash
   javac com/mycompany/series/Series.java
   ```
3. Run:
   ```bash
   java com.mycompany.series.Series
   ```

---

## How to Use

1. **Welcome Screen:** Enter `1` to launch the menu, or any other key to exit.
2. **Main Menu:** Choose an option from 1 to 6:
   - `1` – Capture a new series
   - `2` – Search for a series
   - `3` – Update series age restriction
   - `4` – Delete a series
   - `5` – Print series report
   - `6` – Exit application
3. **Age Restriction Validation:** When capturing or updating a series, the age restriction must be a number between **2 and 18**. Invalid entries trigger a re-entry prompt.
4. After each operation, enter `1` to return to the menu or any other key to exit.

---

## Example Usage

```
LATEST SERIES - 2025
Enter (1) to launch menu or any other key to exit
1

Please select one of the following menu items:
(1) Capture a new series
(2) Search for a series
(3) Update series age restriction
(4) Delete a series
(5) Print series report
(6) Exit Application
Enter your choice: 1

CAPTURE A NEW SERIES
2025
Enter the series id: S001
Enter the series name: Stranger Things
Enter the series age restriction: 16
Enter the number of episodes for Stranger Things: 34
Series processed successfully!!!
```

---

## Validation Rules

- **Age restriction** must be numeric and fall within the range **2 to 18** (inclusive).
- Non-numeric input or out-of-range values are rejected with the message:
  > You have entered an incorrect series age!!!
- **Deletion** requires explicit confirmation (`y` or `Y`) before a series is removed.

---

## Learning Outcomes

This project demonstrates:

- Core Java programming and console application design
- Object-Oriented Programming (classes, constructors, encapsulation)
- Use of `ArrayList` for dynamic data storage
- Input validation and error handling
- Menu-driven user interface logic
- Code documentation with inline comments

---

## Limitations

- **In-memory storage only** – data is lost when the application exits (no file or database persistence).
- **Single-user console application** – no concurrency or multi-user support.
- **No edit of series ID** – the ID is used as a unique identifier and is not updatable after capture.

---

## Future Improvements

- Add file or database persistence (e.g., text files, SQLite) so data is retained between sessions.
- Prevent duplicate series IDs during capture.
- Add sorting and filtering options in the report.
- Implement a graphical user interface (GUI) using JavaFX or Swing.
- Add unit tests using JUnit.

---

## Author

- **Student Name:** Thato Maleka
- **Student Number:** ST10483413
- **Module:** *(Insert module code and name)*
- **Institution:** *(Insert institution name)*
- **Year:** 2025

---

## License

This project was developed for academic purposes.  
© 2025 Thato Maleka. All rights reserved.
```

---

