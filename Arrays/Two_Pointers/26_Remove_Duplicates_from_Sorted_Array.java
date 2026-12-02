```java
// LeetCode 26: Remove Duplicates from Sorted Array
// Difficulty: Easy
// Topics: Array, Two Pointers
// Approach: Read Pointer + Write Pointer

// Approach:
// 1. Since the array is sorted, duplicate elements are together.
// 2. Keep the first element as it is.
// 3. Use i to traverse the array.
// 4. Use j to track the next available position.
// 5. If the current element is different from the previous
//    unique element, place it at nums[j].
// 6. Return j as the number of unique elements.

// Hints:
// - The array is already sorted.
// - You don't need an extra array.
// - Compare the current element with nums[j-1].
// - Modify the original array using two pointers.

// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int j = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] != nums[j - 1]) {
                nums[j] = nums[i];
                j++;
            }
        }

        return j;
    }
}
```