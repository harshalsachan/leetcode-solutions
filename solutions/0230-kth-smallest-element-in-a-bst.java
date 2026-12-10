/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {

    private int count;
    private int ans;

    public int kthSmallest(TreeNode root, int k) {
        //if we look at the pattern
        /*
                                                           8.middle(middle) 
                             4. middle(smaller)                                          4+8.middle(larger) 
               2.middle(smaller)        6.middle(larger)                     2+8.middle(smaller)        6+8.middle(larger) 
         1.(smaller)     3.larger     5.smaller       7.larger        1+8.(smaller)     3+8.larger     5+8.smaller       7+8.larger 


         if we visit nodes in order of left root right ( we will visit in orfer of kth shortest)
         */
         this.count = k;
         inOrder(root);
         return ans;
    }

    private void inOrder(TreeNode node){
        if(node == null || count == 0) return ;

        inOrder(node.left);
        count--;
        if(count == 0 ) {
            ans = node.val ;
            return;
        }
        inOrder(node.right);
    }



    // private int inOrder(TreeNode node , int[] k) {
    //     if(node == null) return -1;

    //     int left = inOrder(node.left,k);
    //     if(left != -1) return left;

    //     k[0]--;
    //     if(k[0] == 0) return node.val;

    //     return inOrder(node.right,k);
    // }
}
