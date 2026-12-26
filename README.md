# Recurrence relations and Master Theorem

Coursework for Design and Analysis of Algorithms. This repository analyzes seven recursive functions by deriving each recurrence relation from its source code, solving each recurrence manually or with a recursion tree, applying the corresponding form of the Master Theorem, and verifying the operation counts with Java implementations.

## Repository structure

- `README.md`: full theoretical analysis, derivations, recursion-tree tables, Master Theorem proofs, comparisons, empirical verification, and study references.
- `code/Task1DecreasingFunctions.java`: Java implementations and operation counters for the four decreasing functions.
- `code/Task2DividingFunctions.java`: Java implementations and operation counters for the three dividing functions.
- `code/ComplexityVerification.java`: runner that compares exact measured `System.out.println` counts against the closed-form formulas.
- `images/`: recursion tree diagrams and the empirical growth comparison chart.

---

## Task 1: Decreasing functions and Master Theorem

### Master Theorem for decreasing functions

A decreasing recurrence relation models a recursive function whose input size drops by a fixed constant $b > 0$ on every recursive call:

$$T(n) = a T(n - b) + f(n)$$

Here:
- $a > 0$ is the number of recursive calls made inside a single invocation.
- $b > 0$ is the constant amount subtracted from the input size on each recursive call.
- $f(n)$ is the non-recursive work performed inside one call outside the recursive calls. We assume $f(n)$ is asymptotically positive and non-decreasing, such as $O(n^k)$ with $k \ge 0$ or logarithmic work such as $\log n$.

To determine which case applies, inspect the value of $a$ relative to $1$:

1. **Case 1 ($a < 1$).** The contribution of deeper calls decays geometrically, so the work at the root dominates:
   $$T(n) = O(f(n))$$
2. **Case 2 ($a = 1$).** Each invocation spawns a single subproblem until the input reaches the base case after $n / b$ steps. Summing $f(n - ib)$ across $n / b$ levels gives:
   $$T(n) = O(n \cdot f(n))$$
   For standard non-decreasing functions such as $f(n) = 1$, $f(n) = n$, $f(n) = \log n$, or $f(n) = n^k$, the tight bound is $\Theta(n \cdot f(n))$.
3. **Case 3 ($a > 1$).** The number of active calls grows exponentially as $a^i$ at level $i$, reaching $a^{n/b}$ leaves at depth $n/b$. The standard decreasing-function statement gives the upper bound:
   $$T(n) = O(a^{n/b} \cdot f(n))$$
   When $f(n) = 1$, this bound simplifies directly to $\Theta(a^{n/b})$. More generally, when $f(n) = O(n^k)$ and $a > 1$, the exact geometric series still sums to $\Theta(a^{n/b})$ because exponential leaf growth dominates polynomial work at higher levels.

---

### Task 1, Function 1: $T(n) = T(n - 1) + 1$

```java
void fun(int n) {
    if (n > 0) {
        System.out.println(n);
        fun(n - 1);
    }
}
```

#### Parameters

- $a = 1$ (one recursive call).
- $b = 1$ (input decreases by $1$ per call).
- $f(n) = 1$ (constant non-recursive work).

#### Derivation from code

- The condition `if (n > 0)` executes in $O(1)$ time.
- When $n > 0$, `System.out.println(n)` executes once, taking constant time $1$.
- The recursive call `fun(n - 1)` takes $T(n - 1)$ time.
- When $n = 0$, the condition fails and the call returns in constant time $T(0) = c$.

Adding the non-recursive work and the recursive call gives:

$$T(n) = T(n - 1) + 1, \quad T(0) = c$$

#### Step-by-step manual solution (back-substitution)

$$
\begin{aligned}
T(n) &= T(n - 1) + 1 \\
     &= [T(n - 2) + 1] + 1 = T(n - 2) + 2 \\
     &= [T(n - 3) + 1] + 2 = T(n - 3) + 3 \\
     &\;\;\vdots \\
     &= T(n - k) + k
