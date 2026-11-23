import assert from "node:assert/strict";
import test from "node:test";
import { isAnagram, isAnagramOptimized } from "../dist/anagram.js";
import { binarySearch } from "../dist/binary_search.js";
import { climbingStairs } from "../dist/climbing_stairs.js";
import { coinChange } from "../dist/coin_change.js";
import { hasCycle } from "../dist/detect_cycle.js";
import { findDuplicates } from "../dist/duplicates.js";
import { factorial } from "../dist/factorial.js";
import { fibonacciIterative, fibonacciSequence } from "../dist/fibonacci.js";
import { findMiddleNode } from "../dist/find_middle_node.js";
import { fizzbuzz } from "../dist/fizzbuzz.js";
import { groupAnagrams } from "../dist/group_anagrams.js";
import { houseRobber } from "../dist/house_robber.js";
import { linkedListValues, makeLinkedList } from "../dist/linked_list.js";
import { longestIncreasingSubsequence } from "../dist/longest_increasing_subsequence.js";
import { longestSubstringWithoutRepeating } from "../dist/longest_substring_without_repeating.js";
import { majorityElement } from "../dist/majority_element.js";
import { maximumSumSubarray } from "../dist/maximum_sum_subarray.js";
import { mergeLinkedLists } from "../dist/merge_linked_lists.js";
import { mergeSortedArrays } from "../dist/merge_sorted_arrays.js";
import { minimumWindowSubstring } from "../dist/minimum_window_substring.js";
import { missingNumber } from "../dist/missing_number.js";
import { moveZeros } from "../dist/move_zeros.js";
import { isPalindrome, isPalindromeTwoPointer } from "../dist/palindrome.js";
import { findPrimes, isPrime, sieveOfEratosthenes } from "../dist/prime_numbers.js";
import { reverseLinkedList } from "../dist/reverse_linked_list.js";
import {
  reverseStringLoop,
  reverseStringRecursion,
  reverseStringSimple,
  reverseWords,
} from "../dist/reverse_string.js";
import { secondLargest } from "../dist/second_largest.js";
import { twoSum } from "../dist/two_sum.js";
import { wordFrequencies } from "../dist/word_frequencies.js";

test("Anagram", () => {
  assert.equal(isAnagram("listens", "silents"), true);
  assert.equal(isAnagramOptimized("hello", "world"), false);
});

test("Palindrome", () => {
  assert.equal(isPalindrome("A man, a plan, a canal: Panama"), true);
  assert.equal(isPalindromeTwoPointer("hello"), false);
});

test("Reverse String", () => {
  assert.equal(reverseStringSimple("hello"), "olleh");
  assert.equal(reverseStringLoop("hello"), "olleh");
  assert.equal(reverseStringRecursion("hello"), "olleh");
  assert.equal(reverseWords("Hello   world"), "world Hello");
});

test("Word Frequencies", () => {
  assert.deepEqual(Object.fromEntries(Object.entries(wordFrequencies("Hello, world! Hello."))), {
    hello: 2,
    world: 1,
  });
});

test("Longest Substring Without Repeating Characters", () => {
  assert.equal(longestSubstringWithoutRepeating("abcabcbb"), 3);
});

test("Minimum Window Substring", () => {
  assert.equal(minimumWindowSubstring("ADOBECODEBANC", "ABC"), "BANC");
});

test("FizzBuzz", () => {
  assert.deepEqual(fizzbuzz(15).slice(0, 5), ["1", "2", "Fizz", "4", "Buzz"]);
  assert.equal(fizzbuzz(15)[14], "FizzBuzz");
});

test("Factorial", () => {
  assert.equal(factorial(5), 120);
});

test("Fibonacci", () => {
  assert.equal(fibonacciIterative(10), 55);
  assert.deepEqual(fibonacciSequence(5), [0, 1, 1, 2, 3]);
});

test("Prime Numbers", () => {
  assert.equal(isPrime(29), true);
  assert.deepEqual(findPrimes(1, 10), [2, 3, 5, 7]);
  assert.deepEqual(sieveOfEratosthenes(10), [2, 3, 5, 7]);
});

test("Missing Number", () => {
  assert.equal(missingNumber([3, 0, 1]), 2);
});

test("Duplicates", () => {
  assert.deepEqual(findDuplicates([1, 2, 3, 2, 4, 1, 1]), [2, 1]);
});

test("Second Largest", () => {
  assert.equal(secondLargest([10, 5, 8, 10, 3]), 8);
});

test("Two Sum", () => {
  assert.deepEqual(twoSum([2, 7, 11, 15], 9), [0, 1]);
});

test("Merge Sorted Arrays", () => {
  assert.deepEqual(mergeSortedArrays([1, 3], [2, 4]), [1, 2, 3, 4]);
});

test("Move Zeros", () => {
  const values = [0, 1, 0, 3, 12];
  assert.equal(moveZeros(values), values);
  assert.deepEqual(values, [1, 3, 12, 0, 0]);
});

test("Group Anagrams", () => {
  assert.deepEqual(groupAnagrams(["eat", "tea", "tan", "ate"]), [
    ["eat", "tea", "ate"],
    ["tan"],
  ]);
});

test("Majority Element", () => {
  assert.equal(majorityElement([2, 2, 1, 2]), 2);
  assert.equal(majorityElement([1, 2, 3]), null);
});

test("Binary Search", () => {
  assert.equal(binarySearch([1, 2, 2, 4], 2), 1);
});

test("Longest Increasing Subsequence", () => {
  assert.equal(longestIncreasingSubsequence([10, 9, 2, 5, 3, 7, 101, 18]), 4);
});

test("Find Middle Node", () => {
  const list = makeLinkedList([1, 2, 3, 4]);
  assert.equal(findMiddleNode(list)?.value, 3);
});

test("Reverse Linked List", () => {
  const list = makeLinkedList([1, 2, 3, 4]);
  assert.deepEqual(linkedListValues(reverseLinkedList(list)), [4, 3, 2, 1]);
});

test("Detect Cycle", () => {
  const cyclic = makeLinkedList([1, 2]);
  cyclic.next.next = cyclic;
  assert.equal(hasCycle(cyclic), true);
});

test("Merge Linked Lists", () => {
  const first = makeLinkedList([1, 3, 5]);
  const second = makeLinkedList([2, 4, 6]);
  assert.deepEqual(linkedListValues(mergeLinkedLists(first, second)), [1, 2, 3, 4, 5, 6]);
});

test("Maximum Sum Subarray", () => {
  assert.equal(maximumSumSubarray([-2, 1, -3, 4, -1, 2, 1, -5, 4]), 6);
});

test("Climbing Stairs", () => {
  assert.equal(climbingStairs(4), 5);
});

test("House Robber", () => {
  assert.equal(houseRobber([2, 7, 9, 3, 1]), 12);
});

test("Coin Change", () => {
  assert.equal(coinChange([1, 2, 5], 11), 3);
  assert.equal(coinChange([2], 3), -1);
});

test("invalid inputs retain explicit errors", () => {
  assert.throws(() => climbingStairs(-1), RangeError);
  assert.throws(() => coinChange([0], 5), RangeError);
  assert.throws(() => maximumSumSubarray([]), RangeError);
  assert.throws(() => secondLargest([4, 4]), RangeError);
});
