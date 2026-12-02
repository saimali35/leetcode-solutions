```java
// LeetCode 80: Remove Duplicates from Sorted Array II
// Difficulty: Medium
// Topics: Array, Two Pointers
// Approach: Read Pointer + Write Pointer

// Approach:
// 1. The first two elements are automatically accepted.
// 2. Start traversing from index 2.
// 3. Compare the current element with nums[j-2].
// 4. If they are different, place the current element
//    at the next available position.
// 5. Increment j only when an element is accepted.
// 6. Return j as the number of valid elements.

// Hints:
// - The array is sorted.
// - Each element can appear at most twice.
// - Think about why comparing with nums[j-2] works.
// - The first two elements are already accepted.
// - Use the same in-place two-pointer technique.

// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int j = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] != nums[j - 2]) {
                nums[j] = nums[i];
                j++;
            }
        }

        return j;
    }
}
```