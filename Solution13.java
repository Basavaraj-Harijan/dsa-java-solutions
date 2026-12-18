import java.util.*;

class TreeNode1 {
    int val;
    TreeNode1 left, right;
    TreeNode1(int val) { this.val = val; }
}

public class Solution13 {
    public List<Integer> preorderTraversal(TreeNode1 root) {
        List<Integer> result = new ArrayList<>();
        preorder(root, result);
        return result;
    }

    private void preorder(TreeNode1 root, List<Integer> result) {
        if (root == null) return;
        result.add(root.val);
        preorder(root.left, result);
        preorder(root.right, result);
    }

    public static void main(String[] args) {
        TreeNode1 root = new TreeNode1(1);
        root.right = new TreeNode1(2);
        root.right.left = new TreeNode1(3);

        System.out.println(new Solution13().preorderTraversal(root));
    }
}