\end{aligned}
$$

To reach the base case $T(0)$, set $n - k = 0$, which gives $k = n$:

$$T(n) = T(0) + n = c + n = \Theta(n)$$

#### Recursion depth and call structure

- **Recursion depth:** $n$ recursive steps (call stack height is $n + 1$ frames, from `fun(n)` down to `fun(0)`).
- **Recursion chain:** shown in the left panel of the Task 1 linear chains diagram below.

#### Master Theorem application and comparison

- Here $a = 1$, $b = 1$, and $f(n) = 1$.
- Since $a = 1$, **Case 2** applies:
  $$T(n) = \Theta(n \cdot f(n)) = \Theta(n \cdot 1) = \Theta(n)$$
- **Comparison:** the manual expansion gives $n + c = \Theta(n)$ and the Master Theorem gives $\Theta(n)$. Both results match.

---

### Task 1, Function 2: $T(n) = T(n - 1) + n$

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

#### Parameters

- $a = 1$ (one recursive call).
- $b = 1$ (input decreases by $1$ per call).
- $f(n) = n$ (linear loop work per call).

#### Derivation from code

- The base check `if (n > 0)` takes $O(1)$ time.
- The `for` loop runs `i` from $0$ to $n - 1$, executing `System.out.println(n)` exactly $n$ times. That work is $\Theta(n)$.
- The single recursive call `fun(n - 1)` contributes $T(n - 1)$.
- For $n = 0$, the function terminates in constant time $T(0) = c$.

Combining these costs yields:

$$T(n) = T(n - 1) + n, \quad T(0) = c$$

#### Step-by-step manual solution (back-substitution)

$$
\begin{aligned}
T(n) &= T(n - 1) + n \\
     &= T(n - 2) + (n - 1) + n \\
     &= T(n - 3) + (n - 2) + (n - 1) + n \\
     &\;\;\vdots \\
     &= T(n - k) + \sum_{j = n - k + 1}^{n} j
\end{aligned}
$$

Set $n - k = 0$, so $k = n$:

$$T(n) = T(0) + (1 + 2 + \dots + n) = c + \frac{n(n + 1)}{2} = \frac{n^2}{2} + \frac{n}{2} + c = \Theta(n^2)$$

#### Recursion depth and call structure

- **Recursion depth:** $n$ recursive steps ($n + 1$ stack frames total).
- **Recursion chain:** shown in the middle panel of the Task 1 linear chains diagram below.

#### Master Theorem application and comparison

- Here $a = 1$, $b = 1$, and $f(n) = n$.
- Since $a = 1$, **Case 2** applies:
  $$T(n) = \Theta(n \cdot f(n)) = \Theta(n \cdot n) = \Theta(n^2)$$
- **Comparison:** the manual arithmetic sum yields $\frac{n(n+1)}{2} + c = \Theta(n^2)$ and the Master Theorem yields $\Theta(n^2)$. Both results match.

---

### Task 1, Function 3: $T(n) = T(n - 1) + \log n$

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

#### Parameters

- $a = 1$ (one recursive call).
- $b = 1$ (input decreases by $1$ per call).
- $f(n) = \log n$ (logarithmic loop work per call, base 2).

#### Derivation from code

- Inside `if (n > 0)`, the loop variable `i` starts at $1$ and doubles on every iteration: $i = 1, 2, 4, 8, \dots, 2^{m - 1} < n$.
- The loop stops when $2^m \ge n$, which happens after $m = \lceil \log_2 n \rceil$ iterations for $n \ge 1$ ($0$ iterations when $n = 1$). Asymptotically, the loop performs $\Theta(\log n)$ work.
- The recursive call `fun(n - 1)` takes $T(n - 1)$ time.
- The base case $n = 0$ takes constant time $T(0) = c$.

Combining both parts gives:

$$T(n) = T(n - 1) + \log n, \quad T(0) = c$$

#### Step-by-step manual solution (back-substitution)

