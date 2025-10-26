# Medical Management System (Java)

This project implements a medical management system using Object-Oriented Programming (OOP) in Java.  
It demonstrates inheritance, composition, and exception handling for robust error management.

---

📋 **Description**

The system manages doctors, patients, and medical records through a console-based interface.

🔸 **Person Class**  
Abstract base class representing a person with name, ID, and age.  
Used as a foundation for both Doctor and Patient classes.

🔸 **Doctor Class**  
Inherits from Person.  
Represents a doctor with a specialization and a list of patients (up to five).  
Includes methods for adding and removing patients while validating constraints.

🔸 **Patient Class**  
Inherits from Person.  
Represents a patient in the medical system.

🔸 **MedicalRecord Class**  
Represents a medical record linking a patient and a doctor with a diagnosis.  
Supports changing the treating doctor while handling exceptions safely.

🔸 **Main Program**  
Provides a menu-driven console interface allowing the user to:
- Add doctors and patients  
- Create and delete medical records  
- Reassign doctors to patients  
- View system data and handle errors with custom exceptions

---

🧠 **Concepts Demonstrated**
- Classes and Inheritance  
- Composition  
- Exception Handling  
- Encapsulation  
- Menu-driven Console Programming  

---

🚀 **How to Run**
1. Open the project in **IntelliJ IDEA** or **VS Code**  
2. Compile and run `MedicalManagementSystem.java`  
3. Follow the on-screen menu to manage doctors, patients, and records  

---

Developed by **Haim Galata** as part of the  
**Introduction to Object-Oriented Programming** course (Year 1)
