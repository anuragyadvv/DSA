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
    public int countPairs(TreeNode root, int distance) {
        Map<TreeNode,List<TreeNode>> adj = new HashMap<>(); // Graph
        Set<TreeNode> leafNodes = new HashSet<>(); //Leaf nodes 

        makeGraph(root, null, adj, leafNodes);

        int count = 0; // count of good nodes pair 


        for(TreeNode leaf : leafNodes){
            Queue<TreeNode> q = new LinkedList<>();
            Set<TreeNode> visited = new HashSet<>();

            q.add(leaf);
            visited.add(leaf);


            for(int level =0; level<= distance ; level++){
                int size = q.size();
                while(size-->0){ // process level
                  TreeNode curr = q.poll();

                  if(curr != leaf && leafNodes.contains(curr)){
                    count++;
                  }

                  for(TreeNode neighbor : adj.getOrDefault(curr,new ArrayList<>())){
                    if(!visited.contains(neighbor)){
                        q.add(neighbor);
                        visited.add(neighbor);
                    }
                  }

                }
            }

        }

        return count/2;

        
    }

    private void makeGraph(TreeNode root, TreeNode prev, Map<TreeNode,List<TreeNode>> adj, Set<TreeNode>leafNodes){
        if(root==null){
            return;
        }

        if(root.left==null && root.right == null){ // Leaf Node
            leafNodes.add(root);
        }

        if(prev != null){
            adj.computeIfAbsent(root, k-> new ArrayList<>()).add(prev);
            adj.computeIfAbsent(prev, k-> new ArrayList<>()).add(root);

        }

        makeGraph(root.left, root, adj,leafNodes);
        makeGraph(root.right, root, adj, leafNodes);
    }
}