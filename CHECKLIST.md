# Today's Challenge — 14/21

- [x] 1. Even or Odd
- [x] 2. Largest of Three
- [x] 3. Factorial
- [x] 4. Sum of Digits
- [x] 5. Reverse Number
- [x] 6. Palindrome
- [x] 7. Prime Number
- [x] 8. Armstrong Number
- [x] 9. Fibonacci Series
- [x] 10. Perfect Number
- [x] 11. Strong Number
- [x] 12. Count Digits
- [x] 13. GCD / HCF
- [ ] 14. LCM
- [ ] 15. Find All Factors
- [ ] 16. Prime Numbers in Range
- [ ] 17. Armstrong Numbers in Range
- [ ] 18. Calculator
- [ ] 19. Student Grade Calculator
- [ ] 20. Number Property Checker
- [x] 21. Odd Even Sum — 1 - 2 + 3 - 4 + 5 ... ± n (n = 5 → 3)

# Loops_Patterns Practice — 13/14

- [x] 1. Multiplication Table — print the table of n from 1 to 10 (e.g. `5 x 3 = 15`)
- [x] 2. Sum of First N Numbers — add 1 + 2 + ... + n (n = 5 → 15)
- [x] 3. Right Triangle Star Pattern (n = 4)
  ```
  *
  * *
  * * *
  * * * *
  ```
- [x] 4. Number Triangle Pattern (n = 4)
  ```
  1
  1 2
  1 2 3
  1 2 3 4
  ```
- [x] 5. Inverted Star Pattern (n = 4)
  ```
  * * * *
  * * *
  * *
  *
  ```
- [x] 6. Pyramid Pattern (n = 4)
  ```
     *
    * *
   * * *
  * * * *
  ```
- [x] 7. Rectangular Star Pattern (rows = 3, cols = 5)
  ```
  * * * * *
  * * * * *
  * * * * *
  ```
- [x] 8. Hollow Rectangular Pattern (rows = 4, cols = 5)
  ```
  * * * * *
  *       *
  *       *
  * * * * *
  ```
- [x] 9. Numerical Rectangular Pattern (rows = 3, cols = 4)
  ```
  1 2 3 4
  1 2 3 4
  1 2 3 4
  ```
- [ ] 10. Number Pattern — row number repeated (n = 4)
  ```
  1
  2 2
  3 3 3
  4 4 4 4
  ```
- [x] 11. Numerical Pyramid Pattern (n = 4)
  ```
     1
    1 2
   1 2 3
  1 2 3 4
  ```
- [x] 12. Rotating Number Square (n = 4)
  ```
  1 2 3 4
  2 3 4 1
  3 4 1 2
  4 1 2 3
  ```
- [x] 13. 1-2 Checkerboard Square (n = 4)
  ```
  1 2 1 2
  2 1 2 1
  1 2 1 2
  2 1 2 1
  ```
- [x] 14. Palindrome Number Pyramid (n = 4)
  ```
     1
    121
   12321
  1234321
  ```

# Arrays Practice — 13/15

**Basics**
- [x] 1. Input & Print — read n numbers into an array and print them (`[3, 8, 1]`)
- [x] 2. Sum & Average — `[2, 4, 6, 8]` → sum 20, average 5.0
- [ ] 3. Max & Min — find both in a single loop (`[5, 1, 9, 3]` → max 9, min 1)
- [ ] 4. Linear Search — return the index of a value, or -1 if not found
- [x] 5. Count Even / Odd / Negative — `[1, -2, 3, 4]` → even 2, odd 2, negative 1

**Logic building**
- [x] 6. Reverse an Array in place — swap from both ends, no second array
- [x] 7. Second Largest — `[10, 5, 20, 20, 8]` → 10 (handle duplicates)
- [x] 8. Frequency of Each Element — `[1, 2, 2, 3, 1]` → 1:2, 2:2, 3:1
- [x] 9. Rotate Left by k — `[1, 2, 3, 4, 5]`, k = 2 → `[3, 4, 5, 1, 2]`
- [x] 10. Move Zeros to End — `[0, 1, 0, 3, 12]` → `[1, 3, 12, 0, 0]` (keep order)
- [x] 11. Missing Number from 1 to n — `[1, 2, 4, 5]` → 3

**Sorting & searching**
- [x] 12. Bubble Sort — sort ascending, write it yourself (no `Arrays.sort`)
- [x] 13. Binary Search — on a sorted array, return the index or -1

