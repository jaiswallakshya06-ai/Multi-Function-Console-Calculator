Multi-Function Console Calculator
A command-line Multi-Function Console Calculator written in Java. This modular, menu-driven application performs standard arithmetic as well as advanced mathematical operations with built-in input validation and error handling.
Features
Basic Arithmetic Operations:
Addition (+)
Subtraction (-)
Multiplication (*)
Division (/) with division-by-zero protection
Modulus (%) with zero-divisor protection
Advanced Mathematical Functions:
Exponentiation / Power (x^y) using Math.pow()
Square Root (\sqrt{x}) using Math.sqrt() with negative-input validation
Factorial (n!) for non-negative integers (0 \le n \le 20)
Modular & Menu-Driven Interface: Clean, continuous command-line menu loop using Java's modern switch expressions (->) for multiple sequential calculations.
Technologies & Concepts Used
Language: Java (JDK 14+ for arrow switch expressions)
Core Concepts:
Modular Static Method Decomposition (binaryOp, handleSqrt, handleFactorial)
Control Flow & Looping (while, arrow switch expressions)
Standard Libraries (java.util.Scanner, java.lang.Math)
Defensive Input & Edge-Case Validation (division by zero, negative square roots, long overflow prevention for factorials)
Project Structure
