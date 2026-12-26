# DAA Coursework: Recurrence Relations and Master Theorem

This repository contains my Design and Analysis of Algorithms coursework on recurrence relations and the Master Theorem. I analyzed seven recursive functions in two parts: four decreasing functions and three dividing functions. For each function, I derived the recurrence from the Java code, solved it step by step, checked it with the Master Theorem, and verified the operation counts with code in `code/`.

## Structure of this repo

- `README.md`: full analysis, calculations, comparisons, and study resources
- `code/`: Java implementations of all functions and a small verification script
- `images/`: recursion tree diagrams and growth chart

---

## Task 1: Decreasing Functions and Master Theorem

### Master Theorem for Decreasing Functions

When a recursive function reduces its input by a constant `b` on each call, its recurrence has the form:

```text
T(n) = a * T(n - b) + f(n)
```

- `a`: number of recursive calls inside the function (`a > 0`)
- `b`: how much the input size decreases each time (`b > 0`)
- `f(n)`: work done inside one call outside of the recursive calls (such as a print statement or a loop)

Which case applies depends on `a`:

1. **Case 1 (`a < 1`):** `T(n) = O(f(n))`
   The recursive work shrinks quickly, so the first call dominates.
2. **Case 2 (`a = 1`):** `T(n) = O(n * f(n))`
   The function calls itself once per step for about `n / b` steps, so the total work is roughly `n` times the per-call work `f(n)`.
3. **Case 3 (`a > 1`):** `T(n) = O(a^(n/b) * f(n))`
   Each call branches into more than one call, so the number of calls grows exponentially with the depth `n / b`. (When `f(n) = 1`, this is just `O(a^(n/b))`.)

---

### Function 1: `T(n) = T(n - 1) + 1`

```java
void fun(int n) {
    if (n > 0) {
        System.out.println(n);
        fun(n - 1);
    }
}
```

- **Parameters:** `a = 1`, `b = 1`, `f(n) = 1`
- **How the recurrence comes from the code:** If `n > 0`, the function prints `n` once (which takes constant time, `1`) and makes one recursive call `fun(n - 1)` (which takes `T(n - 1)`). When `n = 0`, it stops in constant time `T(0) = 1`. So `T(n) = T(n - 1) + 1`.

**Step-by-step manual solution:**

```text
T(n) = T(n - 1) + 1
     = (T(n - 2) + 1) + 1 = T(n - 2) + 2
     = T(n - 3) + 3
     ...
     = T(n - k) + k
```

Stop when `n - k = 0`, which means `k = n`:

```text
T(n) = T(0) + n = 1 + n = O(n)
```

- **Recursion depth:** `n` recursive steps (`n + 1` total calls from `fun(n)` down to `fun(0)`).
- **Master Theorem:** Since `a = 1`, **Case 2** applies: `T(n) = O(n * 1) = O(n)`.
- **Comparison:** Both the manual expansion and the theorem give `O(n)`.

---

### Function 2: `T(n) = T(n - 1) + n`

```java
void fun(int n) {
    if (n > 0) {
        for (int i = 0; i < n; i++) {
            System.out.println(n);
        }
        fun(n - 1);
    }
}
```

- **Parameters:** `a = 1`, `b = 1`, `f(n) = n`
- **How the recurrence comes from the code:** Inside `if (n > 0)`, the `for` loop runs `n` times and prints `n` each time, so the non-recursive work is `n`. Then it makes one recursive call `fun(n - 1)`. So `T(n) = T(n - 1) + n`, with base case `T(0) = 1`.

**Step-by-step manual solution:**

```text
T(n) = T(n - 1) + n
     = T(n - 2) + (n - 1) + n
     = T(n - 3) + (n - 2) + (n - 1) + n
     ...
     = T(0) + 1 + 2 + ... + (n - 1) + n
```

Using the sum of the first `n` positive integers:

```text
T(n) = 1 + n(n + 1) / 2 = n^2 / 2 + n / 2 + 1 = O(n^2)
```

- **Recursion depth:** `n` recursive steps (`n + 1` calls total).
- **Master Theorem:** Since `a = 1`, **Case 2** applies: `T(n) = O(n * n) = O(n^2)`.
- **Comparison:** Both the manual sum and the Master Theorem give `O(n^2)`.

---

### Function 3: `T(n) = T(n - 1) + log n`

