# Multithreaded Clock Application in Java

## Project Overview
This project implements a simple **clock application** in Java using **threads**.  
The goal is to explore the **Java Thread model**, demonstrate the use of **thread priorities**, and simulate a real-world scenario of keeping and displaying time concurrently.

---

## Features
- Displays the **current time and date** in format: `HH:mm:ss dd-MM-yyyy`
- Uses **two threads**:
    - **Updater Thread**: Continuously updates the current time.
    - **Displayer Thread**: Prints the current time to the console.
- Demonstrates **thread priorities**:
    - **Displayer Thread → High priority**
    - **Updater Thread → Low priority**
- Runs **continuously** until program termination.

---

##  Code Explanation
1. **Clock Class**
    - Maintains the `currentTime` as a shared variable.
    - Provides methods:
        - `startUpdating()` → runs a thread that updates the time every 500ms.
        - `startDisplaying()` → runs a thread that prints the time every 1 second.

2. **Threads**
    - **Updater Thread**: Uses `Thread.MIN_PRIORITY`.
    - **Displayer Thread**: Uses `Thread.MAX_PRIORITY`.

3. **Synchronization**
    - `volatile` keyword ensures the latest value of `currentTime` is visible across threads.

---

##  How to Run
1. Compile the project:
   ```bash
   javac Main.java