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
    public TreeNode replaceValueInTree(TreeNode root) {

        if(root == null) return root;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        List<Integer> levelSum = new ArrayList<>();
 
    //  Step 1 - find sum of each level and store in levelSum list
        while(!q.isEmpty()){
            int currLevelSum = 0;
            int n = q.size();

            while(n-- >0){
                TreeNode curr = q.poll();
                currLevelSum += curr.val;

                if(curr.left != null){
                    q.add(curr.left);
                }

                if(curr.right != null){
                    q.add(curr.right);
                }

            }

          levelSum.add(currLevelSum);
        }


        // step-2 (update each node value with cousin sum ) 
        q.add(root);
        root.val = 0; // root has not cousins 
        int i =1 ;

        while(!q.isEmpty()){
            int n = q.size(); // current level me kitne nodes hain 

            while(n-- > 0){
                TreeNode curr = q.poll();

                // levelSum of currentLevel - siblingSum 
                int siblingSum = curr.left != null ? curr.left.val : 0;
                siblingSum += curr.right != null ? curr.right.val : 0;

                if(curr.left != null){
                    curr.left.val = levelSum.get(i) - siblingSum ; 
                    q.add(curr.left);
                }

                if(curr.right != null){
                    curr.right.val = levelSum.get(i) - siblingSum; 
                    q.add(curr.right);
                }
            }
            i++;

        }

        return root;
        
    }
}