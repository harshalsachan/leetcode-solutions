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
    int maxDepth = 0;

    private void dfs(TreeNode node, int depth) {
        if (node == null) {
            return;
        }

        maxDepth = Math.max(maxDepth, depth);
        dfs(node.left, depth + 1);
        dfs(node.right, depth + 1);
    }
    public int maxDepth(TreeNode root) {

        if(root == null) return 0;

        //trying dfs as better alternative 
        //visit each branch measure size and take the best 
        dfs(root,1);
        return maxDepth;



     //bfs is good choice i guess 

//         //-----realized not so good choice bfs is ----------
//         //remember bfs a queue is required 
//         //store all the childs in queue
//         // we have to increase height at each step 

//         Queue<TreeNode> queue = new ArrayDeque<>();
//         queue.offer(root);
//         int depth = 0 ;

//         while(!queue.isEmpty()){
//             int levalSize = queue.size();
// //we are visiting all the nodes at current leval making sure no node counted at extra depth
//             for(int i = 0; i < levalSize ; i++){
//                 TreeNode current = queue.poll();

//                 if(current.left != null) queue.offer(current.left);
//                 if(current.right != null) queue.offer(current.right);
//             }  
//             depth++;
//         }
//         return depth;
//     }
}
}
