//mathmatical way 
// int totalSteps = m + n - 2; // This is 'n' (e.g., 8)
// int stepsDown = Math.min(m - 1, n - 1); // This is 'r' 
//Calculating nCr to get number of ways 
//using logic 8C3 = 8*7*6/(3*2*1)
//we do it like  6C1 = 6 then 7C2 = 7*6C1 / 2 ; 8C3 = 8*7C2/3 ;

// for (int i = 1; i <= stepsDown; i++) {
//     totalPaths = totalPaths * (totalSteps - stepsDown + i) / i; 
// }

class Solution {
    public int uniquePaths(int m, int n) {
        int[] dp = new int[n];
        Arrays.fill(dp, 1); // Top row is all 1s
        
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                // current cell = value from left + value from above (previously stored)
                dp[j] = dp[j] + dp[j - 1]; 
            }
        }
        return dp[n - 1];
    }
}

// class Solution {
//     public int uniquePaths(int m, int n) {
          
//         //think iteratively we get when i == m-1 || j == n-1 way = 0
//         // but how can we iterate every cell has way = way[i+1][j] + way[i][j+1];
//         int[][] dp = new int[m][n];
//         for(int i = 0 ; i < m ; i++){
//             Arrays.fill(dp[i],-1);
//         }
        
//       for(int i = m-1 ; i >= 0 ; i--) {
//         for(int j = n-1; j >= 0 ; j--) {
//             if(i == m-1 || j == n-1) dp[i][j] = 1;
//             else {
//                 dp[i][j] = dp[i+1][j] + dp[i][j+1];
//             }
//         }
//        }

//        return dp[0][0];

//     }
// }

// // class Solution {
// //     public int path(int i ,int  j , int m , int n , int[][] dp) {
// //         int way = 0;

// //         if(dp[i][j] != -1) return dp[i][j];
// //         if(i == m -1 || j == n-1) return 1;
// //         return dp[i][j] = path(i+1, j , m , n , dp) +  path(i, j + 1 , m , n , dp);
// //     }
// //     public int uniquePaths(int m, int n) {
// //         //m x n are the size of rectangle 
// //         //base case : row = m or col = n
// //         int[][] dp = new int[m][n];
// //         for(int i = 0 ; i < m ; i++){
// //             Arrays.fill(dp[i],-1);
// //         }
// //         return path(0,0,m-1,n-1,dp);
// //     }
// // }