**2D arrays**
- [x] 14. Matrix Addition & Transpose — read two 3x3 matrices, print sum and transpose
- [x] 15. Matrix Multiplication — check columns of A == rows of B first

> Rule: one file per problem in `src/arrays/array1d/` (matrix problems in `src/arrays/array2d/`). Put the logic in its own method that takes the array as a parameter (and returns a result where it makes sense), and call it from `main`.

# 2D Arrays / Matrix Practice — 0/18

Test matrix for all problems:
```
1 2 3
4 5 6
7 8 9
```

**Level 1: Basics**
- [ ] 1. Print a Matrix — row by row using nested `for` loops
- [ ] 2. Read a Matrix — take rows, cols and the elements as input with `Scanner`
- [ ] 3. Sum of All Elements — → 45
- [ ] 4. Largest & Smallest Element — → max 9, min 1
- [ ] 5. Search an Element — return its `{row, col}`, or `null` if not found (5 → `{1, 1}`)

**Level 2: Rows, columns, diagonals**
- [ ] 6. Sum of Each Row — → `[6, 15, 24]`
- [ ] 7. Sum of Each Column — → `[12, 15, 18]`
- [ ] 8. Primary Diagonal Sum (`a[i][i]`) — → 15
- [ ] 9. Secondary Diagonal Sum (`a[i][n - 1 - i]`) — → 15
- [ ] 10. Boundary Sum — sum of the outer ring → 40

**Level 3: Matrix operations**
- [ ] 11. Add Two Matrices — both must be the same size
- [ ] 12. Transpose — rows become columns → `[[1, 4, 7], [2, 5, 8], [3, 6, 9]]`
- [ ] 13. Multiply Two Matrices — columns of A must equal rows of B
- [ ] 14. Symmetric Check — a square matrix equal to its own transpose → `false`
- [ ] 15. Deep Copy — copy every row, so changing the copy doesn't change the original

**Level 4: Interview-style**
- [ ] 16. Spiral Order — → `1 2 3 6 9 8 7 4 5`
- [ ] 17. Rotate 90° Clockwise (in place) — → `[[7, 4, 1], [8, 5, 2], [9, 6, 3]]`
- [ ] 18. Pascal's Triangle (jagged array, 5 rows)
  ```
  1
  1 1
  1 2 1
  1 3 3 1
  1 4 6 4 1
  ```

# OOP Practice — 0/10

Topics covered: classes & objects · constructors · `this` · encapsulation · `static` · method overloading · inheritance · `super` · method overriding · polymorphism · abstract classes · interfaces · `toString` / `equals` · composition · `ArrayList` of objects · enums · custom exceptions · generics · `Comparable` / `Comparator`

**🟢 Beginner**
- [ ] 1. Student Report — `Student` class with name, roll no and marks of 3 subjects; a constructor; methods for total, average and grade. Create 3 students in `main` and print each one's report.
  *Topics: class, object, fields, constructor, `this`, instance methods*
- [ ] 2. Bank Account — private balance with getters only (no setter); `deposit` and `withdraw` that reject negative amounts and withdrawals bigger than the balance.
  *Topics: encapsulation, `private`, getters, validation*
- [ ] 3. Rectangle Counter — three constructors (no values = 1x1 square, one side = square, two sides = rectangle); area and perimeter; a `static` counter of how many rectangles were made.
  *Topics: constructor overloading, `this(...)` chaining, `static` field & method*

**🟡 Medium**
- [ ] 4. Employee Payroll — `Employee` parent with name and base salary; `Manager` (gets a bonus) and `Developer` (gets overtime pay) extend it and override `calculateSalary()`. Print every employee's salary.
  *Topics: inheritance, `extends`, `super(...)`, method overriding, `@Override`*
- [ ] 5. Shape Areas — abstract `Shape` with abstract `area()`; `Circle`, `Rectangle`, `Triangle` extend it. Put mixed shapes in one `Shape[]` array and print each area and the total.
  *Topics: abstract class, abstract method, polymorphism, upcasting*
- [ ] 6. Smart Devices — interfaces `Switchable` (on/off) and `Chargeable` (charge level); `Fan` implements one, `Phone` implements both. Loop over a `Switchable[]` and turn everything on.
  *Topics: interfaces, multiple interfaces, `implements`, interface as a type*
