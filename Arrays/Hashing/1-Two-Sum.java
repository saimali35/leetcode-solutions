/*
 * LeetCode Problem: 1. Two Sum
 * Difficulty: Easy
 * Topic: Arrays, HashMap
 *
 * Problem:
 * Given an array of integers nums and an integer target,
 * return the indices of the two numbers whose sum equals target.
 *
 * Each input has exactly one solution.
 * You cannot use the same element twice.
 *
 * Example:
 * Input: nums = [2, 7, 11, 15], target = 9
 * Output: [0, 1]
 *
 *
 * APPROACH: HASHMAP
 *
 * 1. Create a HashMap to store array elements and their indices.
 * 2. Traverse the array using a for loop.
 * 3. Calculate the complement:
 *      complement = target - nums[i]
 * 4. Check whether the complement already exists in the HashMap.
 * 5. If it exists, return the index of the complement and
 *    the current index.
 * 6. Otherwise, store the current element and its index.
 *
 *
 * DRY RUN:
 *
 * nums = [2, 7, 11, 15]
 * target = 9
 *
 * Iteration 1:
 * i = 0, nums[i] = 2
 * complement = 9 - 2 = 7
 * 7 is not present in the HashMap.
 * Store: (2, 0)
 *
 * Iteration 2:
 * i = 1, nums[i] = 7
 * complement = 9 - 7 = 2
 * 2 is present in the HashMap.
 * Return [0, 1].
 *
 *
 * COMPLEXITY ANALYSIS:
 *
 * Time Complexity: O(n)
 * - We traverse the array only once.
 * - HashMap lookup and insertion take O(1) average time.
 *
 * Space Complexity: O(n)
 * - In the worst case, the HashMap stores n elements.
 *
 *
 * KEY LEARNING:
 *
 * Instead of checking every possible pair using nested loops,
 * use a HashMap to find the required complement efficiently.
 *
 * HashMap stores:
 * Key   -> Array element
 * Value -> Index of that element
 */

import java.util.HashMap;

class Solution {
    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[] {map.get(complement), i};
            }

            map.put(nums[i], i);
        }

        return new int[] {};
    }
}