```java
void fun(int n) {
    if (n > 0) {
        for (int i = 1; i < n; i = i * 2) {
            System.out.println(n);
        }
        fun(n - 1);
    }
}
```

- **Parameters:** `a = 1`, `b = 1`, `f(n) = log n`
- **How the recurrence comes from the code:** In the loop, `i` starts at `1` and doubles on every iteration (`1, 2, 4, 8, ...`). It stops once `i >= n`, so the loop runs about `log2(n)` times. After the loop, it makes one recursive call `fun(n - 1)`. So `T(n) = T(n - 1) + log n`, with `T(0) = 1`.

**Step-by-step manual solution:**

```text
T(n) = T(n - 1) + log n
     = T(n - 2) + log(n - 1) + log n
     ...
     = T(0) + log 1 + log 2 + ... + log(n - 1) + log n
     = 1 + log(1 * 2 * ... * n)
     = 1 + log(n!)
```

To bound `log(n!)`:
- Every term is at most `log n`, and there are `n` terms, so `log(n!) <= n * log n` (upper bound `O(n log n)`).
- Taking just the bigger half of the terms (from `n/2` to `n`), there are `n/2` terms each at least `log(n/2)`, so `log(n!) >= (n/2) * log(n/2)` (lower bound `Omega(n log n)`).

So `T(n) = Theta(n log n)` (or `O(n log n)`).

- **Recursion depth:** `n` recursive steps (`n + 1` calls total).
- **Call chain diagram (Functions 1 to 3):**

![Linear recursion chains for Task 1 Functions 1 to 3](images/task1_linear_recursion_chains.png)

- **Master Theorem:** Since `a = 1`, **Case 2** applies: `T(n) = O(n * log n)`.
- **Comparison:** The manual expansion gives `log(n!) = Theta(n log n)`, which matches the theorem result `O(n log n)`.

---

### Function 4: `T(n) = 2T(n - 1) + 1`

```java
void fun(int n) {
    if (n > 0) {
        System.out.println(n);
        fun(n - 1);
        fun(n - 1);
    }
}
```

- **Parameters:** `a = 2`, `b = 1`, `f(n) = 1`
- **How the recurrence comes from the code:** Each call prints `n` once (`1` unit of work) and then calls `fun(n - 1)` two times (`2T(n - 1)`). When `n = 0`, it returns in constant time `T(0) = 1`. So `T(n) = 2T(n - 1) + 1`.

**Step-by-step manual solution:**

```text
T(n) = 2T(n - 1) + 1
     = 2(2T(n - 2) + 1) + 1 = 2^2 * T(n - 2) + 2 + 1
     = 2^2(2T(n - 3) + 1) + 2 + 1 = 2^3 * T(n - 3) + 2^2 + 2 + 1
     ...
     = 2^k * T(n - k) + (2^(k - 1) + ... + 2 + 1)
     = 2^k * T(n - k) + (2^k - 1)
```

Set `n - k = 0` (`k = n`):

```text
T(n) = 2^n * T(0) + 2^n - 1 = 2 * 2^n - 1 = O(2^n)
```

- **Recursion depth:** `n` recursive steps (the tree has height `n`, with levels `0` to `n`).
- **Recursion tree:** At level `i`, there are `2^i` calls, each doing `1` print, so total print work is `1 + 2 + 4 + ... + 2^(n-1) = 2^n - 1`. At the bottom level `n`, there are `2^n` base calls `fun(0)`.

![Recursion tree for Task 1 Function 4](images/task1_f4_recursion_tree.png)

- **Master Theorem:** Since `a = 2 > 1`, **Case 3** applies: `T(n) = O(2^(n/1) * 1) = O(2^n)`.
- **Comparison:** Manual expansion gives `2 * 2^n - 1 = O(2^n)` and the theorem gives `O(2^n)`. Both match.

---

### Comparison of the Four Decreasing Functions

| Function | Recurrence | `a` | `b` | `f(n)` | Depth | Theorem Case | Manual Result | Theorem Result | Exact Prints |
| --- | --- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| Function 1 | `T(n) = T(n - 1) + 1` | 1 | 1 | `1` | `n` | Case 2 (`a = 1`) | `O(n)` | `O(n)` | `n` |
| Function 2 | `T(n) = T(n - 1) + n` | 1 | 1 | `n` | `n` | Case 2 (`a = 1`) | `O(n^2)` | `O(n^2)` | `n(n + 1)/2` |
| Function 3 | `T(n) = T(n - 1) + log n` | 1 | 1 | `log n` | `n` | Case 2 (`a = 1`) | `O(n log n)` | `O(n log n)` | `sum ceil(log2 j)` |
| Function 4 | `T(n) = 2T(n - 1) + 1` | 2 | 1 | `1` | `n` | Case 3 (`a > 1`) | `O(2^n)` | `O(2^n)` | `2^n - 1` |

