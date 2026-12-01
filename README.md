# Billing System (Java)

A console-based billing application written in core Java. Store owners can add products, view the catalogue, generate bills for a product and quantity, and review past bills. All data is saved to text files, so it is kept between runs.

## Features

- **Add products** with an ID, name and price
- **View all products** in the catalogue
- **Generate a bill**: looks up the product by ID, calculates the total for the quantity and saves the bill
- **View bill history**
- Input validation on the main menu so a wrong entry doesn't crash the program

## Concepts used

| Concept | Where |
|---|---|
| Object-oriented programming (classes, encapsulation, getters) | `Product` class |
| DAO pattern (data access kept separate from the menu logic) | `FileDAO` class |
| File I/O with `BufferedReader` / `BufferedWriter` | Saving and loading products and bills |
| try-with-resources | Files are closed automatically, even on errors |
| Exception handling | `IOException`, invalid menu input |
| Collections and `Scanner` | Reading user input in a menu loop |

## Project structure

```
BillingSystem1/BillingSystem/
├── BillingSystem.java   # Product, FileDAO and the main menu
├── products.txt         # product catalogue (id,name,price)
└── bills.txt            # generated bills (productId,name,quantity,total)
```

## How to run

Requires Java 8 or later.

```bash
cd BillingSystem1/BillingSystem
javac BillingSystem.java
java BillingSystem
```

## Sample run

```
--- BILLING SYSTEM ---
1. Add Product
2. View Products
3. Generate Bill
4. View Bills
5. Exit
Enter choice: 3
Enter Product ID: 101
Quantity: 2

--- BILL GENERATED ---
Product: pen
Quantity: 2
Total: Rs.20.0
```

## Possible improvements

- Bills with multiple items and GST calculation
- Store data in MySQL using JDBC instead of text files
- Update and delete products
