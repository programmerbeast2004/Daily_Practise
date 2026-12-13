# 4121. Minimum Cost to Make All Array Elements Equal

**Difficulty:** Medium  
[View on LeetCode](https://leetcode.com/problems/minimum-cost-to-make-all-array-elements-equal/)

---

You are given an integer array `nums` of length `n`.

You may perform **any** of the following operations **any** number of times, in **any** order.

- **Prefix operation**: Choose an index `i` such that `0 < i < n - 1`, and set **all** elements from index 0 to `i - 1` to `nums[i]`. The cost of this operation is `i * nums[i]`.
- **Suffix operation**: Choose an index `i` such that `0 < i < n - 1`, and set **all** elements from index `i + 1` to `n - 1` to `nums[i]`. The cost of this operation is `(n - i - 1) * nums[i]`.

The cost is based on the **current** value of `nums[i]` and includes every element in the chosen prefix or suffix, even if it already equals `nums[i]`.

Return the **minimum total cost** required to make **all** elements of `nums` equal.

**Example 1:**

**Input:** nums = [1,2,3]

**Output:** 4

**Explanation:**

One sequence of operations that achieves the minimum cost is as follows:

<table style="border: 1px solid black; text-align: center;">
	<thead style="text-align: center;">
		<tr>
			<th style="border: 1px solid black;">nums</th>
			<th style="border: 1px solid black;">Operation</th>
			<th style="border: 1px solid black;">i</th>
			<th style="border: 1px solid black;">Modified nums</th>
			<th style="border: 1px solid black;">Cost</th>
		</tr>
	</thead>
	<tbody style="text-align: center;">
		<tr>
			<td style="border: 1px solid black;">[1, 2, 3]</td>
			<td style="border: 1px solid black;">Suffix</td>
			<td style="border: 1px solid black;">1</td>
			<td style="border: 1px solid black;">[1, 2, 2]</td>
			<td style="border: 1px solid black;">(3 - 1 - 1) * 2 = 2</td>
		</tr>
		<tr>
			<td style="border: 1px solid black;">[1, 2, 2]</td>
			<td style="border: 1px solid black;">Prefix</td>
			<td style="border: 1px solid black;">1</td>
			<td style="border: 1px solid black;">[2, 2, 2]</td>
			<td style="border: 1px solid black;">1 * 2 = 2</td>
		</tr>
	</tbody>
</table>

Hence, the total cost is `2 + 2 = 4`.

**Example 2:**

**Input:** nums = [3,3,3,6,3,3]

**Output:** 9

**Explanation:**

One sequence of operations that achieves the minimum cost is as follows:

<table style="border: 1px solid black; text-align: center;">
	<thead style="text-align: center;">
		<tr>
			<th style="border: 1px solid black;">nums</th>
			<th style="border: 1px solid black;">Operation</th>
			<th style="border: 1px solid black;">i</th>
			<th style="border: 1px solid black;">Modified nums</th>
			<th style="border: 1px solid black;">Cost</th>
		</tr>
	</thead>
	<tbody style="text-align: center;">
		<tr>
			<td style="border: 1px solid black;">[3, 3, 3, 6, 3, 3]</td>
			<td style="border: 1px solid black;">Suffix</td>
			<td style="border: 1px solid black;">2</td>
			<td style="border: 1px solid black;">[3, 3, 3, 3, 3, 3]</td>
			<td style="border: 1px solid black;">(6 - 2 - 1) * 3 = 9</td>
		</tr>
	</tbody>
</table>

Hence, the total cost is 9.

**Example 3:**

**Input:** nums = [3,4,4,5,4,4,3]

**Output:** 20

**Explanation:**

One sequence of operations that achieves the minimum cost is as follows:

<table style="border: 1px solid black; text-align: center;">
	<thead style="text-align: center;">
		<tr>
			<th style="border: 1px solid black;">nums</th>
			<th style="border: 1px solid black;">Operation</th>
			<th style="border: 1px solid black;">i</th>
			<th style="border: 1px solid black;">Modified nums</th>
			<th style="border: 1px solid black;">Cost</th>
		</tr>
	</thead>
	<tbody style="text-align: center;">
		<tr>
			<td style="border: 1px solid black;">[3, 4, 4, 5, 4, 4, 3]</td>
			<td style="border: 1px solid black;">Prefix</td>
			<td style="border: 1px solid black;">4</td>
			<td style="border: 1px solid black;">[4, 4, 4, 4, 4, 4, 3]</td>
			<td style="border: 1px solid black;">4 * 4 = 16</td>
		</tr>
		<tr>
			<td style="border: 1px solid black;">[4, 4, 4, 4, 4, 4, 3]</td>
			<td style="border: 1px solid black;">Suffix</td>
			<td style="border: 1px solid black;">5</td>
			<td style="border: 1px solid black;">[4, 4, 4, 4, 4, 4, 4]</td>
			<td style="border: 1px solid black;">(7 - 5 - 1) * 4 = 4</td>
		</tr>
	</tbody>
</table>

Hence, the total cost is `16 + 4 = 20`.

**Constraints:**

- `3 <= n == nums.length <= 10^5`
- `1 <= nums[i] <= 10^9`
