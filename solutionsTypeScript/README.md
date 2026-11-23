# TypeScript Problem Solutions

This folder contains TypeScript implementations of the same 28 problems listed
in the project [README](../README.md), plus a shared linked-list helper.
Function exports correspond to the Python solutions; input constraints and
return conventions are kept consistent where applicable.

## Setup

Requires Node.js 20 or later; npm is included with Node.js. From this directory,
install the development dependency:

```bash
npm install
```

## Run tests

Run the complete test suite:

```bash
npm test
```

`npm test` type-checks and compiles the solutions to `dist/`, then runs the
Node.js test suite.

To run one problem's test, build and use Node's test-name filter:

```bash
npm run build
node --test --test-name-pattern="Two Sum" test/solutions.test.js
```

Replace `Two Sum` with one of these test names:

`Anagram`, `Palindrome`, `Reverse String`, `Word Frequencies`,
`Longest Substring Without Repeating Characters`, `Minimum Window Substring`,
`FizzBuzz`, `Factorial`, `Fibonacci`, `Prime Numbers`, `Missing Number`,
`Duplicates`, `Second Largest`, `Two Sum`, `Merge Sorted Arrays`, `Move Zeros`,
`Group Anagrams`, `Majority Element`, `Binary Search`,
`Longest Increasing Subsequence`, `Find Middle Node`, `Reverse Linked List`,
`Detect Cycle`, `Merge Linked Lists`, `Maximum Sum Subarray`,
`Climbing Stairs`, `House Robber`, or `Coin Change`.

## Files

Problem files use the matching snake_case names from `solutions/`. The
`linked_list.ts` module exports `ListNode`, `makeLinkedList`, and
`linkedListValues` for the linked-list problems. JavaScript `number` values are
used for numeric solutions, so integer results are subject to JavaScript's
safe-integer precision limit.
