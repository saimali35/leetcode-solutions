/\*

- LeetCode Problem: 217. Contains Duplicate
- Difficulty: Easy
- Topic: Arrays, HashSet
-
- PROBLEM:
- Given an integer array nums, return true if any value appears
- at least twice in the array.
-
- Return false if every element is distinct.
-
- Example 1:
- Input: nums = [1, 2, 3, 1]
- Output: true
-
- Example 2:
- Input: nums = [1, 2, 3, 4]
- Output: false
-
-
- APPROACH: HASHSET
-
-
  1. Create a HashSet to store unique elements.
-

  2. Calculate the length of the original array.
-

  3. Traverse the array using a for loop.
-

  4. Add every element to the HashSet.
-

  5. Calculate the size of the HashSet.
-

  6. Compare the original array length with the HashSet size.
-
- If both sizes are equal:
-
  ```
  No duplicate elements exist, return false.
  ```
-
- If both sizes are different:
-
  ```
  Duplicate elements exist, return true.
  ```
-
-
- DRY RUN:
-
- Input: nums = [1, 2, 3, 1]
-
- Original array length (i) = 4
-
- HashSet operations:
-
- set.add(1) -> [1]
- set.add(2) -> [1, 2]
- set.add(3) -> [1, 2, 3]
- set.add(1) -> [1, 2, 3]
-
- Notice that HashSet does not store duplicate values.
-
- HashSet size (j) = 3
-
- Compare:
- i = 4
- j = 3
-
- Since i != j, return true.
-
-
- COMPLEXITY ANALYSIS:
-
- Time Complexity: O(n)
-
  - We traverse the array once.
-
  - HashSet insertion takes O(1) average time.
-
- Space Complexity: O(n)
-
  - In the worst case, HashSet stores all n elements.
-
-
- KEY LEARNING:
-
- HashSet stores only unique elements.
- Adding an existing element does not increase its size.
-
- Therefore:
- Array length == HashSet size -> No duplicates.
- Array length != HashSet size -> Duplicates exist.
- Another approach
- import java.util.HashSet;

  class Solution {
  public boolean containsDuplicate(int[] nums) {
  ```
      HashSet<Integer> set = new HashSet<>();

      for (int num : nums) {
          if (!set.add(num)) {
              return true;
          }
      }

      return false;
  }
  ```
  }

  
  \*/

import java.util.HashSet;

class Solution {
public boolean containsDuplicate(int[] nums) {

```
    HashSet<Integer> set = new HashSet<>();

    int i = nums.length;

    for (int k = 0; k < i; k++) {
        set.add(nums[k]);
    }

    int j = set.size();

    if (i == j) {
        return false;
    } else {
        return true;
    }
}
```

}
