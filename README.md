# Electricity Bill Calculator

A beginner-friendly electricity billing dashboard. Use the standalone `index.html` page directly in a browser, or run the Java Swing application with the JDK. Both versions show bill, usage, and highest-slab cards, validate input, and calculate the bill progressively.

## Open the browser dashboard

Open `index.html` in a web browser (double-click the file, or open it from your browser). No server, installation, or internet connection is needed. Enter the consumer details and units, then select **Calculate bill**. The dashboard displays the estimate and per-slab breakdown. **Clear** resets the form and results.

## Sample billing rates

The rates are illustrative and are not official electricity tariffs. They are applied progressively:

- First 100 units: ₹1.50 per unit
- Next 100 units (101–200): ₹2.50 per unit
- Units above 200: ₹4.00 per unit

For example, 250 units cost `100 × 1.50 + 100 × 2.50 + 50 × 4.00 = ₹600.00`.

## Requirements

- JDK 8 or newer
- Visual Studio Code
- The **Extension Pack for Java** in VS Code (recommended)

## Run in Visual Studio Code

1. Open this project folder in VS Code.
2. Open `Main.java`. If prompted, allow VS Code to configure the Java project.
3. Select **Run** above the `main` method, or click the Java run button in the editor.

## Run from a terminal

Open a terminal in the project folder and run:

```text
javac Main.java
java Main
```

On Windows, the same commands work in PowerShell or Command Prompt. Make sure `java` and `javac` are available on your PATH.

## Using the calculator

Enter a consumer name, consumer number, and a whole number of units consumed. Select **Calculate Bill** to update the dashboard and view the consumer bill details. **Clear** resets the form and dashboard, and **Exit** closes the application. Empty fields, non-numeric units, and negative units are rejected.
