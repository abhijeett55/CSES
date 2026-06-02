// CSES Problem Set
//                 Grid Paths I
        
// Task
// Submit
// Results
// Statistics
// Tests

    
    









// addEventListener("DOMContentLoaded", function (e) {
//     const mathElements = document.getElementsByClassName("math");
//     const macros = {};
//     for (let element of mathElements) {
//         katex.render(element.textContent, element, {
//             displayMode: element.classList.contains("math-display"),
//             throwOnError: false,
//             globalGroup: true,
//             macros,
//         });
//     }
// });


// .katex .base:last-child {
//     display: inline;
// }


// Time limit: 1.00 s
// Memory limit: 512 MB

// Consider an n \times n grid whose squares may have traps. It is not allowed to move to a square with a trap.
// Your task is to calculate the number of paths from the upper-left square to the lower-right square. You can only move right or down.
// Input
// The first input line has an integer n: the size of the grid.
// After this, there are n lines that describe the grid. Each line has n characters: . denotes an empty cell, and * denotes a trap.
// Output
// Print the number of paths modulo 10^9+7.
// Constraints

// 1 \le n \le 1000

// Example
// Input:
// 4
// ....
// .*..
// ...*
// *...

// Output:
// 3




// import java.util.*;


// public class GridI {
//   static int n;
//   static final int MOD = 1_000_000_007;
//   static char[][] grid;
//   static int[][] memo;
//   static Scanner sc = new Scanner(System.in);
//   public static int solve(int i, int j) {
//     if(i >= n || j >= n || grid[i][j] == '*') return 0;
//     if(i == n-1 && j == n-1) return 1;
//     if(memo[i][j] != -1) return memo[i][j];
    
//     int ways = (solve(i+1, j) + solve(i, j+1) ) % MOD;
//     memo[i][j] = ways;
//     return ways;
//   }
  
//   public static void main(String[] args) {
//     n = sc.nextInt();
//     grid = new char[n][n];
//     for(int row = 0; row < n; row++) {
//       grid[row] = sc.next().toCharArray();
//     }
    
//     memo = new int[n][n];
//     for(int[] row: memo) {
//       Arrays.fill(row, -1);
//     }
//     System.out.println(solve(0, 0));
//   }
// }



import java.util.*;


public class GridI {
  
  static final int MOD = 1_000_000_007;
  static Scanner sc = new Scanner(System.in);
  
  
  public static void main(String[] args) {
    int n = sc.nextInt();
    char[][] grid = new char[n][n];
    for(int row = 0; row < n; row++) {
      grid[row] = sc.next().toCharArray();
    }

    if(grid[0][0] == '*' || grid[n-1][n-1] == '*') {
      System.out.println(0);
      return;
    }
    
    int[][] dp = new int[n][n];
    dp[0][0] = 1;
    
    for(int i = 0; i < n; i++) {
      for(int j = 0; j < n; j++) {
        if(grid[i][j] == '*') continue;
        if(i > 0) dp[i][j] = (dp[i][j] + dp[i-1][j]) % MOD;
        if(j > 0) dp[i][j] = (dp[i][j] + dp[i][j-1]) % MOD;
        
      }
    }
    
    System.out.println(dp[n-1][n-1]);
    
  }
}