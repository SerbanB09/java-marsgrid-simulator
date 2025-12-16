# MarsGrid – Energy Management Simulator (Java)

## Overview
MarsGrid is a command-line Java application that simulates the management of an energy network for a Mars colony. The project models energy production, consumption, and storage while ensuring system stability through prioritization and automated decision-making.

Developed as a university assignment, the project focuses on object-oriented programming principles, exception handling, and clean architectural design.

---

## Key Features
- Simulation of an energy grid using discrete time steps (ticks)
- Energy producers: solar panels, wind turbines, nuclear reactor
- Energy consumers with priority levels (life support, laboratories, lighting)
- Battery-based energy storage
- Automatic energy balancing and deficit handling
- Consumer triage based on priority when energy is insufficient
- BLACKOUT detection when critical systems cannot be powered
- Full control via command-line interface (CLI)

---

## Object-Oriented Design
- Abstract base classes for shared behavior (`ComponentaRetea`)
- Inheritance and polymorphism for producers and consumers
- Centralized grid logic managed by `GridController`
- Robust exception handling and input validation
- Clear separation of responsibilities between components

---

## Project Structure
```
.
├── app/
│   ├── App.java
│   ├── GridController.java
│   ├── ComponentaRetea.java
│   ├── ProducatorEnergie.java
│   ├── ConsumatorEnergie.java
│   ├── PanouSolar.java
│   ├── TurbinaEoliana.java
│   ├── ReactorNuclear.java
│   ├── SistemSuportViata.java
│   ├── LaboratorStiintific.java
│   ├── SistemIluminat.java
│   └── Baterie.java
├── README.md
```

---

## Build & Run
Compile and run the application using:

```bash
javac app/*.java
java app.App
```

The program reads commands from standard input and prints the simulation output to standard output.

---

## Command Documentation

All commands are selected by entering a numeric code, followed by the required arguments.

### 0 – Add Energy Producer
```
0 <type> <id> <specific_power>
```
- `<type>`: `solar`, `turbina`, `reactor`
- `<specific_power>`: maximum (solar), base (wind), or constant (reactor) power

---

### 1 – Add Energy Consumer
```
1 <type> <id> <power_demand>
```
- `<type>`: `suport_viata`, `laborator`, `iluminat`
- Consumer priority is assigned automatically by type

---

### 2 – Add Battery
```
2 <id> <max_capacity>
```
- `<max_capacity>` must be a positive value

---

### 3 – Next Tick (Simulation Step)
```
3 <sun_factor> <wind_factor>
```
- Factors are decimal values between 0 and 1
- Triggers production, consumption, battery usage, triage, or BLACKOUT

---

### 4 – Set Component Status
```
4 <component_id> <status>
```
- `<status>`: `true` (operational) or `false` (defective)

---

### 5 – Grid Status
```
5
```
Displays the detailed current state of the grid.

---

### 6 – Event History
```
6
```
Displays all recorded major events (triage actions, BLACKOUTs).

---

### 7 – Exit
```
7
```
Stops the simulation and exits the application.

---

## Technologies & Concepts
- Java
- Object-Oriented Programming (OOP)
- Inheritance, polymorphism, abstraction
- Exception handling
- Collections
- Command-line applications
- Algorithmic decision-making

---

## Notes
- Data does not persist between application runs.
- Error messages and outputs do not use diacritics.
- The focus is on backend logic rather than user interface.
