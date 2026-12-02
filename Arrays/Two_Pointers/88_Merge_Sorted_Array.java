```java
// LeetCode 88: Merge Sorted Array
// Difficulty: Easy
// Topics: Array, Two Pointers, Sorting
// Approach: Three Pointers (Starting from the End)

// Approach:
// 1. Use i to point to the last valid element of nums1.
// 2. Use j to point to the last element of nums2.
// 3. Use k to point to the last available position in nums1.
// 4. Compare nums1[i] and nums2[j].
// 5. Place the larger element at nums1[k].
// 6. Move the corresponding pointer backwards.
// 7. If nums2 still has elements, copy them into nums1.

// Hints:
// - Both input arrays are already sorted.
// - nums1 has enough extra space to store nums2.
// - Start merging from the end to avoid overwriting elements.
// - Use three pointers instead of creating another array.
// - Don't forget to handle the remaining elements of nums2.

// Time Complexity: O(m+n)
// Space Complexity: O(1)

class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int j = n - 1;
        int k = m + n - 1;
        int i = m - 1;

        while (i >= 0 && j >= 0) {
            if (nums1[i] <= nums2[j]) {
                nums1[k] = nums2[j];
                j--;
            } else {
                nums1[k] = nums1[i];
                i--;
            }
            k--;
        }

        while (j >= 0) {
            nums1[k] = nums2[j];
            j--;
            k--;
        }
    }
}
```