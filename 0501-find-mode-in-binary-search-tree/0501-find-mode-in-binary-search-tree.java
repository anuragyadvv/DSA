class Solution {
    int currNum = 0;
    int currFreq = 0;
    int maxFreq = 0;
    List<Integer> result = new ArrayList<>();

    public int[] findMode(TreeNode root) {
        dfs(root);

        // Convert List<Integer> to int[]
        int[] ans = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }
        return ans;
    }

    public void dfs(TreeNode root) {
        if (root == null) return;

        dfs(root.left);

        if (root.val == currNum) {
            currFreq++;
        } else {
            currNum = root.val;
            currFreq = 1;
        }

        if (currFreq > maxFreq) {
            result.clear(); // Fix: use .clear() instead of {}
            maxFreq = currFreq;
        }

        if (currFreq == maxFreq) {
            result.add(root.val);
        }

        dfs(root.right);
    }
}
