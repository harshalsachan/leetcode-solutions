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
    public List<List<Integer>> levelOrder(TreeNode root) {

       

        Queue<TreeNode> queue = new ArrayDeque<>();
        List<List<Integer>> list = new ArrayList<>();
         if(root == null){
            return list;
        }
        queue.offer(root);

        while(!queue.isEmpty()){
            int levalSize = queue.size();
            List<Integer> currentLeval = new ArrayList<>(levalSize);
            for(int i = 0; i < levalSize ; i++){
                TreeNode current = queue.poll();
                currentLeval.add(current.val);
                if(current.left != null) queue.offer(current.left);
                if(current.right != null) queue.offer(current.right);
            }
            list.add(currentLeval);  
        
        }
        return list;
    }
}
