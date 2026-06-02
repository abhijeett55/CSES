// Longest Common Subsequence
// Task Submit Results Statistics Tests
// Time limit: 1.00 s Memory limit: 512 MB


// Given two arrays of integers, find their longest common subsequence.
// A subsequence is a sequence of array elements from left to right that can contain gaps. A common subsequence is a subsequence that appears in both arrays.
// Input
// The first line has two integers n and m: the sizes of the arrays.
// The second line has n integers a_1,a_2,\dots,a_n: the contents of the first array.
// The third line has m integers b_1,b_2,\dots,b_m: the contents of the second array.
// Output
// First print the length of the longest common subsequence.
// After that, print an example of such a sequence. If there are several solutions, you can print any of them.
// Constraints

// 1 \le n,m \le 1000
// 1 \le a_i, b_i \le 10^9

// Example
// Input:
// 8 6
// 3 1 3 2 7 4 8 2
// 6 5 1 2 3 4

// Output:
// 3
// 1 2 4


import java.util.*;

public class LongestCommonSubsequence {
  
  static Scanner sc = new Scanner(System.in);
  
  
  public static void main(String[] args) {
    int n = sc.nextInt();
    int m = sc.nextInt();
    
    int[] a = new int[n];
    int[] b = new int[m];
    for(int i = 0; i < n; i++) {
      a[i] = sc.nextInt();
    }
    for(int i = 0; i < m; i++) {
      b[i] = sc.nextInt();
    }
    
    int[][] dp = new int[n+1][m+1];
    ArrayList<Integer> ans = new ArrayList<>();
    
    for(int i = 1; i <= n; i++) {
      for(int j =1; j <= m; j++) {
        if(a[i-1] == b[j-1]) {
          
          dp[i][j] = 1 + dp[i-1][j-1];
          
        } else {
          dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]); 
        }
      }
    }
    
    int i = n, j = m;
    while(i > 0 && j > 0) {
      if(a[i-1] == b[j-1]) {
        ans.add(b[j-1]);
        i--;
        j--;
      } else if(dp[i-1][j] > dp[i][j-1]) {
        i--;
      } else {
        j--;
      }
    }
    
    System.out.println(ans.size());
    for(int x = ans.size()-1; x >= 0; x--) {
      if(x == 0 ) System.out.print(ans.get(x));
      else System.out.print(ans.get(x)+" ");
    }
    
  }
}