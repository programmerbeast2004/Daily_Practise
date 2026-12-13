# Last updated: 12/13/2026, 9:03:25 AM
from collections import defaultdict
from typing import List


class Solution:

  def maxSelectedElements(self, nums: List[int]) -> int:
    nums.sort()
    dp = defaultdict(int)

    for num in nums:
      # Option 1: Increase num by 1 (extends sequence ending at num)
      dp[num + 1] = dp[num] + 1
      # Option 2: Keep num as is (extends sequence ending at num - 1)
      dp[num] = dp[num - 1] + 1

    return max(dp.values())
