## 1) What is a trigger?

A **trigger** is a database object that runs **automatically** when a specific event happens on a table.

That event can be:

* `INSERT`
* `UPDATE`
* `DELETE`

And the trigger can run:

* `BEFORE` the event
* `AFTER` the event

So in MySQL, common trigger types are:

* `BEFORE INSERT`
* `AFTER INSERT`
* `BEFORE UPDATE`
* `AFTER UPDATE`
* `BEFORE DELETE`
* `AFTER DELETE`

### Simple meaning

A trigger is like:

> “When someone inserts/updates/deletes a row in this table, automatically do this extra work.”

---

## 2) Why do we use triggers?

Real-world use cases:

* Automatically set `created_date`
* Automatically set `modified_date`
* Validate data before saving
* Prevent invalid deletes
* Keep audit/history records
* Copy deleted rows to another table
* Maintain logs automatically

---

## 3) Important beginner points

### `NEW` and `OLD`

Inside triggers:

* `NEW.column_name` = new value
* `OLD.column_name` = old value

Used like this:

* In `INSERT`: only `NEW` is available
* In `DELETE`: only `OLD` is available
* In `UPDATE`: both `OLD` and `NEW` are available

### Example:

If amount changes from 1000 to 1500:

* `OLD.amount` = 1000
* `NEW.amount` = 1500

---

# 4) Create example tables

We will create:

1. `account` table
2. `account_log` table for logging trigger actions

---

## Main table: `account`

```sql
CREATE TABLE account (
    acc_no INT PRIMARY KEY,
    name VARCHAR(100),
    amount DECIMAL(10,2),
    created_date DATETIME,
    modified_date DATETIME
);
```

---

## Log table: `account_log`

This table helps us see what trigger did.

```sql
CREATE TABLE account_log (
    log_id INT AUTO_INCREMENT PRIMARY KEY,
    acc_no INT,
    action_type VARCHAR(50),
    old_amount DECIMAL(10,2),
    new_amount DECIMAL(10,2),
    log_time DATETIME
);
```

---

# 5) Insert 5 sample rows

```sql
INSERT INTO account (acc_no, name, amount, created_date, modified_date)
VALUES
(101, 'Arun', 5000.00, NOW(), NOW()),
(102, 'Bala', 7000.00, NOW(), NOW()),
(103, 'Charan', 9000.00, NOW(), NOW()),
(104, 'Divya', 4000.00, NOW(), NOW()),
(105, 'Eswar', 8000.00, NOW(), NOW());
```

Check data:

```sql
SELECT * FROM account;
```

---

# 6) BEFORE INSERT trigger

## Purpose

Before inserting a row:

* set `created_date`
* set `modified_date`
* check amount is not negative

```sql
DELIMITER $$

CREATE TRIGGER trg_before_insert_account
BEFORE INSERT ON account
FOR EACH ROW
BEGIN
    IF NEW.amount < 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Amount cannot be negative';
    END IF;

    SET NEW.created_date = NOW();
    SET NEW.modified_date = NOW();
END$$

DELIMITER ;
```

---

## Test BEFORE INSERT

```sql
INSERT INTO account (acc_no, name, amount)
VALUES (106, 'Farhan', 6000.00);
```

Now check:

```sql
SELECT * FROM account WHERE acc_no = 106;
```

You will see `created_date` and `modified_date` automatically filled.

### Negative amount test

```sql
INSERT INTO account (acc_no, name, amount)
VALUES (107, 'Gopi', -1000.00);
```

This will give error.

---

# 7) AFTER INSERT trigger

## Purpose

After inserting a row, store a log entry.

```sql
DELIMITER $$

CREATE TRIGGER trg_after_insert_account
AFTER INSERT ON account
FOR EACH ROW
BEGIN
    INSERT INTO account_log (acc_no, action_type, old_amount, new_amount, log_time)
    VALUES (NEW.acc_no, 'AFTER INSERT', NULL, NEW.amount, NOW());
END$$

DELIMITER ;
```

---

## Test AFTER INSERT

```sql
INSERT INTO account (acc_no, name, amount)
VALUES (108, 'Hari', 7500.00);
```

