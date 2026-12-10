// /**
//  * Definition for a binary tree node.
//  * public class TreeNode {
//  *     int val;
//  *     TreeNode left;
//  *     TreeNode right;
//  *     TreeNode() {}
//  *     TreeNode(int val) { this.val = val; }
//  *     TreeNode(int val, TreeNode left, TreeNode right) {
//  *         this.val = val;
//  *         this.left = left;
//  *         this.right = right;
//  *     }
//  * }
//  */
class Solution {
    // here is ignored the case that right grand childs should also be greater than 5 that means we have to check the series 
    // [5,4,6,null,null,3,7] in this case 6 should be greater 5 and so its childs should be greater than its size

    public boolean isValidNode(TreeNode root){
        //visit all right child of left to check if they are less than root.val or not
        TreeNode node = root.left;
        while(node != null){
           if(node.val < root.val){
             node = node.right;
           } else {
            return false;
           }   
        }
        //visit all left child of right to check if they are greater than root.val or not
        node = root.right;
        while(node != null){
           if(node.val > root.val){
             node = node.left;
           } else {
            return false;
           }   
        }
        return true;
    }
    
    public boolean isValidBST(TreeNode root) {
        if (root == null)
            return true;
        
        if(!isValidNode(root)) return false;
       return isValidBST(root.left) && isValidBST(root.right);
    }
}

// class Solution {
//     public boolean isValidBST(TreeNode root){
//         //here our plan shifts by allowing a validated values allowed for each node and checking if lie withi
//         return validate(root , Long.MIN_VALUE , Long.MAX_VALUE);
//     }

//     private boolean validate(TreeNode node , long minVal , long maxVal){
//         if(node == null) return true ;

//         if(node.val <= minVal || node.val >= maxVal){
//             return false;
//         }

//         return validate(node.left,minVal , node.val) && validate(node.right , node.val , maxVal);
//     }
// }
