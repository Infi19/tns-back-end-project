# Online Food Delivery System

A console-based food delivery application built with Java and JDBC.

> [!NOTE]
> This project was developed as part of the **TNS India Training** program.

## Prerequisites
1.  **Java JDK** (8 or higher)
2.  **MySQL Server**
3.  **MySQL JDBC Driver** (Connector/J)

## Setup

### 1. Database Setup
1.  Open your MySQL client (Workbench, CLI, etc.).
2.  Run the `schema.sql` script located in the project root.
    ```sql
    source d:/projects/online food delivery system/schema.sql
    ```
    (Or copy-paste the content into your SQL editor).

### 2. Configure Connection
1.  Open `src/com/fooddelivery/util/DBConnection.java`.
2.  Update the `USER` and `PASSWORD` constants to match your MySQL credentials.
    ```java
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";
    ```

### 3. Build and Run
1.  Open a terminal in the project root.
2.  Run the compile script:
    ```cmd
    compile.bat
    ```
3.  Run the application:
    ```cmd
    java -cp "bin;lib/mysql-connector-j-8.0.33.jar" com.fooddelivery.Main
    ```
    *Note: You need to download the MySQL JDBC driver jar and place it in a `lib` folder, or update the classpath in the command to point to where your jar is located.*

## Features
- **User Authentication**: Register and Login.
- **Browse Restaurants**: View list of restaurants.
- **View Menu**: Select a restaurant to see its menu.
- **Order**: Add items to cart and checkout.
- **History**: View past orders.
