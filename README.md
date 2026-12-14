# Student Management System

## 1. Purpose

This Java console program answers two different questions about a course. Who has the highest GPA, and who has earned the most credits? It uses five fictional records and six seats to show how a partially filled array affects the calculations. No user input or external libraries are needed.

## 2. Design

**Student** keeps five private fields. The constructor takes a full name, a string ID (so leading zeros are preserved) and a major. GPA and credits start at zero. Getters read the values. Setters reject missing text, negative credits and non-finite or out-of-range grades. This example assumes a 0–4 GPA scale.

- `updateGPA` delegates to the GPA setter. `addCredits` increases the current balance and checks for integer overflow.
- `isHonors` includes the boundary of 3.50. `toString` formats one row with all five fields.

**Course** takes a course name, instructor and positive capacity. It creates and owns a private fixed-size array (composition). Each seat holds a reference to a Student that can also exist outside the course. Updating a student's GPA therefore affects the next course calculation.

- `addStudent` checks the zero-based index and rejects null students and occupied seats.
- `courseAverageGPA` divides the grade sum by the number of occupied seats. An empty course returns 0.0.
- `highestCreditStudent` returns the first student with the maximum credits, or null if empty. `toString` reports the course, instructor and enrollment.

**Main** builds the records, updates their grades and credits, enrolls them and prints the results. Its three static methods scan an array, skipping null slots. Each takes linear time and constant extra space. `getTopStudent` keeps the first highest GPA and returns null for an empty roster. `countHonors` and `totalCredits` return zero for an empty roster.

## 3. Compile and run

Tested with OpenJDK 21. From the repository root with a JDK on your PATH:

```sh
cd src
javac *.java
java Main
```

## 4. Results

![Java program output captured in a Swing text view](docs/screenshots/demo.png)

| Metric | Result | Check |
|---|---|---|
| Average GPA | 3.42 | (3.90 + 3.20 + 3.50 + 2.80 + 3.70) / 5 |
| Highest GPA | Amina Omarova | 3.90 |
| Most credits | Arman Sapar | 72 |
| Honors | 3 | Amina, Dana and Aruzhan |
| Total credits | 255 | 45 + 72 + 48 + 36 + 54 |

The two rankings identify different students. Arman has 27 more credits than Amina, while Amina leads him by 0.70 GPA points. Dana qualifies for honors exactly at the threshold.

### Verification

From the repository root, compile and run the independent checks. On Windows use `java -cp "src;tests" StudentTest` for the second command.

```sh
javac src/*.java tests/*.java
java -cp src:tests StudentTest
```

![Output of all 17 checks captured in a Swing text view](docs/screenshots/checks.png)

## 5. Reflection

The most useful lesson was the difference between capacity and enrollment. Dividing 17.10 by six seats gives 2.85, even though only five students have grades. Counting each occupied seat while adding its GPA solves that problem. A student with a real GPA of zero still counts.

Encapsulation also simplified testing. Both ways to change a GPA use one validation rule, so the course can safely read each grade. Keeping the honors rule inside Student means the array loop only needs to ask each student whether they qualify.
