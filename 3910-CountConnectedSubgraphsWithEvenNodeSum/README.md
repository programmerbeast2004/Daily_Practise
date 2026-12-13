# 3910. Count Connected Subgraphs with Even Node Sum

**Difficulty:** Hard  
[View on LeetCode](https://leetcode.com/problems/count-connected-subgraphs-with-even-node-sum/)

---

You are given an undirected graph with `n` nodes labeled from 0 to `n - 1`. Node `i` has a **value** of `nums[i]`, which is either 0 or 1. The edges of the graph are given by a 2D array `edges` where `edges[i] = [u_i, v_i]` represents an edge between node `u_i` and node `v_i`.

For a **non-empty subset** `s` of nodes in the graph, we consider the **induced subgraph** of `s` generated as follows:

- We keep only the nodes in `s`.
- We keep only the edges whose two endpoints are both in `s`.

Return an integer representing the number of **non-empty** subsets `s` of nodes in the graph such that:

- The **induced subgraph** of `s` is **connected**.
- The **sum** of node **values** in `s` is **even**.

**Example 1:**

**Input:** nums = [1,0,1], edges = [[0,1],[1,2]]

**Output:** 2

**Explanation:**

<table style="border: 1px solid black;">
	<thead>
		<tr>
			<th style="border: 1px solid black;"><code>s</code></th>
			<th style="border: 1px solid black;">connected?</th>
			<th style="border: 1px solid black;">sum of node values</th>
			<th style="border: 1px solid black;">counted?</th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td style="border: 1px solid black;"><code>[0]</code></td>
			<td style="border: 1px solid black;">Yes</td>
			<td style="border: 1px solid black;">1</td>
			<td style="border: 1px solid black;">No</td>
		</tr>
		<tr>
			<td style="border: 1px solid black;"><code>[1]</code></td>
			<td style="border: 1px solid black;">Yes</td>
			<td style="border: 1px solid black;">0</td>
			<td style="border: 1px solid black;">Yes</td>
		</tr>
		<tr>
			<td style="border: 1px solid black;"><code>[2]</code></td>
			<td style="border: 1px solid black;">Yes</td>
			<td style="border: 1px solid black;">1</td>
			<td style="border: 1px solid black;">No</td>
		</tr>
		<tr>
			<td style="border: 1px solid black;"><code>[0,1]</code></td>
			<td style="border: 1px solid black;">Yes</td>
			<td style="border: 1px solid black;">1</td>
			<td style="border: 1px solid black;">No</td>
		</tr>
		<tr>
			<td style="border: 1px solid black;"><code>[0,2]</code></td>
			<td style="border: 1px solid black;">No, node 0 and node 2 are disconnected.</td>
			<td style="border: 1px solid black;">2</td>
			<td style="border: 1px solid black;">No</td>
		</tr>
		<tr>
			<td style="border: 1px solid black;"><code>[1,2]</code></td>
			<td style="border: 1px solid black;">Yes</td>
			<td style="border: 1px solid black;">1</td>
			<td style="border: 1px solid black;">No</td>
		</tr>
		<tr>
			<td style="border: 1px solid black;"><code>[0,1,2]</code></td>
			<td style="border: 1px solid black;">Yes</td>
			<td style="border: 1px solid black;">2</td>
			<td style="border: 1px solid black;">Yes</td>
		</tr>
	</tbody>
</table>

**Example 2:**

**Input:** nums = [1], edges = []

**Output:** 0

**Explanation:**

<table style="border: 1px solid black;">
	<thead>
		<tr>
			<th style="border: 1px solid black;"><code>s</code></th>
			<th style="border: 1px solid black;">connected?</th>
			<th style="border: 1px solid black;">sum of node values</th>
			<th style="border: 1px solid black;">counted?</th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td style="border: 1px solid black;"><code>[0]</code></td>
			<td style="border: 1px solid black;">Yes</td>
			<td style="border: 1px solid black;">1</td>
			<td style="border: 1px solid black;">No</td>
		</tr>
	</tbody>
</table>

**Constraints:**

- `1 <= n == nums.length <= 13`
- `nums[i]` is 0 or 1.
- `0 <= edges.length <= n * (n - 1) / 2`
- `edges[i] = [u_i, v_i]`
- `0 <= u_i < v_i < n`
- All edges are **distinct**.
