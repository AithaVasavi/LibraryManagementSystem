# LibraryManagementSystem

📌**Objective**   

A simple console-based Library Management System built in Java using Eclipse IDE.  
This project demonstrates OOP concepts, collections, and file persistence.  

---

🚀 **Features**  

1.Add, List, Issue, and Return books  

2.Register and list users    

3.Maximum 3 books per user  

4.Validation for invalid IDs and duplicate issues  

5.Persistence: Books & Users stored in text files (books.txt, users.txt)  

6.Demonstrates:  

6a.Encapsulation (private fields, getters & setters)  

6b.Composition (Library has Books & Users)  

6c.Collections (ArrayList)  

6d.File I/O (save & load)  

6e.Conditionals & Loops  

---

🛠️ **Tech Stack**  

1.Language: Java  

2.IDE: Eclipse (or IntelliJ/VS Code)  

3.Execution: Console  

---

📂 **Project Structure (Eclipse)**  
JavaLibrarySystem/  
 ├── .classpath  
 ├── .project  
 ├── src/  
 │    └── librarysystem/  
 │          ├── Book.java  
 │          ├── User.java  
 │          ├── Library.java  
 │          └── Main.java  
 ├── data/  
 │    ├── books.txt   # persisted books  
 │    └── users.txt   # persisted users  
 └── README.md  

 ---

 ▶️ **How to Run**  
In Eclipse  

1.Create a new Java Project JavaLibrarySystem.  

2.Create package librarysystem.  

3.Add files: Book.java, User.java, Library.java, Main.java.  

4.Run Main.java → Run As → Java Application.  

---

📝**Sample Output**  
--- Library Menu ---  
1. List all books  
2. List all users  
3. Add a new book  
4. Register a new user  
5. Issue a book  
6. Return a book  
7. Exit  
Select option: 5  
Book id to issue: 2  
User id: 101  
Issued 'Clean Code' to Alice  

Select option: 6  
Book id to return: 2  
User id: 101  
Alice returned 'Clean Code'  

Exiting.Goodbye!  

---

🎯 **Learning Outcomes**  

1.Apply OOP principles in real-world simulation  

2.Use Collections (ArrayList) for dynamic data management  

3.Implement File I/O for persistence  

4.Practice debugging & handling runtime issues  

