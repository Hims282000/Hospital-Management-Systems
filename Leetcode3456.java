public class Leetcode3456 {
    public long maxProduct(int nums[]) {
        int max = Integer.MIN_VALUE;
        for (int num : nums) {
            max = Math.max(max, num);
        }

        int maxBit = Integer.toBinaryString(max).length();
        int maxMark = (1 << maxBit) - 1;

        int dp[] = new int[maxMark + 1];
        for (int num : nums) {
            dp[num] = num;
        }

        for (int bit = 0; bit < maxBit; bit++) {
            for (int mark = 0; mark <= maxMark; mark++) {
                if ((mark & (1 << bit)) != 0) {
                    dp[mark] = Math.max(dp[mark], dp[mark ^ (1 << bit)]);
                }
            }
        }

        long ans = 0;
        for (int num : nums) {
            ans = Math.max(ans, (long) num * dp[num ^ maxMark]);
        }

        return ans;
    }

    // 👇 Entry point
    public static void main(String[] args) {
        Leetcode3456 sol = new Leetcode3456();
        int nums[] = {3, 6, 9, 12};  // example input
        long result = sol.maxProduct(nums);
        System.out.println("Max Product = " + result);
    }
}