$$
\begin{aligned}
T(n) &= T(n - 1) + \log n \\
     &= T(n - 2) + \log(n - 1) + \log n \\
     &\;\;\vdots \\
     &= T(0) + \log 1 + \log 2 + \dots + \log(n - 1) + \log n \\
     &= c + \sum_{j = 1}^{n} \log j = c + \log(n!)
\end{aligned}
$$

To establish the tight asymptotic bound for $\log(n!)$:

- **Upper bound:** each of the $n$ terms satisfies $\log j \le \log n$, so:
  $$\log(n!) = \sum_{j = 1}^{n} \log j \le \sum_{j = 1}^{n} \log n = n \log n \implies T(n) = O(n \log n)$$
- **Lower bound:** keeping only the upper half of the terms ($j \ge \lceil n/2 \rceil$), each term is at least $\log(n/2)$:
  $$\log(n!) \ge \sum_{j = \lceil n/2 \rceil}^{n} \log\left(\frac{n}{2}\right) \ge \frac{n}{2}(\log n - 1) = \Omega(n \log n)$$

Stirling's approximation ($\log_2(n!) = n \log_2 n - n \log_2 e + O(\log n)$) confirms the same leading term. Therefore:

$$T(n) = \Theta(n \log n)$$

#### Recursion depth and call structure

- **Recursion depth:** $n$ recursive steps ($n + 1$ stack frames total).
- **Recursion chain:** shown in the right panel below.

![Linear decreasing recursion chains for Task 1 Functions 1 to 3](images/task1_linear_recursion_chains.png)

#### Master Theorem application and comparison

- Here $a = 1$, $b = 1$, and $f(n) = \log n$.
- Since $a = 1$, **Case 2** applies:
  $$T(n) = \Theta(n \cdot f(n)) = \Theta(n \log n)$$
- **Comparison:** the manual expansion reduces to $\log(n!) + c = \Theta(n \log n)$, which matches the Case 2 Master Theorem result $\Theta(n \log n)$.

---

### Task 1, Function 4: $T(n) = 2T(n - 1) + 1$

```java
void fun(int n) {
    if (n > 0) {
        System.out.println(n);
        fun(n - 1);
        fun(n - 1);
    }
}
```

#### Parameters

- $a = 2$ (two recursive calls per invocation).
- $b = 1$ (input decreases by $1$ on each call).
- $f(n) = 1$ (constant work per call).

#### Derivation from code

- The check `if (n > 0)` and the single `System.out.println(n)` call perform $1$ unit of constant work.
- The function then makes two identical recursive calls to `fun(n - 1)`, each taking $T(n - 1)$ time, for a combined recursive cost of $2T(n - 1)$.
- When $n = 0$, the call stops in constant time $T(0) = c$.

This yields:

$$T(n) = 2T(n - 1) + 1, \quad T(0) = c$$

#### Step-by-step manual solution (back-substitution)

$$
\begin{aligned}
T(n) &= 2T(n - 1) + 1 \\
     &= 2[2T(n - 2) + 1] + 1 = 2^2 T(n - 2) + 2 + 1 \\
     &= 2^2[2T(n - 3) + 1] + 2 + 1 = 2^3 T(n - 3) + 2^2 + 2 + 1 \\
     &\;\;\vdots \\
     &= 2^k T(n - k) + \sum_{i = 0}^{k - 1} 2^i = 2^k T(n - k) + (2^k - 1)
\end{aligned}
$$

Set $n - k = 0$, so $k = n$:

$$T(n) = 2^n T(0) + (2^n - 1) = (c + 1) \cdot 2^n - 1 = \Theta(2^n)$$

#### Recursion depth and recursion tree

- **Recursion depth:** $n$ recursive steps (tree height is $n$, with $n + 1$ levels from level $0$ at `fun(n)` down to level $n$ at `fun(0)`).
- At level $i$ ($0 \le i \le n - 1$), there are $2^i$ calls, each of size $n - i$, doing $1$ print each, for $2^i$ total work at level $i$.
- At the leaf level $n$, there are $2^n$ base calls `fun(0)`.
- Summing internal prints across levels $0$ to $n - 1$ gives $\sum_{i = 0}^{n - 1} 2^i = 2^n - 1$.

