
import java.util.*;

class Solution {
    public int findMaxValueOfEquation(int[][] points, int k) {

        Deque<int[]> dq = new ArrayDeque<>();
        int ans = Integer.MIN_VALUE;

        for (int[] p : points) {

            int x = p[0];
            int y = p[1];

            // Remove points outside the valid window
            while (!dq.isEmpty() && x - dq.peekFirst()[1] > k) {
                dq.pollFirst();
            }

            // Calculate maximum equation value
            if (!dq.isEmpty()) {
                ans = Math.max(ans, dq.peekFirst()[0] + x + y);
            }

            // Maintain decreasing order of (y - x)
            while (!dq.isEmpty() && dq.peekLast()[0] <= y - x) {
                dq.pollLast();
            }

            // Store (y - x, x)
            dq.offerLast(new int[]{y - x, x});
        }

        return ans;
    }
}
