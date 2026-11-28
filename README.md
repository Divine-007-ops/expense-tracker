# Simple Expense Tracker

A lightweight, console-based Java application that allows users to record, view, and calculate their daily expenses through an interactive command-line menu.

## Features
* **Add Expenses:** Log new expenses with a custom category (e.g., Food, Travel) and amount.
* **View All Expenses:** Display a clean list of all recorded expenses during the current session.
* **Calculate Total Spent:** Automatically sum and display the total amount spent across all entries.
* **Interactive CLI Menu:** Easy-to-use numbered menu loop with input validation for invalid choices.

## Tech Stack
* **Language:** Java (`ArrayList`, `Scanner`)
* **IDE:** IntelliJ IDEA

## Getting Started

### Prerequisites
* **Java Development Kit (JDK):** JDK 8 or higher installed on your machine
* **IDE or Terminal:** IntelliJ IDEA or any Java-compatible environment

### How to Run in IntelliJ IDEA
1. Clone this repository:
   ```bash
   git clone <your-repository-url>
   ```
2. Open the `expense-tracker` folder in **IntelliJ IDEA**.
3. Open `ExpenseTracker.java` in the editor.
4. Click the green **Run** button next to `public static void main(String[] args)` (or press `Shift + F10`).

### How to Run via Terminal
1. Navigate to the folder containing `ExpenseTracker.java`:
   ```bash
   cd path/to/expense-tracker
   ```
2. Compile and run the program:
   ```bash
   javac ExpenseTracker.java
   java ExpenseTracker
   ```

## Example Usage
```text
--- Simple Expense Tracker ---
1. Add Expense
2. View All Expenses
3. Show Total Spent
4. Exit
Choose an option: 1
Enter category (e.g., Food, Travel): Food
Enter amount: 250.50
Saved!

--- Simple Expense Tracker ---
1. Add Expense
2. View All Expenses
3. Show Total Spent
4. Exit
Choose an option: 3
Total Spent: 250.5
```

## Project Structure
```text
expense-tracker/
├── ExpenseTracker.java
└── README.md
```

## Future Improvements
* Save and load expenses from a file (CSV or JSON) so data persists between runs.
* Add category-wise expense filtering and summaries.
* Handle non-numeric input exceptions gracefully.
*