![Recursion tree for Task 1 Function 4](images/task1_f4_recursion_tree.png)

#### Master Theorem application and comparison

- Here $a = 2$, $b = 1$, and $f(n) = 1$.
- Since $a = 2 > 1$, **Case 3** applies:
  $$T(n) = \Theta(a^{n/b} \cdot f(n)) = \Theta(2^{n/1} \cdot 1) = \Theta(2^n)$$
- **Comparison:** the manual expansion gives $(c + 1)2^n - 1 = \Theta(2^n)$, and the Master Theorem gives $\Theta(2^n)$. Both methods agree.

---

### Comparison of the four decreasing functions

| Function | Recurrence | $a$ | $b$ | $f(n)$ | Depth | Master Theorem case | Manual result | Theorem result | Exact `println` count |
| --- | --- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| Function 1 | $T(n) = T(n - 1) + 1$ | $1$ | $1$ | $1$ | $n$ | Case 2 ($a = 1$) | $\Theta(n)$ | $\Theta(n)$ | $n$ |
| Function 2 | $T(n) = T(n - 1) + n$ | $1$ | $1$ | $n$ | $n$ | Case 2 ($a = 1$) | $\Theta(n^2)$ | $\Theta(n^2)$ | $n(n + 1)/2$ |
| Function 3 | $T(n) = T(n - 1) + \log n$ | $1$ | $1$ | $\log n$ | $n$ | Case 2 ($a = 1$) | $\Theta(n \log n)$ | $\Theta(n \log n)$ | $\sum_{j=1}^{n} \lceil \log_2 j \rceil$ |
| Function 4 | $T(n) = 2T(n - 1) + 1$ | $2$ | $1$ | $1$ | $n$ | Case 3 ($a > 1$) | $\Theta(2^n)$ | $\Theta(2^n)$ | $2^n - 1$ |

Key patterns across Task 1:

1. **Same recursion depth, different growth rates.** All four functions have recursion depth $n$ because every call reduces $n$ by $1$.
2. **Effect of $f(n)$ when $a = 1$.** In Functions 1, 2, and 3, changing the per-call loop from $1$ to $\log n$ to $n$ raises total complexity from $\Theta(n)$ to $\Theta(n \log n)$ to $\Theta(n^2)$, a direct factor of $n$ multiplied by $f(n)$.
3. **Effect of branching factor $a$.** Function 4 performs only $O(1)$ work per call, which is less work per call than Functions 2 and 3. Doubling the recursive calls from $a = 1$ to $a = 2$ turns a linear chain into a full binary tree of height $n$, pushing the total runtime to $\Theta(2^n)$. At $n = 16$, Function 4 executes $65{,}535$ prints compared to $136$ for Function 2.

---

## Task 2: Dividing functions and Master Theorem

### Master Theorem for dividing functions

A dividing (divide-and-conquer) recurrence relation has the form:

$$T(n) = a T\left(\frac{n}{b}\right) + f(n)$$

where:
- $a \ge 1$ is the number of recursive subproblems created at each step.
- $b > 1$ is the factor by which the input size is divided at each step.
- $f(n)$ is the non-recursive work performed outside the recursive calls (dividing the problem and combining results).

The Master Theorem compares the non-recursive work $f(n)$ against the watershed function $n^{\log_b a}$, which represents the number of leaves in the recursion tree:

1. **Case 1 (leaves dominate).** If $f(n) = O\!\left(n^{\log_b a - \varepsilon}\right)$ for some constant $\varepsilon > 0$ (meaning $f(n)$ is polynomially smaller than $n^{\log_b a}$), then:
   $$T(n) = \Theta\!\left(n^{\log_b a}\right)$$