What stood out to me in Task 1:
- All four functions have the exact same recursion depth (`n`), because `n` decreases by `1` every time.
- When `a = 1` (Functions 1, 2, and 3), the loop inside the function controls the final complexity: `1 -> O(n)`, `log n -> O(n log n)`, `n -> O(n^2)`.
- Changing `a` from `1` to `2` in Function 4 has a much bigger impact than adding a loop. Even with only `O(1)` work per call, `2T(n - 1) + 1` grows exponentially (`O(2^n)`). At `n = 16`, Function 4 prints `65,535` times, while Function 2 only prints `136` times.

---

## Task 2: Dividing Functions and Master Theorem

### Master Theorem for Dividing Functions

For divide-and-conquer functions where the input is divided by `b` at each step, the recurrence has the form:

```text
T(n) = a * T(n / b) + f(n)
```

- `a`: number of recursive subproblems (`a >= 1`)
- `b`: division factor (`b > 1`)
- `f(n)`: work performed outside the recursive calls

To find the right case, compute `n^(log_b a)` and compare it with `f(n)`:

1. **Case 1:** If `f(n) = O(n^(log_b a - eps))` for some `eps > 0` (`f(n)` grows polynomially slower than `n^(log_b a)`), then the leaves dominate:
   `T(n) = Theta(n^(log_b a))`
2. **Case 2:** If `f(n) = Theta(n^(log_b a) * log^k n)` for some `k >= 0` (usually `k = 0`, meaning `f(n)` matches `n^(log_b a)`), then every level does similar work:
   `T(n) = Theta(n^(log_b a) * log^(k + 1) n)`
3. **Case 3:** If `f(n) = Omega(n^(log_b a + eps))` for some `eps > 0` (`f(n)` grows polynomially faster than `n^(log_b a)`) AND the regularity condition `a * f(n / b) <= c * f(n)` holds for some constant `c < 1` and large `n`, then the root dominates:
   `T(n) = Theta(f(n))`

In the recursion trees below, I assume `n = 2^m` so `n / 2^i` divides evenly (for other `n`, integer division just uses `floor(log2 n)` and gives the same Big-O bound).

---

### Function 1: `T(n) = T(n / 2) + 1`

```java
void fun(int n) {
    if (n > 1) {
        System.out.println(n);
        fun(n / 2);
    }
}
```

- **Parameters:** `a = 1`, `b = 2`, `f(n) = 1`
- **How the recurrence comes from the code:** If `n > 1`, the function prints `n` once (cost `1`) and calls `fun(n / 2)` once (cost `T(n / 2)`). When `n <= 1`, it stops in constant time `T(1) = 1`. So `T(n) = T(n / 2) + 1`.

**Recursion tree:**

![Recursion tree for Task 2 Function 1](images/task2_f1_recursion_tree.png)

| Level `i` | Calls | Input Size | Work per Call | Work at Level |
| :---: | :---: | :---: | :---: | :---: |
| `0` | `1` | `n` | `1` | `1` |
| `1` | `1` | `n / 2` | `1` | `1` |
| `2` | `1` | `n / 4` | `1` | `1` |
| `...` | `...` | `...` | `...` | `...` |
| `log2(n) - 1` | `1` | `2` | `1` | `1` |
| `log2(n)` (leaf) | `1` | `1` | `1` | `1` |

- **Height of recursion tree:** Stops when `n / 2^h = 1`, so `2^h = n`, which gives `h = log2(n)`.
- **Total work:** There are `log2(n)` internal levels doing `1` print each, plus the base case `T(1) = 1`:
  `T(n) = 1 + 1 + ... + 1 + T(1) = log2(n) + 1 = Theta(log n)`
- **Master Theorem:**
  `n^(log_b a) = n^(log2 1) = n^0 = 1`.
  Since `f(n) = 1 = Theta(n^0 * log^0 n)`, **Case 2** applies with `k = 0`:
  `T(n) = Theta(1 * log n) = Theta(log n)`.
- **Comparison:** Both the recursion tree and the Master Theorem give `Theta(log n)`.

---

