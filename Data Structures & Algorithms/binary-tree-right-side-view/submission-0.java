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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if(root == null){
            return result;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            result.add(queue.peek().val);
            int levelSize = queue.size();
            for(int i = 0; i < levelSize; i++){
                TreeNode current = queue.poll();
                if(current.right != null){
                    queue.offer(current.right);
                }
                if(current.left != null){
                    queue.offer(current.left);
                }
            }
        }
        return result;
    }
}
