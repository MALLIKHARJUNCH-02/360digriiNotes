## 🔑 DBMS Keys in MySQL 

In a **Database**, a **Key** is a field (or group of fields) used to **identify records uniquely or create relationships between tables**.

Think of keys like **ID cards** for rows in a table.

Example table:

| student_id | name | email                                   |
| ---------- | ---- | --------------------------------------- |
| 1          | Ravi | [ravi@gmail.com](mailto:ravi@gmail.com) |
| 2          | Anu  | [anu@gmail.com](mailto:anu@gmail.com)   |

Here **student_id** can uniquely identify each student → so it can be a **key**.

---

# 1️⃣ Primary Key

**Definition:**
A **Primary Key** uniquely identifies each row in a table.

Rules:

* Cannot contain **NULL**
* Must be **unique**
* Only **one primary key per table**

### Example

```sql
CREATE TABLE students (
    student_id INT PRIMARY KEY,
    name VARCHAR(50),
    email VARCHAR(50)
);
```

Table:

| student_id | name | email                                   |
| ---------- | ---- | --------------------------------------- |
| 1          | Ravi | [ravi@gmail.com](mailto:ravi@gmail.com) |
| 2          | Anu  | [anu@gmail.com](mailto:anu@gmail.com)   |

✔ `student_id` uniquely identifies every student.

💡 Real-world example

* Aadhaar number
* Passport number
* Employee ID

---

# 2️⃣ Candidate Key

**Definition:**
A **Candidate Key** is any column that **can uniquely identify rows**.

A table can have **multiple candidate keys**.

Example:

| student_id | email                                   | phone  |
| ---------- | --------------------------------------- | ------ |
| 1          | [ravi@gmail.com](mailto:ravi@gmail.com) | 987654 |
| 2          | [anu@gmail.com](mailto:anu@gmail.com)   | 876543 |

Possible candidate keys:

* `student_id`
* `email`
* `phone`

All of these are unique.

From these candidate keys, **one is chosen as Primary Key**.

---

# 3️⃣ Super Key

**Definition:**
A **Super Key** is **any combination of columns that uniquely identifies rows**.

Example table:

| student_id | email                                   | name |
| ---------- | --------------------------------------- | ---- |
| 1          | [ravi@gmail.com](mailto:ravi@gmail.com) | Ravi |
| 2          | [anu@gmail.com](mailto:anu@gmail.com)   | Anu  |

Possible super keys:

* `student_id`
* `student_id + name`
* `student_id + email`
* `email`

💡 A **candidate key is the minimal super key**.

---

# 4️⃣ Alternate Key

**Definition:**
Candidate keys **not selected as Primary Key** are called **Alternate Keys**.

Example:

Candidate keys:

* `student_id`
* `email`

If **student_id** is chosen as **Primary Key**, then:

✔ `email` → **Alternate Key**

---

# 5️⃣ Composite Key

**Definition:**
A **Composite Key** uses **two or more columns together** to uniquely identify rows.

Example: `student_courses`

| student_id | course_id |
| ---------- | --------- |
| 1          | C101      |
| 1          | C102      |
| 2          | C101      |

Here:

* `student_id` alone ❌ not unique
* `course_id` alone ❌ not unique
* **student_id + course_id** ✔ unique

### Query

```sql
CREATE TABLE student_courses (
    student_id INT,
    course_id VARCHAR(10),
    PRIMARY KEY (student_id, course_id)
);
```

---

# 6️⃣ Foreign Key

**Definition:**
A **Foreign Key** links one table to another table.

It **maintains relationships between tables**.

### Example

#### Students Table

| student_id | name |
| ---------- | ---- |
| 1          | Ravi |
| 2          | Anu  |

#### Orders Table

| order_id | student_id |
| -------- | ---------- |
| 101      | 1          |
| 102      | 2          |

Here:

* `student_id` in **orders** refers to `student_id` in **students**

### Query

```sql
CREATE TABLE orders (
    order_id INT PRIMARY KEY,
    student_id INT,
    FOREIGN KEY (student_id) REFERENCES students(student_id)
);
```

💡 This ensures **referential integrity**.

---

# 7️⃣ Unique Key

**Definition:**
A **Unique Key** ensures that all values in a column are **unique**, but it can contain **NULL**.

Example:

```sql
CREATE TABLE users (
    id INT PRIMARY KEY,
    email VARCHAR(100) UNIQUE
);
```

This prevents **duplicate emails**.

---

# 🧠 Simple Visual Summary

| Key Type      | Purpose                                              |
| ------------- | ---------------------------------------------------- |
| Primary Key   | Uniquely identifies rows                             |
| Candidate Key | Possible primary keys                                |
| Super Key     | Any column combination that uniquely identifies rows |
| Alternate Key | Candidate key not chosen as primary                  |
| Composite Key | Combination of multiple columns as key               |
| Foreign Key   | Links tables together                                |
| Unique Key    | Ensures column values are unique                     |

---

# 📌 Real-World Example (E-commerce Database)

**Users Table**

| user_id | name |
| ------- | ---- |
| 1       | Ravi |

**Orders Table**

| order_id | user_id |
| -------- | ------- |
| 101      | 1       |

* `user_id` → **Primary Key**
* `user_id` in orders → **Foreign Key**
* `email` → **Unique Key**

