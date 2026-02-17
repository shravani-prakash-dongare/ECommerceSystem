##  E-COMMERCE SYSTEM


Object-Oriented Programming Project Documentation
## Project Overview
📌 Project Title
E-Commerce System Using Java (OOP Based Console Application)
🎯 Project Goals
The goal of this project is to design and implement a console-based E-Commerce System using Java that demonstrates core Object-Oriented Programming (OOP) principles.
The system simulates real-world online shopping functionality including:
Product management
Shopping cart operations
Order processing
Discount calculation
GST calculation
Customer management

🎯 Project Objectives
Design a proper OOP class hierarchy
Implement inheritance and polymorphism
Use abstraction and encapsulation
Organize code using packages
Implement discount logic based on product type
Manage orders with tax calculation
Demonstrate real-world OOP design principles



## 2️⃣ Setup Instructions
💻 System Requirements
Java JDK 8 or above
Eclipse / IntelliJ IDEA
Windows / Mac / Linux

🔧 Installation & Execution Steps
Install Java JDK
Install Eclipse or IntelliJ
Create a new Java Project
Create package structure:
Com.ecommerce
com.ecommerce.products
com.ecommerce.cart
com.ecommerce.orders
com.ecommerce.customers
Add all class files into respective packages
Run Main.java




## 3️⃣ Code Structure
📁 Project Directory Structure
src/com/ecommerce/
│
├── products/
│   ├── Product.java
│   ├── ElectronicsProduct.java
│   ├── ClothingProduct.java
│   └── BookProduct.java
│
├── cart/
│   ├── CartItem.java
│   └── ShoppingCart.java
│
├── customers/
│   └── Customer.java
│
├── orders/
│   ├── Order.java
│   └── OrderManager.java
│
└── Main.java


## 📦 Package Explanation
products package
Contains product hierarchy and discount logic.
cart package
Handles shopping cart operations.
customers package
Manages customer details and cart ownership.
orders package
Handles order creation and GST calculation.



## 4️⃣ UML Class Diagram

           




##  5️⃣ Inheritance Hierarchy


## 6️⃣ Polymorphism Examples
Runtime Polymorphism
for (Product p : products) {
    p.displayInfo();
}
Different subclasses override displayInfo() and calculateDiscount().
This demonstrates dynamic method dispatch.



## 7️⃣ System Architecture


## 8️⃣ Technical Details

🧠 OOP Concepts Used
1. Abstraction
Product class is abstract.
2. Inheritance
Product subclasses extend Product.
3. Polymorphism
Method overriding for discount calculation.
4. Encapsulation
Private/protected fields with getters.
5. Has-A Relationships
Customer has ShoppingCart


ShoppingCart has CartItem


Order has ShoppingCart



## 9️⃣ Algorithms Explanation
🛒 Add to Cart Algorithm
User enters product ID
Search product in list
Create CartItem object
Add to ShoppingCart list
Update total



💰 Discount Calculation Algorithm
Each subclass overrides:
Discount = price × percentage
Final Price = price − discount


🧾 Order Processing Algorithm
Create Order object
Generate unique Order ID
Calculate subtotal
Calculate GST (18%)
Display final amount



## 1️⃣5️⃣ Conclusion
The E-Commerce System successfully demonstrates strong understanding of:
OOP principles


Inheritance hierarchy


Runtime polymorphism


Encapsulation


Modular package design


Business logic separation
The project meets all academic requirements and industry-level OOP standards.

