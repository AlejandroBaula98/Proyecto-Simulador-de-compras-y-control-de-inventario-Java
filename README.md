# 🛒 Shopping Cart and Inventory Simulator

An academic Java Swing desktop application that simulates shopping carts and inventory validation for multiple customers. The project uses arrays and two-dimensional matrices to manage a product catalog, calculate purchase totals, and generate session-based reports.

## 🛠️ Technologies and Concepts

- Java 21
- Java Swing (JOptionPane)
- Apache NetBeans
- Object-Oriented Programming
- Arrays and Two-Dimensional Matrices
- Input Validation
- Inventory Aggregation and Reporting

## System Functionality

| Module | Description | Implementation |
|---|---|---|
| Demo Login | Validates predefined demonstration accounts and limits login attempts. | `InicioDeSesion` |
| Customer Registration and Shopping Cart | Registers customers and records selected product quantities. | `Registro` |
| Purchase Totals and Stock Validation | Aggregates demand across all carts, validates available stock, and calculates purchase totals. | `ProcesoDespliegue` |
| Purchase Summary | Displays each customer's selected products and calculated spending. | `Visualizacion` |
| Reports | Displays spending by customer and identifies the most purchased products. | `Informes` |

## Data Structures

The application uses arrays to store products, prices, initial stock quantities, customer names, and purchase totals.

A 5 × 10 integer matrix stores quantities across five customer slots and ten products. Each row represents a customer and each column represents a product.

Column totals represent aggregate demand for stock validation. Each customer's purchase total is calculated by multiplying the quantities in their row by the corresponding product prices.

Prices are represented in Costa Rican colones (CRC), and data is stored in memory during each session.

## Repository Structure

```text
Shopping-Cart-and-Inventory-Simulator/
├── src/
│   ├── InicioDeSesion.java
│   ├── Registro.java
│   ├── ProcesoDespliegue.java
│   ├── Visualizacion.java
│   └── Informes.java
├── nbproject/
├── dist/
│   └── SimuladordeComprasenL_nea.jar
├── build.xml
├── .gitignore
└── README.md
```

## 🚀 Installation and Execution

### Requirements

- Java 21 or later
- A desktop environment with graphical support
- Apache NetBeans (optional, for development)

### Run the Executable

1. Download the repository using Code > Download ZIP.
2. Extract the ZIP file.
3. Open a terminal in the extracted project folder.
4. Run:

```bash
java -jar dist/SimuladordeComprasenL_nea.jar
```

The original application interface is in Spanish.

### Demo Login

Use the following local demonstration account:

- Username: `admin`
- Password: `123`

These hardcoded credentials are for the academic simulation only, not production authentication.

### Run from Source

Open the repository folder in Apache NetBeans with JDK 21 and run the project. The entry point is `InicioDeSesion.java`.

## Example Workflow

1. Log in using the demo account.
2. Register two fictional customers and add products to their carts.
3. Select the totals and stock validation option.
4. Review the combined demand, remaining stock, and purchase totals.
5. View the purchase summary or generate spending and product reports.

## Limitations

- The catalog contains ten predefined products, and the matrix has five customer slots. Do not register additional customers after the fifth.
- Data is session-based; no database or persistent inventory is implemented.
- Stock validation and purchase totals are calculated in a separate menu option. Recalculate totals after changing carts.
- Authentication is for demonstration purposes only.
- This project simulates purchasing; it does not process real payments.

## Skills Demonstrated

- Java desktop application development
- Object-oriented programming
- Array and matrix manipulation
- Input validation
- Purchase calculations
- Inventory validation
- Report generation

## Project Context

Developed as an academic project to demonstrate foundational Java programming, data structures, and the implementation of a graphical purchasing simulation.
