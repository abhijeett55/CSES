// Edit Distance
        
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

// The edit distance between two strings is the minimum number of operations required to transform one string into the other.
// The allowed operations are:

// Add one character to the string.
// Remove one character from the string.
// Replace one character in the string.

// For example, the edit distance between LOVE and MOVIE is 2, because you can first replace L with M, and then add I.
// Your task is to calculate the edit distance between two strings.
// Input
// The first input line has a string that contains n characters between A–Z.
// The second input line has a string that contains m characters between A–Z.
// Output
// Print one integer: the edit distance between the strings.
// Constraints

// 1 \le n,m \le 5000

// Example
// Input:
// LOVE
// MOVIE

// Output:
// 2



import java.util.*;

public class EditDistance {
  static Scanner sc = new Scanner(System.in);
  
  // public static int solve(String s1, String s2,int n, int m) {
  //   if(n == 0) return m;
  //   if(m == 0) return n;
    
  //   if(s1.charAt(n-1) == s2.charAt(m-1)) {
  //     return solve(s1, s2, n-1, m-1);
  //   }
    
  //   int insert = solve(s1, s2, n, m-1);
  //   int update = solve(s1, s2, n-1, m-1);
  //   int delete = solve(s1, s2, n-1, m);
    
  //   return 1 + Math.min(insert, Math.min(update, delete));
    
  // }
  
  public static void main(String[] args) {
    String s1 = sc.nextLine();
    String s2 = sc.nextLine();
    int n = s1.length();
    int m = s2.length();
    
    // System.out.print(solve(s1, s2, s1.length(), s2.length()));
  
    int[][] dp = new int[n+1][m+1];
    for(int i = 0; i <= n; i++) dp[i][0] = i;
    for(int i = 0; i <= m; i++) dp[0][i] = i;
    
    for(int i = 1; i <= n; i++) {
      for(int j = 1; j <= m; j++) {
        if(s1.charAt(i-1) == s2.charAt(j-1)) {
          dp[i][j] = dp[i-1][j-1];
        } else {
          dp[i][j] = 1 + Math.min(dp[i][j-1], Math.min(dp[i-1][j], dp[i-1][j-1]));
        }
      }
    }
    
    System.out.println(dp[n][m]);
    
  }
}