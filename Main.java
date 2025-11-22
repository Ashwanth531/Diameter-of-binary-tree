import java.util.*;

class Solution {
    public int diameterOfBinaryTree(TreeNode root) {
        int[] diameter = new int[1];
        depth(root, diameter);
        return diameter[0];
    }

    private int depth(TreeNode node, int[] diameter) {
        if (node == null) return 0;

        int left = depth(node.left, diameter);
        int right = depth(node.right, diameter);

        // update global diameter
        diameter[0] = Math.max(diameter[0], left + right);

        return 1 + Math.max(left, right);
    }
}