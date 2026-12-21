class Solution {
    public int[] findMode(TreeNode root) {
        Map<Integer, Integer> map = new HashMap<>();
        inorder(root, map);

        int maxFreq = Integer.MIN_VALUE;
        for (int key : map.keySet()) {
            maxFreq = Math.max(maxFreq, map.get(key));
        }

        List<Integer> list = new ArrayList<>();
        for (int key : map.keySet()) {
            if (map.get(key) == maxFreq) {
                list.add(key);
            }
        }

        int[] result = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }

        return result;
    }

    public void inorder(TreeNode root, Map<Integer, Integer> map) {
        if (root == null) return;

        inorder(root.left, map);
        map.put(root.val, map.getOrDefault(root.val, 0) + 1);
        inorder(root.right, map);
    }
}