### Function 2: `T(n) = T(n / 2) + n`

```java
void fun(int n) {
    if (n > 1) {
        for (int i = 0; i < n; i++) {
            System.out.println(n);
        }
        fun(n / 2);
    }
}
```

- **Parameters:** `a = 1`, `b = 2`, `f(n) = n`
- **How the recurrence comes from the code:** If `n > 1`, the `for` loop runs `n` times (cost `n`), and then the function makes one recursive call `fun(n / 2)` (cost `T(n / 2)`). Base case: `T(1) = 1`. So `T(n) = T(n / 2) + n`.

**Recursion tree:**

![Recursion tree for Task 2 Function 2](images/task2_f2_recursion_tree.png)

| Level `i` | Calls | Input Size | Work per Call | Work at Level |
| :---: | :---: | :---: | :---: | :---: |
| `0` | `1` | `n` | `n` | `n` |
| `1` | `1` | `n / 2` | `n / 2` | `n / 2` |
| `2` | `1` | `n / 4` | `n / 4` | `n / 4` |
| `...` | `...` | `...` | `...` | `...` |
| `log2(n) - 1` | `1` | `2` | `2` | `2` |
| `log2(n)` (leaf) | `1` | `1` | `1` | `1` |

- **Height of recursion tree:** `h = log2(n)`.
- **Total work:** Adding the work at every level gives a geometric series with ratio `1/2`:

```text
T(n) = n + n/2 + n/4 + ... + 2 + T(1)
     = n * (1 + 1/2 + 1/4 + ... + 2/n) + 1
     = n * (2 - 2/n) + 1
     = 2n - 2 + 1
     = 2n - 1 = Theta(n)
```

Because the work gets cut in half every level, the top level (`n`) already does more than half of all the work.

- **Master Theorem:**
  `n^(log_b a) = n^(log2 1) = n^0 = 1`.
  Here `f(n) = n`, which is polynomially larger than `1` (`n = Omega(n^(0 + 1))`, with `eps = 1`).
  Check the regularity condition: `a * f(n / b) = 1 * (n / 2) <= c * n`, which is true for `c = 1/2 < 1`.
  So **Case 3** applies: `T(n) = Theta(f(n)) = Theta(n)`.
- **Comparison:** The recursion tree gives `2n - 1 = Theta(n)` and Master Theorem Case 3 gives `Theta(n)`. Both match.

---

### Function 3: `T(n) = 2T(n / 2) + n`

```java
void fun(int n) {
    if (n > 1) {
        for (int i = 0; i < n; i++) {
            System.out.println(n);
        }
        fun(n / 2);
        fun(n / 2);
    }
}
```

- **Parameters:** `a = 2`, `b = 2`, `f(n) = n`
- **How the recurrence comes from the code:** If `n > 1`, the `for` loop prints `n` times (cost `n`), and then the function makes two recursive calls to `fun(n / 2)` (cost `2T(n / 2)`). Base case: `T(1) = 1`. This gives the same recurrence as Merge Sort: `T(n) = 2T(n / 2) + n`.

**Recursion tree:**

![Recursion tree for Task 2 Function 3](images/task2_f3_recursion_tree.png)

| Level `i` | Calls | Input Size | Work per Call | Work at Level |
| :---: | :---: | :---: | :---: | :---: |
| `0` | `1 = 2^0` | `n` | `n` | `1 * n = n` |
| `1` | `2 = 2^1` | `n / 2` | `n / 2` | `2 * (n / 2) = n` |
| `2` | `4 = 2^2` | `n / 4` | `n / 4` | `4 * (n / 4) = n` |
| `...` | `...` | `...` | `...` | `...` |
| `i` | `2^i` | `n / 2^i` | `n / 2^i` | `2^i * (n / 2^i) = n` |
| `log2(n) - 1` | `n / 2` | `2` | `2` | `(n / 2) * 2 = n` |
| `log2(n)` (leaves) | `2^(log2 n) = n` | `1` | `1` | `n * 1 = n` |

- **Height of recursion tree:** `h = log2(n)`.
- **Total work:** Every internal level does `n` print operations, and there are `log2(n)` internal levels, plus `n` leaf calls at the bottom:

```text
T(n) = n * log2(n) + n * T(1)
     = n log2(n) + n
     = Theta(n log n)
```

- **Master Theorem:**
  `n^(log_b a) = n^(log2 2) = n^1 = n`.
  Since `f(n) = n = Theta(n^1 * log^0 n)`, **Case 2** applies with `k = 0`:
  `T(n) = Theta(n * log n)`.
