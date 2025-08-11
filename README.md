# Levenshtein Distance Java Implementations

This project provides two Java implementations for calculating the [Levenshtein distance](https://en.wikipedia.org/wiki/Levenshtein_distance) (edit distance) between strings:

- **Levenshtein.java**: Standard dynamic programming approach.
- **OptimisedLevenshtein.java**: Space-optimized approach using only two arrays.

Both implementations support:
- Standard Levenshtein distance (equal cost for insert, delete, substitute)
- Weighted edit distance (custom costs for insert, delete, substitute)
- Dictionary-based word suggestion using edit distance

---

## Files

- `src/Levenshtein.java`  
  Standard DP implementation with full matrix.

- `src/OptimisedLevenshtein.java`  
  Space-optimized implementation using two arrays.

---

## Features

### 1. Standard Levenshtein Distance
Calculates the minimum number of single-character edits (insertions, deletions, substitutions) required to change one string into another.

### 2. Weighted Edit Distance
Allows custom costs for insertion, deletion, and substitution operations.

### 3. Dictionary-Based Suggestion
Given an input word and a dictionary, suggests the closest words based on minimum edit distance.

---

## Usage

Both classes include a `main` method with sample test cases.  
To run:

```sh
javac src/Levenshtein.java
javac src/OptimisedLevenshtein.java
java -cp src Levenshtein
java -cp src OptimisedLevenshtein
```

---

## Example Output

```
Task 1: Standard Levenshtein Distance
kitten -> sitting: 3
flaw -> lawn: 2
algorithm -> logarithm: 3

Task 2: Weighted Edit Distance
kitten -> sitting (1,2,3): 7
flaw -> lawn (2,2,1): 4
algorithm -> logarithm (1,3,2): 6

Task 3: Dictionary Suggestion
Suggestions for 'dat': [bat, cat, ...]
```

---

## How It Works

- **Levenshtein.java** uses a 2D array for dynamic programming.
- **OptimisedLevenshtein.java** reduces space complexity to O(n) by using only two 1D arrays.
- Both support custom operation costs and dictionary-based suggestions.

---

## License

This project is provided for educational purposes.