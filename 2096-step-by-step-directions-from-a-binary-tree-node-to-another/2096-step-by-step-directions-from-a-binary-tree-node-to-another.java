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
    public String getDirections(TreeNode root, int startValue, int destValue) {
        Map<TreeNode, TreeNode> map = new HashMap<>();
        inorder(root, map);

        TreeNode start = findstartNode(root, startValue);

        StringBuilder path = new StringBuilder();
        Set<TreeNode> visited = new HashSet<>();
        dfs(start, destValue, map, visited, path);

        return path.toString();
    }

    private boolean dfs(TreeNode curr, int destValue, Map<TreeNode, TreeNode> map,
                        Set<TreeNode> visited, StringBuilder path) {
        if (curr == null) {
            return false;
        }

        if (visited.contains(curr)) {
            return false;
        }

        visited.add(curr);

        if (curr.val == destValue) {
            return true;
        }

        // 1. Try Left ('L')
        path.append('L');
        if (dfs(curr.left, destValue, map, visited, path)) {
            return true;
        }
        path.deleteCharAt(path.length() - 1);

        // 2. Try Right ('R')
        path.append('R');
        if (dfs(curr.right, destValue, map, visited, path)) {
            return true;
        }
        path.deleteCharAt(path.length() - 1);

        // 3. Try Up / Parent ('U')
        path.append('U');
        if (dfs(map.get(curr), destValue, map, visited, path)) {
            return true;
        }
        path.deleteCharAt(path.length() - 1);

        return false;
    }

    public void inorder(TreeNode root, Map<TreeNode, TreeNode> map) {
        if (root == null) return;

        if (root.left != null) {
            map.put(root.left, root);
            inorder(root.left, map);
        }

        if (root.right != null) {
            map.put(root.right, root);
            inorder(root.right, map);
        }
    }

    public TreeNode findstartNode(TreeNode root, int startValue) {
        if (root == null) return null;
        if (root.val == startValue) return root;

        TreeNode leftPart = findstartNode(root.left, startValue);
        TreeNode rightPart = findstartNode(root.right, startValue);

        return leftPart != null ? leftPart : rightPart;
    }
}