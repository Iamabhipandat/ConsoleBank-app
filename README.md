🏦 Console Bank Application (Java)

This is a console-based banking app made using Java.
It’s a small project where you can perform basic banking operations like opening an account, depositing money, withdrawing cash, transferring money, and checking transaction history — all from the terminal.

✨ Features

Open a new account (Savings or Current)

Deposit money into your account

Withdraw money with balance check

Transfer money between accounts

View transaction history

All data is handled in memory (no database yet)

🛠️ Tech Used

Language: Java

Concepts: OOP (Encapsulation, Abstraction, Inheritance, Polymorphism)

Collections: List, Map

Architecture: Layered (Domain → Repository → Service → App)

📁 Project Structure
src/
 ├── app/
 │    └── Main.java
 ├── domain/
 │    ├── Account.java
 │    └── Transaction.java
 ├── repository/
 │    ├── AccountRepository.java
 │    └── TransactionRepository.java
 ├── service/
 │    ├── BankService.java
 │    └── impl/
 │         └── BankServiceImpl.java

▶️ How to Run

Clone this repo:

git clone https://github.com/<your-username>/ConsoleBankApp.git


Open it in your IDE (like IntelliJ or VS Code).

Run the Main.java file.

Follow the console menu to perform banking operations.

🧠 What I Learned

While building this, I practiced:

OOP principles in Java

Working with collections (List, Map)

Handling input/output in console

Designing code using layered architecture

🚀 Future Plans

Add database (MySQL / JDBC) for permanent data storage

Add login/signup feature

Create a GUI version using JavaFX

Add proper logging and validation

👨‍💻 About Me

Hi! I’m Abhinav Tiwari, a B.Tech CSE student learning Java, Spring Boot, DSA, and full-stack development.
I love building small projects like this to strengthen my logic and coding skills.

🤝 Contributions

Suggestions and contributions are always welcome!
If you find a bug or have an idea, feel free to open an issue or pull request.