- **Comparison:** Both the recursion tree and Master Theorem Case 2 give `Theta(n log n)`.

---

### Comparison of the Three Dividing Functions

| Function | Recurrence | `a` | `b` | `f(n)` | `n^(log_b a)` | Height | Work per Level `i` | Master Theorem Case | Final Complexity | Exact Prints (`n = 2^m`) |
| --- | --- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| Function 1 | `T(n) = T(n/2) + 1` | 1 | 2 | `1` | `1` | `log2(n)` | `1` | Case 2 (`k = 0`) | `Theta(log n)` | `log2(n)` |
| Function 2 | `T(n) = T(n/2) + n` | 1 | 2 | `n` | `1` | `log2(n)` | `n / 2^i` | Case 3 (`c = 1/2`) | `Theta(n)` | `2n - 2` |
| Function 3 | `T(n) = 2T(n/2) + n` | 2 | 2 | `n` | `n` | `log2(n)` | `n` | Case 2 (`k = 0`) | `Theta(n log n)` | `n * log2(n)` |

Main takeaways from Task 2 (and comparing Task 1 vs Task 2):
- Dividing `n` by `2` cuts the recursion height from `n` down to `log2(n)`.
- In `T(n/2) + n`, having only one branch lets the work shrink fast enough that the whole thing stays linear (`Theta(n)`). Adding a second branch (`2T(n/2) + n`) balances out the halving, so every level does `n` work and the total becomes `Theta(n log n)`.
- Comparing `2T(n - 1) + 1` (Task 1) with `2T(n / 2) + n` (Task 2) shows how much input reduction matters: both make two recursive calls, yet subtracting `1` gives `O(2^n)` while dividing by `2` gives `O(n log n)` even with a linear loop inside.

---

## Code Verification (Java)

I implemented all seven functions in `code/` and added counters for `System.out.println` executions to double-check my formulas.

### Running the code

```bash
cd code
javac Task1DecreasingFunctions.java Task2DividingFunctions.java ComplexityVerification.java
java Task1DecreasingFunctions
java Task2DividingFunctions
java ComplexityVerification
```

### Measured print counts

**Task 1:**

| `n` | F1 (`= n`) | F2 (`= n(n+1)/2`) | F3 (`log n` loop) | F4 (`= 2^n - 1`) | Depth |
| :---: | :---: | :---: | :---: | :---: | :---: |
| 1 | 1 | 1 | 0 | 1 | 1 |
| 2 | 2 | 3 | 1 | 3 | 2 |
| 4 | 4 | 10 | 5 | 15 | 4 |
| 8 | 8 | 36 | 17 | 255 | 8 |
| 12 | 12 | 78 | 33 | 4,095 | 12 |
| 16 | 16 | 136 | 49 | 65,535 | 16 |

**Task 2 (`n = 2^m`):**

| `n` | F1 (`= log2(n)`) | F2 (`= 2n - 2`) | F3 (`= n * log2(n)`) | Height |
| :---: | :---: | :---: | :---: | :---: |
| 2 | 1 | 2 | 2 | 1 |
| 4 | 2 | 6 | 8 | 2 |
| 8 | 3 | 14 | 24 | 3 |
| 16 | 4 | 30 | 64 | 4 |
| 32 | 5 | 62 | 160 | 5 |
| 64 | 6 | 126 | 384 | 6 |
| 128 | 7 | 254 | 896 | 7 |

![Empirical growth comparison between Task 1 and Task 2 functions](images/complexity_growth_comparison.png)

---

## Resources Used

1. Abdul Bari, *Algorithms* YouTube playlist (Recurrence Relations, Master Theorem for Subtracting and Dividing Functions): https://www.youtube.com/@abdul_bari
2. T. H. Cormen, C. E. Leiserson, R. L. Rivest, C. Stein, *Introduction to Algorithms* (CLRS), Chapter 4 (Divide-and-Conquer, Recursion Trees, Master Method).
3. GeeksforGeeks, *Master Theorem for Subtract and Conquer Recurrences* and *Analysis of Recursion*: https://www.geeksforgeeks.org/
4. MIT OpenCourseWare 6.006 lecture notes on recurrences: https://ocw.mit.edu/courses/6-006-introduction-to-algorithms-spring-2020/
5. Course materials from Ala-Too International University (OCS).
