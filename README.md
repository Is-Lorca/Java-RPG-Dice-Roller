# RPG Dice Roller 🎲

A simple **console-based RPG dice rolling application** written in Java.  
This project was created to simulate tabletop RPG dice mechanics, including multiple dice rolls and the classic **advantage/disadvantage system**, while practicing core Java programming concepts.

---

## 💻 Technologies Used

- Java
- `Scanner` class for user input
- `Random` class for dice rolling
- `ProcessBuilder` for console screen clearing
- Console output with `System.out.print` and `System.out.printf`
- ANSI-style ASCII art for dice visualization
- Basic exception handling (`IOException`, `InterruptedException`)

---

## 📚 Project Purpose

This project was developed to practice and reinforce:

- Programming logic
- Java syntax and structure
- Methods and return values
- Conditional statements (`if/else`, `switch`)
- Loops (`while`, `do/while`, `for`)
- User input validation
- Random number generation
- Console-based UI organization
- Simulation of tabletop RPG mechanics

It is part of my personal Java learning portfolio and represents my progress in building interactive console applications using Java.

---

## ▶️ How It Works

1. The program starts by displaying a welcome banner.
2. The user selects which dice to roll:
   - d4
   - d6
   - d20
3. The user can enable **advanced settings** (advantage or disadvantage rolls).
4. The user chooses how many dice will be rolled.
5. Each dice roll is displayed individually.
6. The total result of the roll is calculated and shown.
7. If advantage or disadvantage is enabled:
   - A second roll is performed.
   - The higher result is selected for **advantage**.
   - The lower result is selected for **disadvantage**.
8. The program loops until the user chooses to exit.

---

## 📌 Features

- Support for multiple RPG dice:
  - d4
  - d6
  - d20
- Rolling multiple dice at once
- Automatic sum of all dice rolls
- Advantage and disadvantage mechanics (RPG standard)
- ASCII/ANSI dice visualization for:
  - d6
  - d20
- Cross-platform console screen clearing:
  - Windows
  - Linux
  - macOS
- Input validation to prevent invalid values
- Clean and immersive terminal-based experience

---

## 🚀 How to Run

1. Make sure you have Java installed on your system.
2. Clone this repository.
3. Compile the program:
   ```
   javac Main.java
   ```
4. Run the program:
    ```
    java Main
    ```
---

## 📝 Notes

This project focuses on simplicity, clarity, and RPG mechanics rather than advanced Java features.

The main goal was to simulate a tabletop RPG dice roller while strengthening fundamental Java skills and creating a fun, interactive console application.