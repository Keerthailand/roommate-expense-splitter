# Roommate Expense Splitter

A Java desktop app that tracks shared household expenses and tells roommates who owes whom.

## Project Goal
Roommates split groceries, utilities, and takeout all the time, and it's easy to lose track of who paid for what. This app keeps every shared expense in one place, works out each person's balance, and shows the payments needed to settle up.

## Features (MVP)
- Add and remove roommates
- Log an expense with who paid, the amount, and who it's split between
- Split costs equally or by custom amounts
- See how much each person owes or is owed
- Get a "settle up" plan with a short list of payments
- Data saves automatically and loads the next time you open the app
- Pop-up errors for bad input, like negative amounts or splits that don't add up

## How to Run

### In IntelliJ IDEA
1. Open the project in IntelliJ IDEA.
2. Run `src/Main.java`.

To run the tests, right-click the `tests` folder and choose **Run 'All Tests'**.

### From the command line (Java 17 or newer)
```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

Your data is saved in the `data/` folder as `people.csv` and `expenses.csv`.

## How to Use It
- **People tab:** add or remove roommates.
- **Expenses tab:** enter what the expense was, the amount, who paid, and how to split it, then click **Add expense**.
- **Balances tab:** see who owes whom and how to settle up.

## Future Plans
- Edit or delete past expenses
- Mark debts as paid
- Recurring bills like rent and Wi-Fi
- Expense categories
- Monthly summary export
- Multi-device support so each roommate can log from their own computer

## Tech Stack
- **Language:** Java 17
- **User interface:** Java Swing
- **Data storage:** CSV files
- **Testing:** JUnit 5
- **IDE:** IntelliJ IDEA
- **Version control:** Git and GitHub


## Build Plan
1. Set up the GitHub repo and the project folders
2. Create the basic classes for people, expenses, and the household
3. Add equal and custom bill splitting
4. Add error checks for bad input
5. Calculate who owes whom
6. Build the "settle up" feature
7. Save and load data from files
8. Build the Swing window and connect it to the logic
9. Polish, test, and finish the README

## Project Structure
```
├── src/
│   ├── Main.java          Starts the app
│   ├── model/             Person, Splittable, Expense, EqualExpense, CustomExpense, Household
│   ├── logic/             BalanceCalculator, SettleUpPlanner, Payment
│   ├── storage/           FileManager (CSV save and load)
│   ├── exceptions/        InvalidExpenseException, PersonNotFoundException
│   └── gui/               MainWindow, PeoplePanel, ExpensesPanel, BalancesPanel
├── tests/                 JUnit tests (model, logic, storage)
├── data/                  Save files (created when the app runs)
└── docs/                  Eisenhower Matrix and System Diagram
```

## Docs
- [Eisenhower Matrix](docs/EISENHOWER_MATRIX.md)
- [System Diagram](docs/system-diagram.drawio.png)
