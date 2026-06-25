# FoodChain – Smart Food Delivery & Restaurant Logistics Optimization System

This project contains your original Java DSA algorithms (BST, AVL, BFS, Dijkstra, QuickSort, Segment Tree, Greedy, DP LIS) connected to a PostgreSQL database using JDBC.

## Project Structure
```
FoodChain
│
├── Restaurant.java          (Main console application containing DSA algorithms & UI)
├── DatabaseConnection.java  (Establishes and returns PostgreSQL Connection)
├── FoodChainRepository.java (Handles JDBC PreparedStatement CRUD operations & Reports)
├── FoodChainService.java    (Coordinates business logic and logs synchronization)
├── postgresql-42.7.3.jar    (PostgreSQL JDBC Driver)
└── README.md                (This guide)
```

---

## 1. Database Setup

Ensure PostgreSQL is running on your machine. Using your preferred database client (e.g. `psql`, pgAdmin, or DBeaver), connect to PostgreSQL and run the following SQL commands:

```sql
-- Create the database (if it doesn't already exist)
CREATE DATABASE foodchain_db;

-- Connect to foodchain_db and create the existing table
CREATE TABLE foodchain (
    order_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    restaurant_name VARCHAR(100),
    food_name VARCHAR(100),
    category VARCHAR(50),
    quantity INT,
    price DECIMAL(10, 2),
    total_amount DECIMAL(10, 2),
    delivery_partner VARCHAR(100),
    source VARCHAR(100),
    destination VARCHAR(100),
    delivery_status VARCHAR(50),
    rating DECIMAL(3, 2),
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

---

## 2. Compilation

To compile the project in VS Code or using a standard terminal, navigate to the `FoodChain` directory and compile all Java files with the PostgreSQL JDBC Driver JAR on the classpath:

### Windows (CMD/PowerShell)
```cmd
javac -cp ".;postgresql-42.7.3.jar" Restaurant.java DatabaseConnection.java FoodChainRepository.java FoodChainService.java
```

### macOS/Linux
```bash
javac -cp ".:postgresql-42.7.3.jar" Restaurant.java DatabaseConnection.java FoodChainRepository.java FoodChainService.java
```

---

## 3. Running the Application

After compiling, run the menu-driven application:

### Windows (CMD/PowerShell)
```cmd
java -cp ".;postgresql-42.7.3.jar" Restaurant
```

### macOS/Linux
```bash
java -cp ".:postgresql-42.7.3.jar" Restaurant
```

---

## How It Works

1. **Main Menu**: Options 2 to 8 run your original DSA algorithms (AVL Tree, BFS Graph, Dijkstra, QuickSort, Segment Tree, Greedy, DP LIS) completely unchanged.
2. **Order Management (Option 1)**: Selecting Option 1 enters a dedicated sub-menu:
   - **Place Order**: Prompts you for order inputs. It inserts the Order ID locally into your **BST** (retaining your BST insertion logic) and synchronizes the full record into **PostgreSQL** using `INSERT`.
   - **Display Orders**: Fetches all orders from **PostgreSQL** using a `SELECT *` query and presents them in a formatted table on the console.
   - **Search Order**: Searches the local **BST** for the key. Additionally, it executes a parameterized query to fetch the full record from **PostgreSQL** and prints the details.
   - **Update Order**: Queries the database by ID and allows updating fields which are then updated in both the **BST** and **PostgreSQL**.
   - **Cancel Order**: Deletes the node from the local **BST** and executes a `DELETE` query in **PostgreSQL**.
   - **Database Reports**: Runs aggregation queries (Count, Sum, Avg) directly in **PostgreSQL** to output metrics (Total Orders, Total Revenue, Delivered count, Pending count, and the Highest Rated Outlet).
