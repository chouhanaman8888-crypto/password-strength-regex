# Password Strength Regex Tester (Java Console Application)

## 1️⃣ Project Title & Goal

A Java console program that tests a list of passwords for strength based on length, digits, and special characters.

---

## 2️⃣ Setup Instructions

1. Open a terminal and navigate to the project folder.  
2. Compile the program:
```bash
javac PasswordValidator.java
Run the program:

java PasswordValidator
## 3️⃣ The Logic (How I Thought)
Why I chose this approach:
I used Java regular expressions because they make it easy to check for digits and special characters in a password without writing complex loops. Regex keeps the code clean and readable.

Hardest bug I faced and how I fixed it:
Initially, some passwords that looked valid were failing. The problem was that my regex for special characters didn’t cover all symbols. I fixed it by defining a full set of allowed special characters like !@#$%^&*(),.?":{}|<>.

Password Validation Logic:

Check if the password is at least 8 characters long.

Check if it contains at least one digit using [0-9].

Check if it contains at least one special character using [!@#$%^&*(),.?":{}|<>].

If all conditions are met, the password passes; otherwise, it fails.

4️⃣ Output Screenshots
The program tests the following passwords: ["abc", "123456", "Pass@123", "Admin"].

Example console output:

--- Password Strength Report ---
Password: abc -> FAIL
Password: 123456 -> FAIL
Password: Pass@123 -> PASS
Password: Admin -> FAIL
--------------------------------
Embed a screenshot of your terminal output here for proof.

5️⃣ Future Improvements
If I had more time, I would:

Make password rules configurable, e.g., minimum length or allowed special characters

Add a strength meter (weak, medium, strong)

Include JUnit tests for automated validation

Create a GUI version for easier use