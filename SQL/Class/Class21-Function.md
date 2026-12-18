Think of **Stored Procedure** and **Function** like two small programs saved inside MySQL.
Both contain SQL logic, but they are used a little differently.

---

# 1. MySQL Stored Procedure

A **Stored Procedure** is a program you **call to perform some task**.
It may return values or just perform operations.

### Example: Add Two Numbers

```sql
DELIMITER //

CREATE PROCEDURE ADD_NUMBERS(
IN A INT,
IN B INT
)
BEGIN
SELECT A + B AS RESULT;
END //

DELIMITER ;
```

### Run the Procedure

```sql
CALL ADD_NUMBERS(5,3);
```

Output:

```
RESULT
8
```

Explanation:

```
A = 5
B = 3
A + B = 8
```

---

# 2. MySQL Function

A **Function** always **returns exactly one value**.

### Example: Add Two Numbers

```sql
DELIMITER //

CREATE FUNCTION ADD_TWO_NUMBERS(
A INT,
B INT
)
RETURNS INT
DETERMINISTIC
BEGIN
RETURN A + B;
END //

DELIMITER ;
```

### Use the Function

```sql
SELECT ADD_TWO_NUMBERS(5,3);
```

Output

```
8
```

---

# 3. Simple Difference

| Stored Procedure            | Function              |
| --------------------------- | --------------------- |
| Called using `CALL`         | Used inside `SELECT`  |
| May or may not return value | Must return one value |
| Used for operations         | Used for calculations |

---

# 4. Easy Way to Remember

Think like programming:

```
Procedure → Do some work
Function → Calculate and return a value
```

Example:

```
Procedure → print result
Function → return result
```

---

# 5. Visual Example

Procedure:

```
CALL ADD_NUMBERS(5,3)
        ↓
      prints
        ↓
        8
```

Function:

```
SELECT ADD_TWO_NUMBERS(5,3)
        ↓
       returns
        ↓
        8
```

---

✅ **One-line memory trick**

```
Procedure → CALL
Function → SELECT
```

---
