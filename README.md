# Calculator App

**Calculator App** is a standalone **Java Swing calculator** with a modern, minimalistic UI built using **FlatLaf**.  
It supports basic arithmetic operations and provides an intuitive interface for desktop users.

---

## Overview

This application features:

- **Addition, Subtraction, Multiplication, Division**
- **Decimal support** and precision handling
- **Clear (AC) and Backspace** functionality
- **Keyboard input support**
- **Responsive buttons with modern styling** using gradients and rounded panels

The UI includes a gradient display panel, rounded cards for buttons, and color-coded operation buttons for better clarity.

This project is ideal for beginners learning:

- **Java Swing GUI**
- **Event-driven programming**
- **Custom UI components**
- **Look-and-feel libraries (FlatLaf)**

---

## Prerequisites

1. **Java JDK 17 or higher**  
2. **FlatLaf JAR**: [flatlaf-3.6.2.jar](https://www.formdev.com/flatlaf/)  
3. Project folder structure:
CalculatorApp/
├── CalculatorApp.java
└── flatlaf-3.6.2.jar

---

## How to Run

### 1️⃣ Compile

Open a terminal/command prompt in your project folder and run:

**Windows:**
```bash
javac -cp ".;flatlaf-3.6.2.jar" CalculatorApp.java
```

### 2️⃣ Run

**Windows:**
```bash
java -cp ".;flatlaf-3.6.2.jar" CalculatorApp
```
The calculator window will open, ready for use. You can click buttons or use your keyboard for input.

--- 

## Features

- Modern gradient display panel for results
- Rounded button panels for digits and operations
- Color-coded operation buttons (blue for operators, purple for equals)
- AC and Backspace buttons for easy editing
- Keyboard input support for digits, operators, Enter, Backspace, and decimal point

## Future Improvements

- Scientific functions (sin, cos, tan, square root, etc.)
- Memory functions (M+, M-, MR, MC)
- History panel to show past calculations
- Dark/light theme toggle
