class Solution:
    def maxProduct(self, nums: List[int]) -> int:
        n = len(nums)
        max_abs1 = max_abs2 = 0
        max1 = max2 = max3 = float('-inf')
        min1 = min2 = float('inf')

        for x in nums:
            abs_x = abs(x)

            # Two largest absolute values
            if abs_x >= max_abs1:
                max_abs2 = max_abs1
                max_abs1 = abs_x
            elif abs_x > max_abs2:
                max_abs2 = abs_x

            # Three largest values
            if x >= max1:
                max3 = max2
                max2 = max1
                max1 = x
            elif x >= max2:
                max3 = max2
                max2 = x
            elif x > max3:
                max3 = x

            # Two smallest values
            if x <= min1:
                min2 = min1
                min1 = x
            elif x < min2:
                min2 = x

        # Replace one of the selected elements
        ans = 100000 * max_abs1 * max_abs2

        # If n >= 4, we can replace an element outside the selected three
        if n >= 4:
            product1 = max1 * max2 * max3
            product2 = max1 * min1 * min2
            ans = max(ans, product1, product2)

        return int(ans)
