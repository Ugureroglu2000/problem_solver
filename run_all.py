"""
Main Runner Script
Execute all problem-solving solutions and observe results.
"""

import os
import runpy
import sys

# Add solutions directory to path
solutions_dir = os.path.join(os.path.dirname(__file__), 'solutions')
sys.path.insert(0, solutions_dir)


def run_module(module_name, description):
    """
    Run a solution module and display results.

    Args:
        module_name (str): Name of the module to run
        description (str): Description of what the module does
    """
    print(f"\n\n{'#' * 60}")
    print(f"# Running: {description}")
    print(f"{'#' * 60}\n")

    runpy.run_module(module_name, run_name="__main__")


def main():
    """Main entry point - run all solutions."""
    print("\n")
    print("█" * 60)
    print("█  PYTHON PROBLEM SOLVING - ALL SOLUTIONS")
    print("█" * 60)

    solution_weeks = [
        ("Week 1: Fundamentals", [
            ("reverse_string", "Reverse a String"),
            ("palindrome", "Palindrome"),
            ("anagram", "Anagram"),
            ("fizzbuzz", "FizzBuzz"),
            ("factorial", "Factorial"),
            ("fibonacci", "Fibonacci"),
            ("prime_numbers", "Prime Number"),
            ("missing_number", "Missing Number"),
            ("duplicates", "Duplicates"),
            ("second_largest", "Second Largest Element"),
        ]),
        ("Week 2: Arrays & Hash Maps", [
            ("two_sum", "Two Sum"),
            ("merge_sorted_arrays", "Merge Sorted Arrays"),
            ("move_zeros", "Move Zeros"),
            ("group_anagrams", "Group Anagrams"),
            ("word_frequencies", "Word Frequencies"),
            ("majority_element", "Majority Element"),
        ]),
        ("Week 3: Searching & Linked Lists", [
            ("binary_search", "Binary Search"),
            ("reverse_linked_list", "Reverse Linked List"),
            ("find_middle_node", "Find Middle Node"),
            ("detect_cycle", "Detect Cycle"),
            ("merge_linked_lists", "Merge Linked Lists"),
        ]),
        ("Week 4: Interview Favorites", [
            ("maximum_sum_subarray", "Maximum Sum Subarray"),
            (
                "longest_substring_without_repeating",
                "Longest Substring Without Repeating Characters",
            ),
            ("climbing_stairs", "Climbing Stairs"),
            ("minimum_window_substring", "Minimum Window Substring"),
        ]),
        ("Week 5+: Senior-Level Questions", [
            ("house_robber", "House Robber"),
            ("coin_change", "Coin Change"),
            (
                "longest_increasing_subsequence",
                "Longest Increasing Subsequence",
            ),
        ]),
    ]

    for week_name, solutions in solution_weeks:
        print(f"\n{'=' * 60}\n{week_name}\n{'=' * 60}")
        for module_name, description in solutions:
            run_module(module_name, description)

    print("\n\n")
    print("█" * 60)
    print("█  ALL SOLUTIONS COMPLETED!")
    print("█" * 60)
    print("\n")


if __name__ == "__main__":
    main()
