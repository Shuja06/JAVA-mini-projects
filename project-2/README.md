# 🃏 Memory Game (Java)

A simple **console-based memory matching game** written in Java.  
The player flips two cards at a time and tries to find all matching pairs.  

---

## 🎮 Game Rules
1. The board contains **8 cards (4 pairs)**, shuffled randomly.
2. At the start, all cards are hidden (`" "`).
3. The player selects two indexes per turn:
   - If the cards match → they remain visible.
   - If they don’t match → they are flipped back.
4. The game ends when all pairs are found.

---

## 📂 Folder Structure
.
├── src # Source code (.java files)
│ └── App.java
├── bin # Compiled .class files (auto-generated)
├── lib # Dependencies (if any)
└── README.md # Project documentation


---

## 🚀 How to Run
1. Compile the program:
   ```bash
   javac App.java

2. Run the program:
   java App

## Features

Shuffles cards randomly every game (Collections.shuffle()).
Tracks matched pairs.
Prevents invalid or repeated index inputs.
Simple text-based interface.

## Example Gameplay

Welcome to the Memory Game!
|   |   |   |   |   |   |   |   |
Enter index of first card to flip:
0
| B |   |   |   |   |   |   |   |
Enter index of second card to flip:
1
| B | A |   |   |   |   |   |   |
Sorry, those cards don't match.
|   |   |   |   |   |   |   |   |
Enter index of first card to flip:
0
| B |   |   |   |   |   |   |   |
Enter index of second card to flip:
3
| B |   |   | C |   |   |   |   |
Sorry, those cards don't match.
|   |   |   |   |   |   |   |   |
Enter index of first card to flip:
3
|   |   |   | C |   |   |   |   |
Enter index of second card to flip:
5
|   |   |   | C |   | D |   |   |
Sorry, those cards don't match.
|   |   |   |   |   |   |   |   |
Enter index of first card to flip:
6
|   |   |   |   |   |   | D |   |
Enter index of second card to flip:
5
|   |   |   |   |   | D | D |   |
You found a pair!
|   |   |   |   |   | D | D |   |
Enter index of first card to flip:
7
|   |   |   |   |   | D | D | A |
Enter index of second card to flip:
1
|   | A |   |   |   | D | D | A |
You found a pair!
|   | A |   |   |   | D | D | A |
Enter index of first card to flip:
2
|   | A | C |   |   | D | D | A |
Enter index of second card to flip:
3
|   | A | C | C |   | D | D | A |
You found a pair!
|   | A | C | C |   | D | D | A |
Enter index of first card to flip:
0
| B | A | C | C |   | D | D | A |
Enter index of second card to flip:
4
| B | A | C | C | B | D | D | A |
You found a pair!
Congratulations, you won!


Enjoy your Game. ☺️

## 👨‍💻 Author
- **Shuja Ali**  
