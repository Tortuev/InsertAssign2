# Assignment 2: Algorithmic Analysis and Peer Code Review

## 🎯 Learning Goals

* Implement a fundamental sorting algorithm with optimizations
* Conduct asymptotic analysis using Big-O, Big-Theta, Big-Omega
* Perform peer review of another student’s algorithm (Selection Sort)
* Validate theoretical complexity through empirical benchmarks
* Document findings in a clear report with Git workflow

---

## 1. Algorithm Implemented: Insertion Sort (Optimized)

### ✅ Description

I implemented **Insertion Sort** with two optimizations:

1. **Binary Search** to find the insertion position, which reduces the number of comparisons.
2. **Early Exit** check: if the array is already sorted, the algorithm stops in `O(n)` time.

---

## 2. Theoretical Analysis

| Case           | Complexity | Explanation                                                   |
| -------------- | ---------- | ------------------------------------------------------------- |
| **Best Case**  | Ω(n)       | Already sorted input → only one pass required                 |
| **Average**    | Θ(n²)      | Random input → each element is inserted roughly in the middle |
| **Worst Case** | O(n²)      | Reverse-sorted input → each element shifts across the array   |

---

## 3. Empirical Measurements

Benchmarks were executed on random arrays and nearly-sorted arrays.

N	     Random array (ms)	Nearly-sorted array (ms)
100	   0.6167 ms	        0.0335 ms
1000	 1.8104 ms	        0.1514 ms
5000	 6.0538 ms	        10.1642 ms
10000	 18.4255 ms	        2.2738 ms
---

## 4. Discussion of Results

As expected, the runtime for **random arrays** grows quadratically, matching the theoretical complexity of `O(n²)`.
For **nearly-sorted arrays**, runtime grows much slower and is close to linear performance (`O(n)`), confirming the effectiveness of the optimizations.

This demonstrates that **Insertion Sort is inefficient on large, random datasets but performs exceptionally well on nearly-sorted inputs**, which makes it useful in hybrid algorithms such as **TimSort** (used in Python and Java standard libraries).

---

## 5. Peer Code Review (Partner → Selection Sort)

After reviewing my partner’s **Selection Sort** implementation:

* I reviewed my partner’s Selection Sort implementation. The code is correct and straightforward, but lacks optimizations for already-sorted arrays.
* It always runs all iterations, even when no swaps are needed. To improve, one could add an early-exit check (if no swap in a full pass, break),
* and avoid redundant swaps when the minimal index equals the current index. Also, adding comments, handling edge cases (empty array, single-element array),
* and including benchmarking data would further strengthen the implementation.

---

## 6. Git Workflow

* Created a separate branch `feature/insertion-sort-optimized`
* Added meaningful commits: `Added binary search optimization`, `Added benchmark results`
* Opened Pull Request for peer review → received feedback
* Merged into `main` branch after adjustments

---

## 7. Conclusion

* **Theoretical analysis** matches the benchmark results: `O(n²)` in the worst case, but nearly `O(n)` for already-sorted data.
* **Optimizations** (binary search + early exit) significantly improve performance in practical cases.
* **Peer review** provided valuable insights into improving Selection Sort.
* **Git workflow** ensured clean collaboration and traceability.

---