Check log:

```sql
SELECT * FROM account_log;
```

You should see one row with:

* `acc_no = 108`
* `action_type = 'AFTER INSERT'`
* `new_amount = 7500.00`

---

# 8) BEFORE UPDATE trigger

## Purpose

Before updating:

* prevent negative amount
* automatically update `modified_date`

```sql
DELIMITER $$

CREATE TRIGGER trg_before_update_account
BEFORE UPDATE ON account
FOR EACH ROW
BEGIN
    IF NEW.amount < 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Updated amount cannot be negative';
    END IF;

    SET NEW.modified_date = NOW();
END$$

DELIMITER ;
```

---

## Test BEFORE UPDATE

```sql
UPDATE account
SET amount = 9500.00
WHERE acc_no = 101;
```

Check:

```sql
SELECT * FROM account WHERE acc_no = 101;
```

You will see `modified_date` changed automatically.

### Negative update test

```sql
UPDATE account
SET amount = -500
WHERE acc_no = 101;
```

This will fail.

---

# 9) AFTER UPDATE trigger

## Purpose

After update, save old and new amount into log table.

```sql
DELIMITER $$

CREATE TRIGGER trg_after_update_account
AFTER UPDATE ON account
FOR EACH ROW
BEGIN
    INSERT INTO account_log (acc_no, action_type, old_amount, new_amount, log_time)
    VALUES (NEW.acc_no, 'AFTER UPDATE', OLD.amount, NEW.amount, NOW());
END$$

DELIMITER ;
```

---

## Test AFTER UPDATE

```sql
UPDATE account
SET amount = 10000.00
WHERE acc_no = 102;
```

Check log:

```sql
SELECT * FROM account_log;
```

You will see:

* `action_type = 'AFTER UPDATE'`
* `old_amount = 7000.00`
* `new_amount = 10000.00`

---

# 10) BEFORE DELETE trigger

## Purpose

Before deleting, stop deletion for accounts with high balance.

Example rule:

* do not allow delete if `amount > 10000`

```sql
DELIMITER $$

CREATE TRIGGER trg_before_delete_account
BEFORE DELETE ON account
FOR EACH ROW
BEGIN
    IF OLD.amount > 10000 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Cannot delete account with amount greater than 10000';
    END IF;
END$$

DELIMITER ;
```

---

## Test BEFORE DELETE

This may work or fail depending on amount.

Example:

```sql
DELETE FROM account
WHERE acc_no = 103;
```

If account 103 amount is less than or equal to 10000, delete happens.

If greater than 10000, delete is blocked.

---

# 11) AFTER DELETE trigger

## Purpose

After delete, save deleted row info in log table.

```sql
DELIMITER $$

CREATE TRIGGER trg_after_delete_account
AFTER DELETE ON account
FOR EACH ROW
BEGIN
    INSERT INTO account_log (acc_no, action_type, old_amount, new_amount, log_time)
    VALUES (OLD.acc_no, 'AFTER DELETE', OLD.amount, NULL, NOW());
END$$

DELIMITER ;
```

---

## Test AFTER DELETE

```sql
DELETE FROM account
WHERE acc_no = 104;
```

Check log:

```sql
SELECT * FROM account_log;
```

You should see:

* `action_type = 'AFTER DELETE'`
* `old_amount = 4000.00`

---

# 12) Full flow in one place

## Table creation

```sql
CREATE TABLE account (
    acc_no INT PRIMARY KEY,
    name VARCHAR(100),
    amount DECIMAL(10,2),
    created_date DATETIME,
    modified_date DATETIME
);

CREATE TABLE account_log (
    log_id INT AUTO_INCREMENT PRIMARY KEY,
    acc_no INT,
    action_type VARCHAR(50),
    old_amount DECIMAL(10,2),
    new_amount DECIMAL(10,2),
    log_time DATETIME
);
```

## Insert sample rows

