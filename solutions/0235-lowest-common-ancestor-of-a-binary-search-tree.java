/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        TreeNode curr = root;

        while(curr != null) {
            if(p.val > curr.val && q.val > curr.val) {
                curr = curr.right;
            } else if(p.val < curr.val && q.val < curr.val) {
                curr = curr.left;
            } else {
                return curr;
            }
        }
        return null;

        // //using bst property try to optimise it how???  
        // //--- if we take 0 and 5 we know result lies in between 0 and 5 value 
        // //we check root value see if  p.val < root.val && q.val > root.val then root is lca
        // //if p.val > root.val && q.val > root.val then root or subset of root may be lca so we proceed 
        // //we check root.left is lca or root.right is lca if either is lca then that is lca else root is lca return .

        // if(root == null || root == p || root == q) return root;

        // if((p.val < root.val && q.val > root.val) || (q.val < root.val && root.val < p.val)) return root;

        // if (p.val > root.val && q.val > root.val) {
        //     //lca may be right one
        //     return lowestCommonAncestor(root.right , p , q);
        // }
        // else {
        //     return lowestCommonAncestor(root.left , p , q);
        // }  
        
    }
}