2. **Case 2 (balanced across levels).** If $f(n) = \Theta\!\left(n^{\log_b a} \log^k n\right)$ for some constant $k \ge 0$ (in the common $k = 0$ form, $f(n) = \Theta(n^{\log_b a})$), then:
   $$T(n) = \Theta\!\left(n^{\log_b a} \log^{k + 1} n\right)$$
3. **Case 3 (root dominates).** If $f(n) = \Omega\!\left(n^{\log_b a + \varepsilon}\right)$ for some constant $\varepsilon > 0$ (meaning $f(n)$ is polynomially larger than $n^{\log_b a}$), and the regularity condition $a f(n/b) \le c f(n)$ holds for some constant $c < 1$ and all sufficiently large $n$, then:
   $$T(n) = \Theta(f(n))$$

To choose the case for any dividing recurrence, compute $n^{\log_b a}$ first, compare its growth rate against $f(n)$, and check the regularity condition whenever Case 3 applies. In the recursion-tree analyses below, we assume $n = 2^m$ so that every division $n / 2^i$ is exact; integer division for arbitrary $n$ changes the tree height to $\lfloor \log_2 n \rfloor$ and leaves every asymptotic bound unchanged.

---

### Task 2, Function 1: $T(n) = T(n / 2) + 1$

```java
void fun(int n) {
    if (n > 1) {
        System.out.println(n);
        fun(n / 2);
    }
}
```

#### Parameters

- $a = 1$ (one recursive subproblem).
- $b = 2$ (input size is halved on each call).
- $f(n) = 1$ (constant work per call).

#### Derivation from code

- The condition `if (n > 1)` and the single `System.out.println(n)` call take constant time $1$.
- The function calls `fun(n / 2)` once, contributing $T(n / 2)$.
- When $n \le 1$, the recursion stops in constant time $T(1) = c$.

This produces:

$$T(n) = T\left(\frac{n}{2}\right) + 1, \quad T(1) = c$$

#### Recursion tree and level-by-level analysis

![Recursion tree for Task 2 Function 1](images/task2_f1_recursion_tree.png)

| Level $i$ | Number of calls | Input size | Work per call | Total work at level $i$ |
| :---: | :---: | :---: | :---: | :---: |
| $0$ | $1$ | $n$ | $1$ | $1$ |
| $1$ | $1$ | $n / 2$ | $1$ | $1$ |
| $2$ | $1$ | $n / 4$ | $1$ | $1$ |
| $\vdots$ | $\vdots$ | $\vdots$ | $\vdots$ | $\vdots$ |
| $i$ | $1$ | $n / 2^i$ | $1$ | $1$ |
| $\log_2 n - 1$ | $1$ | $2$ | $1$ | $1$ |
| $\log_2 n$ (leaf) | $1$ | $1$ | $c$ | $c$ |

- **Height of recursion tree:** recursion stops when $n / 2^h = 1 \implies 2^h = n \implies h = \log_2 n$. There are $\log_2 n$ internal levels plus $1$ leaf level ($\log_2 n + 1$ levels total).
- **Step-by-step calculation of total work:**
  $$T(n) = \sum_{i = 0}^{\log_2 n - 1} 1 + T(1) = \log_2 n + c = \Theta(\log n)$$

#### Master Theorem application and comparison

- Compute the watershed function: $n^{\log_b a} = n^{\log_2 1} = n^0 = 1$.
- Compare $f(n) = 1$ with $n^{\log_2 1} = 1$: we have $f(n) = \Theta(n^{\log_2 1} \log^0 n)$.
- **Case 2** applies with $k = 0$:
  $$T(n) = \Theta\!\left(n^{\log_2 1} \log^{0 + 1} n\right) = \Theta(1 \cdot \log n) = \Theta(\log n)$$
- **Comparison:** the recursion tree gives $\log_2 n + c = \Theta(\log n)$, matching the Master Theorem result $\Theta(\log n)$.

---

