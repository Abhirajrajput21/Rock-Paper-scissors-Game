# Rock Paper Scissors Game (Console Edition)

A simple, interactive command-line **Rock, Paper, Scissors** game built using **Java** (or C/C++/Python). This project demonstrates core programming fundamentals, including conditional `if-else` logic, random number generation, and user input handling.

---

## 🎮 How the Game Works

The game runs in the terminal where you compete against the computer. Both you and the computer choose a number representing Rock, Paper, or Scissors:

| Number | Choice |
| :--- | :--- |
| **`0`** | Rock 🪨 |
| **`1`** | Paper 📄 |
| **`2`** | Scissors ✂️ |

### Game Rules:
* **Rock (`0`)** beats **Scissors (`2`)**
* **Scissors (`2`)** beats **Paper (`1`)**
* **Paper (`1`)** beats **Rock (`0`)**
* If both choose the same number, the match is a **Draw**.

---

## ✨ Features

* **Random Computer Moves:** Uses a random number generator to pick `0`, `1`, or `2` unpredictably.
* **User Input Validation:** Handles user choices cleanly via the console.
* **Clear Conditional Logic:** Uses structured `if-else` statements to compare choices and declare the winner.

---

## 🛠️ Tech Stack & Concepts Used

* **Language:** Java *(Update this if you used Python, C++, or C)*
* **Key Concepts:** 
  * Conditional Statements (`if`, `else if`, `else`)
  * Random Number Generation (`Random` class)
  * Console Input/Output (`Scanner` class)

---

## 🚀 How to Run Locally

1. **Clone the repository:**
   ```bash
   git clone https://github.com
   ```
2. **Navigate to the project directory:**
   ```bash
   cd rock-paper-scissor
   ```
3. **Compile and run the program:**
   *(Example for Java — replace `Main` with your actual file name)*
   ```bash
   javac Main.java
   java Main
   ```

---

## 📸 Sample Output

```text
Enter 0 for Rock, 1 for Paper, 2 for Scissors: 0
Computer chose: 2
You Win! Rock beats Scissors.
```

---

## 🔮 Future Improvements

* Add a multi-round tournament mode (Best of 3 or Best of 5).
* Keep track of user and computer scores across rounds.
* Add input error handling for numbers outside `0`, `1`, or `2`.

---
