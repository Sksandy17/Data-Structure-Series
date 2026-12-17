# Data Structure Series

## Linear(Dynamic) - Linked Lists

### 1.Remove Duplicates from Sorted List(83)
- My Approach: Start from the first node. Check whether the current node's value is equal to the next node's value. If both are equal, skip the next node by changing current.next. Otherwise, move the current pointer to the next node. Repeat until the current node or its next node becomes null.
- Time Complexity: O(n)
- Space Complexity: O(1)

### 2.Intersection of Two Linked Lists(160)
- My Approach: Take two pointers starting from both list heads. Move them one step at a time and switch their starting heads whenever they reach null. When both pointers meet, return that node; if there is no intersection, return null.
- Time Complexity: O(m + n)
- Space Complexity: O(1)

### 3.Delete Node in a Linked List(237)
- My Approach: First, copy the next node's value into the current node using node.val = node.next.val. Then, update the current node's next pointer to node.next.next to skip the next node and delete it from the linked list.
- Time Complexity: O(1)
- Space Complexity: O(1)

### 4.Middle of the Linked List(876)
- My Approach: Initialize two pointers, slow and fast, at the head. Move slow by one step and fast by two steps until fast reaches the end. Finally, return slow, which points to the middle node.
- Time Complexity: O(n)
- Space Complexity: O(1)

### 5.Linked List Cycle(141)
- My Approach: Use two pointers, slow and fast, starting from the head. Move slow one step and fast two steps at a time. If both pointers meet, a cycle exists; if fast or fast.next becomes null, no cycle exists.
- Time Complexity: O(n)
- Space Comaplexity: O(1)

### 6.Odd Even Linked List(328)
- My Approach: Use two pointers, odd and even, to separate nodes based on their positions. Connect odd-positioned nodes together and even-positioned nodes together while maintaining their original order. Finally, connect the last odd node to the head of the even list and return head.
- Time Complexity: O(n)
- Space Complexity: O(1)

### 7.Merge Two Sorted Lists(21)
- My Approach: Use a dummy node and a temporary pointer to compare the values of both sorted linked lists. Attach the smaller node to the merged list and move its pointer forward; finally, attach the remaining nodes of either list.
- Time Complexity: O(n + m)
- Space Complexity: O(1)

### 8.Reverse Linked List II(92)
- My Approach: Use a dummy node and move the previous pointer to the node just before the left position. Then reverse the sublist between left and right by repeatedly moving the next node to the front of the sublist.
- Time Complexity: O(n)
- Space Complexity: O(1)


## Linear(Dynamic) - Stack

### 1.Validate Stack Sequences(946)
- My Approach: Push each element from the pushed[] array into the stack and check whether the top element matches the current popped[] element. If it matches, pop it and continue; finally, if all elements are popped successfully, return true, otherwise return false.
- Time Complexity: O(n)
- Space Complexity: O(n)

### 2.Valid Parenthesis String(678)
- My Approach: We use low to track the minimum possible opening brackets. We use high to track the maximum possible opening brackets. For *, we consider all possible choices instead of deciding immediately.
- Time Complexity: O(n)
- Space Complexity: O(1)

### 3.Clear Digits(3174)
- My Approach : Use Stack Simulation with a character array. Push letters into the stack and decrement top whenever a digit appears to remove the previous character.
- Time Complexity:O(n)
- Space Complexity: O(n)
