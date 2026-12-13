# 3703. Remove K-Balanced Substrings

**Difficulty:** Medium  
[View on LeetCode](https://leetcode.com/problems/remove-k-balanced-substrings/)

---

You are given a string `s` consisting of `'('` and `')'`, and an integer `k`.

A **string** is **k-balanced** if it is **exactly** `k` **consecutive** `'('` followed by `k` **consecutive** `')'`, i.e., `'(' * k + ')' * k`.

For example, if `k = 3`, k-balanced is `"((()))"`.

You must **repeatedly** remove all **non-overlapping k-balanced substrings** from `s`, and then join the remaining parts. Continue this process until no k-balanced **substring** exists.

Return the final string after all possible removals.

​​​​​​​**Example 1:**

**Input:** s = "(())", k = 1

**Output:** ""

**Explanation:**

k-balanced substring is `"()"`

<table style="border: 1px solid black;">
	<thead>
		<tr>
			<th style="border: 1px solid black;">Step</th>
			<th style="border: 1px solid black;">Current <code>s</code></th>
			<th style="border: 1px solid black;"><code>k-balanced</code></th>
			<th style="border: 1px solid black;">Result <code>s</code></th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td style="border: 1px solid black;">1</td>
			<td style="border: 1px solid black;"><code>(())</code></td>
			<td style="border: 1px solid black;"><code>(<s><strong>()</strong></s>)</code></td>
			<td style="border: 1px solid black;"><code>()</code></td>
		</tr>
		<tr>
			<td style="border: 1px solid black;">2</td>
			<td style="border: 1px solid black;"><code>()</code></td>
			<td style="border: 1px solid black;"><s><strong><code>()</code></strong></s></td>
			<td style="border: 1px solid black;">Empty</td>
		</tr>
	</tbody>
</table>

Thus, the final string is `""`.

**Example 2:**

**Input:** s = "(()(", k = 1

**Output:** "(("

**Explanation:**

k-balanced substring is `"()"`

<table style="border: 1px solid black;">
	<thead>
		<tr>
			<th style="border: 1px solid black;">Step</th>
			<th style="border: 1px solid black;">Current <code>s</code></th>
			<th style="border: 1px solid black;"><code>k-balanced</code></th>
			<th style="border: 1px solid black;">Result <code>s</code></th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td style="border: 1px solid black;">1</td>
			<td style="border: 1px solid black;"><code>(()(</code></td>
			<td style="border: 1px solid black;"><code>(<s><strong>()</strong></s>(</code></td>
			<td style="border: 1px solid black;"><code>((</code></td>
		</tr>
		<tr>
			<td style="border: 1px solid black;">2</td>
			<td style="border: 1px solid black;"><code>((</code></td>
			<td style="border: 1px solid black;">-</td>
			<td style="border: 1px solid black;"><code>((</code></td>
		</tr>
	</tbody>
</table>

Thus, the final string is `"(("`.

**Example 3:**

**Input:** s = "((()))()()()", k = 3

**Output:** "()()()"

**Explanation:**

k-balanced substring is `"((()))"`

<table style="border: 1px solid black;">
	<thead>
		<tr>
			<th style="border: 1px solid black;">Step</th>
			<th style="border: 1px solid black;">Current <code>s</code></th>
			<th style="border: 1px solid black;"><code>k-balanced</code></th>
			<th style="border: 1px solid black;">Result <code>s</code></th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td style="border: 1px solid black;">1</td>
			<td style="border: 1px solid black;"><code>((()))()()()</code></td>
			<td style="border: 1px solid black;"><code><s><strong>((()))</strong></s>()()()</code></td>
			<td style="border: 1px solid black;"><code>()()()</code></td>
		</tr>
		<tr>
			<td style="border: 1px solid black;">2</td>
			<td style="border: 1px solid black;"><code>()()()</code></td>
			<td style="border: 1px solid black;">-</td>
			<td style="border: 1px solid black;"><code>()()()</code></td>
		</tr>
	</tbody>
</table>

Thus, the final string is `"()()()"`.

**Constraints:**

- `2 <= s.length <= 10^5`
- `s` consists only of `'('` and `')'`.
- `1 <= k <= s.length / 2`
