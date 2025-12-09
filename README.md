
# 🎈 Interval DP — Burst Balloons (LeetCode 312)

## 📝 Problem Statement
You are given `n` balloons, each with a value. Bursting balloon `i` earns:
nums[left] * nums[i] * nums[right]
where `left` and `right` are the nearest remaining balloons. Since neighbors change after each burst, order matters.  
**Goal:** maximize total coins by choosing the optimal bursting order.  
Greedy does not work — the optimal strategy is to pick the **last balloon** to burst in each interval.

## ✨ Example
Input:
[3, 1, 5, 8]

Output:
167

One optimal sequence:
- Burst 1 → 3 * 1 * 5 = 15  
- Burst 5 → 3 * 5 * 8 = 120  
- Burst 3 → 1 * 3 * 8 = 24  
- Burst 8 → 1 * 8 * 1 = 8  
Total = 167

## 🧠 Solution Overview
This is an **Interval Dynamic Programming** problem.  
If balloon `k` is the **last** balloon to burst inside interval `(left, right)`, it yields:
nums[left] * nums[k] * nums[right]

All balloons in `(left, k)` and `(k, right)` must be burst beforehand.

Recurrence:
dp[left][right] = max over k in (left, right):
    dp[left][k] + dp[k][right] + nums[left] * nums[k] * nums[right]

Add virtual balloons:
[1] + nums + [1]

This reduces the problem to O(n³).

## 🧩 Algorithm Steps (Top-Down + Memo)
1. Add virtual boundary balloons: arr = [1] + nums + [1]  
2. Define dfs(left, right) = max coins from bursting balloons in that open interval  
3. Base case: if no balloons → return 0  
4. If memoized → return memo[left][right]  
5. Try each k as the last balloon in (left, right)  
6. Take max of:
   dfs(left, k) + dfs(k, right) + arr[left] * arr[k] * arr[right]  
7. Memoize and return  
Time Complexity: O(n³)  
Space Complexity: O(n²)