### Task 2, Function 2: $T(n) = T(n / 2) + n$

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

#### Parameters

- $a = 1$ (one recursive subproblem).
- $b = 2$ (input size is halved on each call).
- $f(n) = n$ (linear work per call).

#### Derivation from code

- Inside `if (n > 1)`, the `for` loop executes `System.out.println(n)` exactly $n$ times, giving $f(n) = n$.
- The function then makes a single recursive call `fun(n / 2)`, contributing $T(n / 2)$.
- For $n \le 1$, the base case takes constant time $T(1) = c$.

This produces:

$$T(n) = T\left(\frac{n}{2}\right) + n, \quad T(1) = c$$

#### Recursion tree and level-by-level analysis

![Recursion tree for Task 2 Function 2](images/task2_f2_recursion_tree.png)

| Level $i$ | Number of calls | Input size | Work per call | Total work at level $i$ |
| :---: | :---: | :---: | :---: | :---: |
| $0$ | $1$ | $n$ | $n$ | $n$ |
| $1$ | $1$ | $n / 2$ | $n / 2$ | $n / 2$ |
| $2$ | $1$ | $n / 4$ | $n / 4$ | $n / 4$ |
| $\vdots$ | $\vdots$ | $\vdots$ | $\vdots$ | $\vdots$ |
| $i$ | $1$ | $n / 2^i$ | $n / 2^i$ | $n / 2^i$ |
| $\log_2 n - 1$ | $1$ | $2$ | $2$ | $2$ |
| $\log_2 n$ (leaf) | $1$ | $1$ | $c$ | $c$ |

- **Height of recursion tree:** $n / 2^h = 1 \implies h = \log_2 n$ ($\log_2 n + 1$ levels total).
- **Step-by-step calculation of total work:**
  $$
  \begin{aligned}
  T(n) &= n + \frac{n}{2} + \frac{n}{4} + \dots + 2 + T(1) \\
       &= n \sum_{i = 0}^{\log_2 n - 1} \left(\frac{1}{2}\right)^i + c \\
       &= n \cdot \frac{1 - (1/2)^{\log_2 n}}{1 - 1/2} + c \\
       &= n \cdot 2\left(1 - \frac{1}{n}\right) + c \\
       &= 2n - 2 + c = \Theta(n)
  \end{aligned}
  $$
  Because the geometric ratio is $1/2 < 1$, the work at the root ($n$) already accounts for more than half of the total work.

#### Master Theorem application and comparison

- Compute the watershed function: $n^{\log_b a} = n^{\log_2 1} = n^0 = 1$.
- Compare $f(n) = n$ with $n^0 = 1$: we have $f(n) = \Omega(n^{0 + \varepsilon})$ for $\varepsilon = 1 > 0$.
- Check the regularity condition:
  $$a \cdot f\left(\frac{n}{b}\right) = 1 \cdot \frac{n}{2} = \frac{1}{2} n \le c \cdot n$$
  This holds for $c = \frac{1}{2} < 1$ and all $n \ge 1$.
- **Case 3** applies:
  $$T(n) = \Theta(f(n)) = \Theta(n)$$
- **Comparison:** the recursion-tree geometric sum gives $2n - 2 + c = \Theta(n)$, matching the Case 3 Master Theorem result $\Theta(n)$.

---

### Task 2, Function 3: $T(n) = 2T(n / 2) + n$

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

#### Parameters

- $a = 2$ (two recursive subproblems).
- $b = 2$ (input size is halved for each subproblem).
- $f(n) = n$ (linear work per call).

#### Derivation from code

- Inside `if (n > 1)`, the `for` loop prints `n` exactly $n$ times, costing $f(n) = n$.
- The function invokes `fun(n / 2)` twice, contributing $2T(n / 2)$.
- When $n \le 1$, the call returns in constant time $T(1) = c$.

Combining both terms gives the classic merge-sort recurrence:

$$T(n) = 2T\left(\frac{n}{2}\right) + n, \quad T(1) = c$$

