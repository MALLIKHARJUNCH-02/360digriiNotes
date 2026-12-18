## 📊 Rank Functions in MySQL

In **MySQL**, *rank functions* are used to assign a **position or rank to rows** based on a specific order (like highest salary, top scores, etc.).
They belong to a group called **Window Functions** and are commonly used in **data analysis, leaderboards, and reporting**.

The main ranking functions are:

1. **`ROW_NUMBER()`**
2. **`RANK()`**
3. **`DENSE_RANK()`**
4. **`NTILE()`**

Let’s understand each one with **simple examples**.

---

# 1️⃣ ROW_NUMBER()

**Definition:**
`ROW_NUMBER()` assigns a **unique number to each row**, even if values are the same.

### Example Table: `students`

| id | name | marks |
| -- | ---- | ----- |
| 1  | Ravi | 90    |
| 2  | Anu  | 85    |
| 3  | Raj  | 90    |
| 4  | Sara | 70    |

### Query

```sql
SELECT 
    name,
    marks,
    ROW_NUMBER() OVER (ORDER BY marks DESC) AS row_num
FROM students;
```

### Output

| name | marks | row_num |
| ---- | ----- | ------- |
| Ravi | 90    | 1       |
| Raj  | 90    | 2       |
| Anu  | 85    | 3       |
| Sara | 70    | 4       |

💡 **Key Point:**
Even though **Ravi and Raj both have 90**, they still get **different row numbers**.

---

# 2️⃣ RANK()

**Definition:**
`RANK()` gives the **same rank for equal values**, but **skips numbers after ties**.

### Query

```sql
SELECT 
    name,
    marks,
    RANK() OVER (ORDER BY marks DESC) AS rank_num
FROM students;
```

### Output

| name | marks | rank_num |
| ---- | ----- | -------- |
| Ravi | 90    | 1        |
| Raj  | 90    | 1        |
| Anu  | 85    | 3        |
| Sara | 70    | 4        |

💡 Notice:

* Two students got **rank 1**
* **Rank 2 is skipped**

---

# 3️⃣ DENSE_RANK()

**Definition:**
`DENSE_RANK()` gives the **same rank for ties**, but **does NOT skip numbers**.

### Query

```sql
SELECT 
    name,
    marks,
    DENSE_RANK() OVER (ORDER BY marks DESC) AS dense_rank
FROM students;
```

### Output

| name | marks | dense_rank |
| ---- | ----- | ---------- |
| Ravi | 90    | 1          |
| Raj  | 90    | 1          |
| Anu  | 85    | 2          |
| Sara | 70    | 3          |

💡 Here:

* No rank numbers are skipped.

---

# 4️⃣ NTILE()

**Definition:**
`NTILE(n)` divides rows into **n equal groups (buckets)**.

### Example

Divide students into **2 groups**.

```sql
SELECT 
    name,
    marks,
    NTILE(2) OVER (ORDER BY marks DESC) AS group_no
FROM students;
```

### Output

| name | marks | group_no |
| ---- | ----- | -------- |
| Ravi | 90    | 1        |
| Raj  | 90    | 1        |
| Anu  | 85    | 2        |
| Sara | 70    | 2        |

💡 Used for:

* Quartiles
* Percentiles
* Data segmentation

---
---

# 🧠 Quick Summary

| Function       | Handles Ties | Skips Rank Numbers |
| -------------- | ------------ | ------------------ |
| `ROW_NUMBER()` | ❌ No         | ❌ No               |
| `RANK()`       | ✅ Yes        | ✅ Yes              |
| `DENSE_RANK()` | ✅ Yes        | ❌ No               |
| `NTILE(n)`     | Groups rows  | —                  |

