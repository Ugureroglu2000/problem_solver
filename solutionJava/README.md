# Java Solutions

Java 8 implementations of the 28 problems in the same weekly order as the Python project. Each problem's implementation, JUnit 5 tests, and `main` runner are together in one `*Test.java` file under `src/test/java/com/pythonproblems/solutions`. `ListNode.java` is the shared linked-list helper.

## Run Tests

From this directory:

```bash
mvn test
```

Run one problem's tests with:

```bash
mvn -Dtest=AnagramTest test
mvn -Dtest=TwoSumTest test
```

## Class Map

### Week 1: Fundamentals
1. Reverse a String - `ReverseStringTest`
2. Palindrome - `PalindromeTest`
3. Anagram and Find All Anagrams in a String - `AnagramTest`
4. FizzBuzz - `FizzBuzzTest`
5. Factorial - `FactorialTest`
6. Fibonacci - `FibonacciTest`
7. Prime Number - `PrimeNumberTest`
8. Missing Number - `MissingNumberTest`
9. Duplicates - `DuplicatesTest`
10. Second Largest Element - `SecondLargestTest`

### Week 2: Arrays & Hash Maps
1. Two Sum - `TwoSumTest`
2. Merge Sorted Arrays - `MergeSortedArraysTest`
3. Move Zeros - `MoveZerosTest`
4. Group Anagrams - `GroupAnagramsTest`
5. Word Frequencies - `WordFrequenciesTest`
6. Majority Element (> N/2) - `MajorityElementTest`

### Week 3: Searching & Linked Lists
1. Binary Search - `BinarySearchTest`
2. Reverse Linked List - `ReverseLinkedListTest`
3. Find Middle Node - `FindMiddleNodeTest`
4. Detect Cycle - `DetectCycleTest`
5. Merge Linked Lists - `MergeLinkedListsTest`

### Week 4: Interview Favorites
1. Maximum Sum Subarray - `MaximumSumSubarrayTest`
2. Longest Substring Without Repeating Characters - `LongestSubstringWithoutRepeatingTest`
3. Climbing Stairs - `ClimbingStairsTest`
4. Minimum Window Substring - `MinimumWindowSubstringTest`

### Week 5+: Senior-Level Questions
1. House Robber - `HouseRobberTest`
2. Coin Change - `CoinChangeTest`
3. Longest Increasing Subsequence - `LongestIncreasingSubsequenceTest`

Each problem class contains the solution method, its annotated JUnit tests, and a `main` method for direct execution from an IDE. Linked-list solutions use the shared `ListNode` class.