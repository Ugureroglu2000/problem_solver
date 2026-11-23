# Problem Solving Project

A collection of 28 beginner-to-advanced algorithm solutions in Python,
TypeScript, and Java. Python scripts are in `solutions/`, TypeScript solutions
are in `solutionsTypeScript/`, and the Java 8 Maven project and JUnit tests are
in `solutionJava/`.

## Run

From the project root, run the Python examples:

```bash
python3 run_all.py
python3 solutions/two_sum.py
```

Run the Java JUnit suite from the Java project directory:

```bash
cd solutionJava
mvn test
```

## TypeScript Setup and Tests

Install Node.js 20 or later (npm is included). From the repository root, install
the TypeScript development dependency once:

```bash
cd solutionsTypeScript
npm install
```

Run every TypeScript test:

```bash
npm test
```

To run tests for one problem, build once and pass the test name to Node's test
runner. For example:

```bash
npm run build
node --test --test-name-pattern="Two Sum" test/solutions.test.js
```

Replace `Two Sum` with a test name such as `Coin Change` or `Binary Search`.
The complete list of test names is in
[solutionsTypeScript/README.md](solutionsTypeScript/README.md).

Each Python solution file can be run individually. In Java, each problem's method, `@Test` cases, and `main` runner are together in a `*Test.java` file under `solutionJava/src/test/java`. See [solutionJava/README.md](solutionJava/README.md) for the Java class map and [solutionsTypeScript/README.md](solutionsTypeScript/README.md) for TypeScript setup.

## Problem Path

### Week 1: Fundamentals
1. Reverse a String - `reverse_string.py`
2. Palindrome - `palindrome.py`
3. Anagram - `anagram.py`
4. FizzBuzz - `fizzbuzz.py`
5. Factorial - `factorial.py`
6. Fibonacci - `fibonacci.py`
7. Prime Number - `prime_numbers.py`
8. Missing Number - `missing_number.py`
9. Duplicates - `duplicates.py`
10. Second Largest Element - `second_largest.py`

### Week 2: Arrays & Hash Maps
1. Two Sum - `two_sum.py`
2. Merge Sorted Arrays - `merge_sorted_arrays.py`
3. Move Zeros - `move_zeros.py`
4. Group Anagrams - `group_anagrams.py`
5. Word Frequencies - `word_frequencies.py`
6. Majority Element (> N/2) - `majority_element.py`

### Week 3: Searching & Linked Lists
1. Binary Search - `binary_search.py`
2. Reverse Linked List - `reverse_linked_list.py`
3. Find Middle Node - `find_middle_node.py`
4. Detect Cycle - `detect_cycle.py`
5. Merge Linked Lists - `merge_linked_lists.py`

### Week 4: Interview Favorites
1. Maximum Sum Subarray - `maximum_sum_subarray.py`
2. Longest Substring Without Repeating Characters - `longest_substring_without_repeating.py`
3. Climbing Stairs - `climbing_stairs.py`
4. Minimum Window Substring - `minimum_window_substring.py`

### Week 5+: Senior-Level Questions
1. House Robber - `house_robber.py`
2. Coin Change - `coin_change.py`
3. Longest Increasing Subsequence - `longest_increasing_subsequence.py`

`linked_list.py` provides a shared node and conversion helpers for the Python linked-list examples; it is not a separate problem.

## Notes

- Binary search expects sorted input and returns the first matching index, or `-1` if absent.
- `move_zeros` changes the input list in place and returns it.
- Linked-list operations use `ListNode` objects and relink nodes in place.
- `missing_number` expects distinct values from `0` through `n` with exactly one value missing.
- `second_largest` considers distinct values and raises `ValueError` if fewer than two are provided.
- `coin_change` returns `-1` when no combination can make the requested amount.

Requires Python 3.6 or later. No third-party packages are needed.