class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int len = nums.length;
        long[] preNums = new long[len + 1];
        long[] preCost = new long[len + 1];
        for (int idx = 0; idx < len; idx++) {
            preNums[idx + 1] = preNums[idx] + nums[idx];
            preCost[idx + 1] = preCost[idx] + cost[idx];
        }

        long[] memo = new long[len + 1];
        int[] dq = new int[len + 1];
        int front = 0, back = 0;
        dq[back++] = 0;

        for (int curr = 1; curr <= len; curr++) {
            long querySlope = preNums[curr] + k;
            while (back - front >= 2) {
                int p1 = dq[front], p2 = dq[front + 1];
                if (memo[p2] - memo[p1] <= querySlope * (preCost[p2] - preCost[p1])) {
                    front++;
                } else {
                    break;
                }
            }

            int bestPrev = dq[front];
            memo[curr] = memo[bestPrev] + preNums[curr] * (preCost[curr] - preCost[bestPrev]) 
                         + (long) k * (preCost[len] - preCost[bestPrev]);

            while (back - front >= 2) {
                int p1 = dq[back - 2], p2 = dq[back - 1];
                if ((memo[p2] - memo[p1]) * (preCost[curr] - preCost[p2]) 
                    >= (memo[curr] - memo[p2]) * (preCost[p2] - preCost[p1])) {
                    back--;
                } else {
                    break;
                }
            }
            dq[back++] = curr;
        }
        return memo[len];
    }
}
