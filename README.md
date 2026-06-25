# LeetCode 49 - Group Anagrams

## Problem Statement

Given an array of strings `strs`, group the anagrams together. You may return the answer in any order.

### Example

**Input**

```text
["eat","tea","tan","ate","nat","bat"]
```

**Output**

```text
[
  ["eat","tea","ate"],
  ["tan","nat"],
  ["bat"]
]
```

---

## Approach

The solution uses a **HashMap** to group words by their sorted character sequence.

### Algorithm

1. Iterate through each string in the input array.
2. Convert the string to a character array.
3. Sort the characters.
4. Use the sorted string as the key in a `HashMap`.
5. Store the original string in the corresponding list.
6. Return all grouped lists.

### Why does this work?

Anagrams contain the same letters. After sorting, every anagram produces the same string.

Example:

```
eat → aet
tea → aet
ate → aet
```

All three belong to the same group.

---

## Complexity Analysis

Let:

* **n** = number of strings
* **k** = maximum length of a string

**Time Complexity**

```
O(n × k log k)
```

Sorting each string takes `O(k log k)`.

**Space Complexity**

```
O(n × k)
```

---

## Edge Cases Covered

* Null input array
* Null string inside the array
* Empty string
* Single string
* Duplicate strings
* Normal grouping

---

## Unit Testing

JUnit 5 is used for testing.

Code coverage is generated using **JaCoCo**.

Coverage Achieved:

* Instruction Coverage: **100%**
* Branch Coverage: **100%**

---

## How to Run

Compile and execute tests:

```bash
mvn clean test
```

Generate code coverage report:

```bash
mvn clean test
```

Open coverage report:

```bash
open target/site/jacoco/index.html
```
