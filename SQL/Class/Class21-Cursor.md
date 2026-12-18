**MySQL Cursor** the same way you understand a **for-loop over an array**.

---

# 1. Think of a Table Like an Array

Your table **STUDENTS**:

| ID | NAME | MARKS |
| -- | ---- | ----- |
| 1  | Ram  | 80    |
| 2  | Sam  | 90    |
| 3  | Ravi | 70    |

Imagine it like an **array of records**:

```
students[0] = Ram
students[1] = Sam
students[2] = Ravi
```

---

# 2. How a For Loop Works (Example)

Example in a programming language:

```text
for each student in students
    print(student.name)
```

Execution:

```
Ram
Sam
Ravi
```

The loop **visits each element one by one**.

---

# 3. Cursor = For Loop for SQL Rows

A **cursor** does the same thing.

It **reads rows one by one from a query result**.

Think like this:

```
CURSOR → goes to first row
        ↓
        second row
        ↓
        third row
```

---

# 4. Very Simple Cursor Example

This cursor reads each student and prints the name in uppercase.

```sql
DELIMITER //

CREATE PROCEDURE DEMO_CURSOR()
BEGIN

DECLARE DONE INT DEFAULT 0;
DECLARE V_NAME VARCHAR(50);

DECLARE CUR1 CURSOR FOR
SELECT NAME FROM STUDENTS;

DECLARE CONTINUE HANDLER FOR NOT FOUND SET DONE = 1;

OPEN CUR1;

LOOP1: LOOP

FETCH CUR1 INTO V_NAME;

IF DONE THEN
LEAVE LOOP1;
END IF;

SELECT UPPER(V_NAME);

END LOOP;

CLOSE CUR1;

END //

DELIMITER ;
```

Run it:

```sql
CALL DEMO_CURSOR();
```

Output:

```
RAM
SAM
RAVI
```

---

# 5. Visual Comparison

### For Loop

```
for student in students
   print(student.name)
```

---

### Cursor

```
OPEN CURSOR
FETCH row
FETCH row
FETCH row
CLOSE CURSOR
```

---

# 6. Cursor Steps (Super Simple)

A cursor always follows **4 steps**:

```
1. DECLARE CURSOR  → define query
2. OPEN CURSOR     → start reading rows
3. FETCH           → get one row
4. CLOSE CURSOR    → stop
```

---

# 7. One-Line Definition

A **cursor** in MySQL is used to **read query results one row at a time**, just like a **for loop over an array**.

---

✅ Since you are a **B.Tech fresher**, the easiest way to remember:

```
ARRAY → FOR LOOP
TABLE → CURSOR
```

---
