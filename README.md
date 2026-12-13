## Data Structure Series

### 1.Remove Duplicates from Sorted List(83)
- My Approach: Start from the first node. Check whether the current node's value is equal to the next node's value. If both are equal, skip the next node by changing current.next. Otherwise, move the current pointer to the next node. Repeat until the current node or its next node becomes null.
- Time Complexity: O(n)
- Space Complexity: O(1)