#### Recursion tree and level-by-level analysis

![Recursion tree for Task 2 Function 3](images/task2_f3_recursion_tree.png)

| Level $i$ | Number of calls | Input size | Work per call | Total work at level $i$ |
| :---: | :---: | :---: | :---: | :---: |
| $0$ | $1 = 2^0$ | $n$ | $n$ | $1 \cdot n = n$ |
| $1$ | $2 = 2^1$ | $n / 2$ | $n / 2$ | $2 \cdot (n / 2) = n$ |
| $2$ | $4 = 2^2$ | $n / 4$ | $n / 4$ | $4 \cdot (n / 4) = n$ |
| $\vdots$ | $\vdots$ | $\vdots$ | $\vdots$ | $\vdots$ |
| $i$ | $2^i$ | $n / 2^i$ | $n / 2^i$ | $2^i \cdot (n / 2^i) = n$ |
| $\log_2 n - 1$ | $n / 2$ | $2$ | $2$ | $(n / 2) \cdot 2 = n$ |
| $\log_2 n$ (leaves) | $2^{\log_2 n} = n$ | $1$ | $c$ | $n \cdot c = \Theta(n)$ |

- **Height of recursion tree:** $n / 2^h = 1 \implies h = \log_2 n$ ($\log_2 n + 1$ levels total).
- **Step-by-step calculation of total work:** every internal level from $i = 0$ to $i = \log_2 n - 1$ performs exactly $n$ units of print work, and the $n$ leaves contribute $n \cdot T(1) = c n$:
  $$T(n) = \sum_{i = 0}^{\log_2 n - 1} n + n \cdot T(1) = n \log_2 n + c n = \Theta(n \log n)$$

#### Master Theorem application and comparison

- Compute the watershed function: $n^{\log_b a} = n^{\log_2 2} = n^1 = n$.
- Compare $f(n) = n$ with $n^{\log_2 2} = n$: we have $f(n) = \Theta(n^{\log_2 2} \log^0 n)$.
- **Case 2** applies with $k = 0$:
  $$T(n) = \Theta\!\left(n^{\log_2 2} \log^{0 + 1} n\right) = \Theta(n \log n)$$
- **Comparison:** the recursion tree gives $n \log_2 n + c n = \Theta(n \log n)$, matching the Master Theorem result $\Theta(n \log n)$.

---

### Comparison of the three dividing functions

| Function | Recurrence | $a$ | $b$ | $f(n)$ | $n^{\log_b a}$ | Tree height | Work per level $i$ | Master Theorem case | Final complexity | Exact `println` count ($n = 2^m$) |
| --- | --- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| Function 1 | $T(n) = T(n / 2) + 1$ | $1$ | $2$ | $1$ | $1$ | $\log_2 n$ | $1$ | Case 2 ($k = 0$) | $\Theta(\log n)$ | $\log_2 n$ |
| Function 2 | $T(n) = T(n / 2) + n$ | $1$ | $2$ | $n$ | $1$ | $\log_2 n$ | $n / 2^i$ | Case 3 ($c = 1/2$) | $\Theta(n)$ | $2n - 2$ |
| Function 3 | $T(n) = 2T(n / 2) + n$ | $2$ | $2$ | $n$ | $n$ | $\log_2 n$ | $n$ | Case 2 ($k = 0$) | $\Theta(n \log n)$ | $n \log_2 n$ |

Key patterns across Task 2:

1. **Logarithmic depth.** Dividing the input by $2$ at every step compresses the recursion height from $n$ (in Task 1) down to $\log_2 n$.
2. **Shrinking work vs. constant-per-level work.** In Function 2, a single branch cuts the loop work in half at every level, producing a convergent geometric series bounded by $2n$. In Function 3, two branches cancel the halving ($2^i \cdot n/2^i = n$), keeping every level equal to $n$ and multiplying the root work by the tree height $\log_2 n$.
3. **Decreasing vs. dividing with two branches.** Compare Task 1 Function 4 ($T(n) = 2T(n - 1) + 1$) with Task 2 Function 3 ($T(n) = 2T(n / 2) + n$). Both make $2$ recursive calls. Because subtracting $1$ gives tree height $n$, Task 1 Function 4 creates $2^n$ leaves and runs in $\Theta(2^n)$. Because dividing by $2$ gives tree height $\log_2 n$, Task 2 Function 3 creates only $2^{\log_2 n} = n$ leaves and runs in $\Theta(n \log n)$, even though it performs a linear loop at every node.