```sql
INSERT INTO account (acc_no, name, amount, created_date, modified_date)
VALUES
(101, 'Arun', 5000.00, NOW(), NOW()),
(102, 'Bala', 7000.00, NOW(), NOW()),
(103, 'Charan', 9000.00, NOW(), NOW()),
(104, 'Divya', 4000.00, NOW(), NOW()),
(105, 'Eswar', 8000.00, NOW(), NOW());
```

---

# 13) All triggers together

```sql
DELIMITER $$

CREATE TRIGGER trg_before_insert_account
BEFORE INSERT ON account
FOR EACH ROW
BEGIN
    IF NEW.amount < 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Amount cannot be negative';
    END IF;

    SET NEW.created_date = NOW();
    SET NEW.modified_date = NOW();
END$$

CREATE TRIGGER trg_after_insert_account
AFTER INSERT ON account
FOR EACH ROW
BEGIN
    INSERT INTO account_log (acc_no, action_type, old_amount, new_amount, log_time)
    VALUES (NEW.acc_no, 'AFTER INSERT', NULL, NEW.amount, NOW());
END$$

CREATE TRIGGER trg_before_update_account
BEFORE UPDATE ON account
FOR EACH ROW
BEGIN
    IF NEW.amount < 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Updated amount cannot be negative';
    END IF;

    SET NEW.modified_date = NOW();
END$$

CREATE TRIGGER trg_after_update_account
AFTER UPDATE ON account
FOR EACH ROW
BEGIN
    INSERT INTO account_log (acc_no, action_type, old_amount, new_amount, log_time)
    VALUES (NEW.acc_no, 'AFTER UPDATE', OLD.amount, NEW.amount, NOW());
END$$

CREATE TRIGGER trg_before_delete_account
BEFORE DELETE ON account
FOR EACH ROW
BEGIN
    IF OLD.amount > 10000 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Cannot delete account with amount greater than 10000';
    END IF;
END$$

CREATE TRIGGER trg_after_delete_account
AFTER DELETE ON account
FOR EACH ROW
BEGIN
    INSERT INTO account_log (acc_no, action_type, old_amount, new_amount, log_time)
    VALUES (OLD.acc_no, 'AFTER DELETE', OLD.amount, NULL, NOW());
END$$

DELIMITER ;
```

---

# 14) Test commands

## Insert test

```sql
INSERT INTO account (acc_no, name, amount)
VALUES (106, 'Farhan', 6000.00);
```

## Update test

```sql
UPDATE account
SET amount = 11000.00
WHERE acc_no = 102;
```

## Delete test

```sql
DELETE FROM account
WHERE acc_no = 104;
```

## Check main table

```sql
SELECT * FROM account;
```

## Check logs

```sql
SELECT * FROM account_log;
```

---

# 15) When to use BEFORE and AFTER?

## Use `BEFORE`

When you want to:

* validate data
* change data before saving
* stop invalid insert/update/delete

Examples:

* amount cannot be negative
* set modified date
* block delete

## Use `AFTER`

When you want to:

* log activity
* store history
* insert into another table
* audit who changed what

Examples:

* save update log
* save delete log
* keep audit trail

---

# 16) Very important limitation

A trigger is tied to a table and event.

You cannot create one trigger for all tables.
You create trigger **per table**.

And in MySQL, trigger works **for each row**:

```sql
FOR EACH ROW
```

That means if you update 5 rows, trigger runs 5 times.

---

# 17) Easy way to remember

Think like this:

* **BEFORE INSERT** → check/set values before saving
* **AFTER INSERT** → log after saving
* **BEFORE UPDATE** → validate before changing
* **AFTER UPDATE** → store old/new data
* **BEFORE DELETE** → stop unwanted delete
* **AFTER DELETE** → keep delete history

---

# 18) Interview-style one-line definition

A trigger is a stored database program that automatically executes in response to `INSERT`, `UPDATE`, or `DELETE` events on a table.

---

# 19) Small recap

In your example:

* `BEFORE INSERT` → set dates, validate amount
* `AFTER INSERT` → insert log
* `BEFORE UPDATE` → validate new amount, set modified date
* `AFTER UPDATE` → log old and new amount
* `BEFORE DELETE` → prevent deletion based on condition
* `AFTER DELETE` → store deleted row details in log

---