- [ ] 7. Library System — `Book` (title, author, available) and `Library` that **has** an `ArrayList<Book>`; add, search by title, borrow, return, list available books. Override `toString()` in `Book`.
  *Topics: composition ("has-a"), `ArrayList` of objects, `toString()`*

**🔴 Hard**
- [ ] 8. ATM with Custom Exceptions — create `InsufficientFundsException` and `InvalidAmountException`; the account `throws` them and the ATM menu catches them and keeps running. Use `finally` to print a receipt line.
  *Topics: custom exceptions, `throw` / `throws`, `try` / `catch` / `finally`, checked vs unchecked*
- [ ] 9. Parking Lot — abstract `Vehicle` with `Car`, `Bike`, `Truck`; an `enum VehicleType`; a `ParkingLot` with a limited number of spots per type; park, remove, show free spots; give each vehicle an auto-generated ticket id.
  *Topics: everything together — abstract class, inheritance, enums, composition, `static` id counter, exceptions when full*
- [ ] 10. Generic Inventory — `Product` class implementing `Comparable<Product>` (sort by price) with `equals()` overridden (same id = same product); a generic `Inventory<T>` class to add, remove and list items; also sort by name using a `Comparator`.
  *Topics: generics, `Comparable`, `Comparator`, `equals()` / `hashCode()`*

> Rule: one class per file (or one package per problem). Make fields `private` unless there's a reason not to. Test every class from a `main` — including the "wrong" cases (negative amount, full parking lot, missing book).
> Finish all 10 before moving forward.

---

# 📅 Daily Plan — 3 problems a day

**43 problems left → 15 days → finish by Tue 15 Dec 2026**
(Arrays #14 = Matrix #11 + #12, Arrays #15 = Matrix #13, so they get ticked together)

Solve 3 problems a day, and spend the rest of your study time on Java learning. The 📖 lines say what to learn so it's ready before you need it.

### Week 1 — Arrays & number problems
📖 Learn alongside: 2D arrays, `String` methods, `switch`, method overloading

- [ ] **Tue 1 Dec** — Arrays #3 Max & Min (re-tick) · Arrays #4 Linear Search (return index / -1) · Arrays #9 Rotate Left
- [ ] **Wed 2 Dec** — Arrays #10 Move Zeros · Arrays #11 Missing Number · Loops #10 Number Pattern
- [ ] **Thu 3 Dec** — Today's #14 LCM · #15 Find All Factors · #16 Prime Numbers in Range
- [ ] **Fri 4 Dec** — Today's #17 Armstrong in Range · #18 Calculator · #19 Student Grade Calculator
- [ ] **Sat 5 Dec** — Today's #20 Number Property Checker · Arrays #12 Bubble Sort · Arrays #13 Binary Search

### Week 2 — 2D arrays / matrices
📖 Learn alongside: classes & objects, constructors, `this`, `static`, access modifiers

- [ ] **Sun 6 Dec** — Matrix #1 Print · #2 Read · #3 Sum of All
- [ ] **Mon 7 Dec** — Matrix #4 Max & Min · #5 Search · #6 Row Sums
- [ ] **Tue 8 Dec** — Matrix #7 Column Sums · #8 Primary Diagonal · #9 Secondary Diagonal
- [ ] **Wed 9 Dec** — Matrix #10 Boundary Sum · #11 Add · #12 Transpose (these two tick Arrays #14)
- [ ] **Thu 10 Dec** — Matrix #13 Multiply (ticks Arrays #15) · #14 Symmetric · #15 Deep Copy
- [ ] **Fri 11 Dec** — Matrix #16 Spiral · #17 Rotate 90° · #18 Pascal's Triangle

### Week 3 — OOP
📖 Learn alongside: inheritance, `super`, overriding, abstract classes, interfaces, `ArrayList`, exceptions, enums, generics

- [ ] **Sat 12 Dec** — OOP #1 Student Report · #2 Bank Account · #3 Rectangle Counter
- [ ] **Sun 13 Dec** — OOP #4 Employee Payroll · #5 Shape Areas · #6 Smart Devices
- [ ] **Mon 14 Dec** — OOP #7 Library System · #8 ATM with Custom Exceptions *(2 — #8 is hard)*
- [ ] **Tue 15 Dec** — OOP #9 Parking Lot · #10 Generic Inventory *(2 — both hard)*

> Missed a day? Don't double up — just shift the plan by one day. Keeping the 3-a-day habit matters more than the date.