---

## Empirical verification in Java

All seven functions are implemented in `code/` with instrumentation counters that record the exact number of `System.out.println` executions and recursion depth without altering the loop or branching logic.

### How to compile and run

```bash
cd code
javac Task1DecreasingFunctions.java Task2DividingFunctions.java ComplexityVerification.java
java Task1DecreasingFunctions
java Task2DividingFunctions
java ComplexityVerification
```

### Measured output summary

#### Task 1 (`println` executions)

| $n$ | F1: $T(n - 1) + 1$ ($= n$) | F2: $T(n - 1) + n$ ($= n(n+1)/2$) | F3: $T(n - 1) + \log n$ | F4: $2T(n - 1) + 1$ ($= 2^n - 1$) | Recursion depth |
| :---: | :---: | :---: | :---: | :---: | :---: |
| $1$ | $1$ | $1$ | $0$ | $1$ | $1$ |
| $2$ | $2$ | $3$ | $1$ | $3$ | $2$ |
| $4$ | $4$ | $10$ | $5$ | $15$ | $4$ |
| $8$ | $8$ | $36$ | $17$ | $255$ | $8$ |
| $12$ | $12$ | $78$ | $33$ | $4{,}095$ | $12$ |
| $16$ | $16$ | $136$ | $49$ | $65{,}535$ | $16$ |

#### Task 2 (`println` executions for $n = 2^m$)

| $n$ | F1: $T(n/2) + 1$ ($= \log_2 n$) | F2: $T(n/2) + n$ ($= 2n - 2$) | F3: $2T(n/2) + n$ ($= n \log_2 n$) | Tree height |
| :---: | :---: | :---: | :---: | :---: |
| $2$ | $1$ | $2$ | $2$ | $1$ |
| $4$ | $2$ | $6$ | $8$ | $2$ |
| $8$ | $3$ | $14$ | $24$ | $3$ |
| $16$ | $4$ | $30$ | $64$ | $4$ |
| $32$ | $5$ | $62$ | $160$ | $5$ |
| $64$ | $6$ | $126$ | $384$ | $6$ |
| $128$ | $7$ | $254$ | $896$ | $7$ |

Every measured count matches the closed-form formula derived manually above.

![Empirical growth comparison between decreasing and dividing recurrences](images/complexity_growth_comparison.png)

---

## References

1. Cormen, T. H., Leiserson, C. E., Rivest, R. L., & Stein, C. (2022). *Introduction to Algorithms* (4th ed.), Chapter 4: Divide-and-Conquer (Sections 4.4 Recursion-Tree Method and 4.5 Master Method). MIT Press.
2. Bari, A. (2018). *Algorithms* video lecture series: Recurrence Relations (Decreasing and Dividing Functions), Master Theorem for Subtracting Functions, and Master Theorem for Dividing Functions. YouTube. https://www.youtube.com/@abdul_bari
3. MIT OpenCourseWare. *6.006 Introduction to Algorithms*: Lecture notes on Recurrences and Asymptotic Complexity. https://ocw.mit.edu/courses/6-006-introduction-to-algorithms-spring-2020/
4. GeeksforGeeks. *Master Theorem for Subtract and Conquer Recurrences* and *How to Analyse Loops and Recursive Functions*. https://www.geeksforgeeks.org/
5. Ala-Too International University, Design and Analysis of Algorithms (OCS) lecture materials on Recurrence Relations and Master Theorem.
