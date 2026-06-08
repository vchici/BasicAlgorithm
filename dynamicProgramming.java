public class dynamicProgramming {
    public static void main(String[] args) {
        System.out.println("=== 斐波那契数列 ===");
        System.out.println("第10项: " + Fibonacci.fib(10));
        Fibonacci.printAll(15);
        
        System.out.println("\n=== 爬楼梯问题 ===");
        System.out.println("爬10阶楼梯的方法数: " + ClimbStairs.climb(10));
        ClimbStairs.printAll(15);
        
        System.out.println("\n=== 最大子数组和 ===");
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("数组: " + java.util.Arrays.toString(arr));
        System.out.println("最大子数组和: " + MaxSubArray.maxSubArray(arr));
    }
}

class Fibonacci {
    public static int fib(int n) {
        if (n <= 1) return n;
        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
    }
    
    public static void printAll(int n) {
        System.out.print("前" + n + "项: ");
        for (int i = 0; i <= n; i++) {
            System.out.print(fib(i) + " ");
        }
        System.out.println();
    }
}

class ClimbStairs {
    public static int climb(int n) {
        if (n <= 2) return n;
        int[] dp = new int[n + 1];
        dp[1] = 1;
        dp[2] = 2;
        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
    }
    
    public static void printAll(int n) {
        System.out.print("爬1到" + n + "阶的方法数: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(climb(i) + " ");
        }
        System.out.println();
    }
}

class MaxSubArray {
    public static int maxSubArray(int[] nums) {
        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        int maxSum = dp[0];
        
        for (int i = 1; i < nums.length; i++) {
            dp[i] = Math.max(dp[i-1] + nums[i], nums[i]);
            maxSum = Math.max(maxSum, dp[i]);
        }
        return maxSum;
    }
}