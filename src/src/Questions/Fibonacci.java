package Questions;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Scanner;

public class Fibonacci {
    public static long fibonacci(int n, long[] dp){
        if(n == 0) return 0;
        if(n == 1) return 1;
        if(dp[n] != -1) return dp[n];
        return dp[n] = fibonacci(n - 1, dp) + fibonacci(n - 2, dp);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        long[] dp = new long[n + 1];

        Arrays.fill(dp, -1);
        
        System.out.println(LocalDateTime.now());
        System.out.println(fibonacci(n, dp));
        System.out.println(LocalDateTime.now());


    }
}
