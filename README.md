# ActivitiesJavaCorePart1

# Java Core Part 1: Activities

Four console exercises from the Java Core Part 1 course.

| # | Task | Topic | Needs input? |
|---|------|-------|--------------|
| 1 | [Sorted array check](#task-1-sorted-array-check) | Arrays, loops | Yes |
| 2 | [Reverse a string](#task-2-reverse-a-string) | Strings | Yes |
| 3 | [Change identities](#task-3-change-identities) | Objects, references | Yes |
| 4 | [Account service](#task-4-account-service) | Interfaces | No |

## Project structure

```
src/
├── Main.java  # Entry point, one method per task
└── tasks/
      ├── task1/
      │     └── Checker.java
      ├── task2/
      │     └── Reverser.java
      ├── task3/
      │     └── Person.java
      └── task4/
            ├── Account.java
            ├── AccountService.java
            ├── AccountServiceImpl.java
            └── User.java
```

## Requirements

- JDK 25 or later (`Main.java` uses the compact `void main()` syntax)
- IntelliJ IDEA, or any IDE that supports that version

## How to run a task

1. Clone the repository and open it in your IDE:

   ```bash
   git clone https://github.com/vperez-code/ActivitiesJavaCore1.git
   ```

2. Open `src/Main.java` and go to the `main()` method at the bottom. All the tasks are commented out.
3. Remove the `//` from the task you want to see. For example, to run Task 1:

   ```java
   taskOne(sc);
   //taskTwo(sc);
   //taskThree(sc);
   //tasKFour(sc);
   ```

4. Run `Main.java` and type the input in the console, as described below.
5. To try another task, comment that line again and uncomment a different one.

> **Note:** Run one task at a time. They share the same `Scanner`, so leftover input from one task can affect the next.

## Tasks

### Task 1: Sorted array check

Checks whether an array of integers is sorted in ascending order.

**Uncomment:** `taskOne(sc);`

**What to type:** the size of the array, then its elements separated by spaces.

| Input | Output |
|-------|--------|
| `4`<br>`1 2 3 4` | `true` |
| `4`<br>`1 2 3 0` | `false` |

### Task 2: Reverse a string

Reverses a string using three different implementations.

**Uncomment:** `taskTwo(sc);`

**What to type:** one line of text.

```
I'm going to go to school today morning.
```

**What you will see:** the reversed text three times, once per implementation.

```
.gninrom yadot loohcs ot og ot gniog m'I
.gninrom yadot loohcs ot og ot gniog m'I
.gninrom yadot loohcs ot og ot gniog m'I
```

### Task 3: Change identities

Swaps the name and age of two `Person` objects.

**Uncomment:** `taskThree(sc);`

**What to type:** the name and age of each person when prompted.

```
First person name: Ana
First person age: 20
Second person name: Luis
Second person age: 25
```

**What you will see:** both people before the swap, then both again with their data exchanged.

### Task 4: Account service

Uses an `AccountService` interface and its implementation, `AccountServiceImpl`, to manage bank accounts.

| Method | Description |
|--------|-------------|
| `findAccountByOwnerId(long id)` | Returns the account of that owner, or `null` if there is none |
| `countAccountsWithBalanceGreaterThan(long value)` | Returns how many accounts have a balance above the value |

**Uncomment:** `tasKFour(sc);`

**What to type:** nothing. The task creates five sample accounts with random deposits.

**What you will see:**

1. The five accounts created
2. The result of searching for owner ID `3`
3. The number of accounts with a balance greater than `5000`

Balances are random, so the results change on each run.
