package ZYB;

import java.util.ArrayList;
import java.util.List;

public class Solution {
    private TreeNode maxLeaf = null ;
    private TreeNode minLeaf = null ;
    private int maxVal = Integer.MIN_VALUE;
    private int minVal = Integer.MAX_VALUE;
    public int getDis (TreeNode root) {
        if (root == null) {
            return 0;
        }
        minLeaf= null;
        maxLeaf = null;
        findMinMaxLeaves(root);
        if (minLeaf == null || maxLeaf == null || minLeaf == maxLeaf ) {
            return 0;
        }
        List<TreeNode> pathMin = new ArrayList<>();
        findPath(root, minLeaf, pathMin);
        List<TreeNode> pathMax = new ArrayList<>();
        findPath(root, maxLeaf, pathMax);
        int lcaIndex = -1;
        int limit = Math.min(pathMin.size(), pathMax.size());
        for (int i = 0; i < limit; i++) {
            if (pathMax.get(i) == pathMin.get(i)) {
                lcaIndex = i;
            } else {
                break;
            }
        }
        if (lcaIndex == -1) {
            return 0;
        }
        int distMin = (pathMin.size() - 1) - lcaIndex;
        int distMax = (pathMax.size() - 1) - lcaIndex;
        return distMin + distMax;
    }
    public void findMinMaxLeaves(TreeNode node) {
        if (node == null) {
            return;
        }
        if (node.left == null && node.right == null) {
            if (node.val < minVal) {
                minVal = node.val;
                minLeaf = node;
            }
            if (node.val > maxVal) {
                maxVal = node.val;
                maxLeaf = node;
            }
        }
        findMinMaxLeaves(node.left);
        findMinMaxLeaves(node.right);
    }


    private boolean findPath(TreeNode root, TreeNode target, List<TreeNode> path) {
        if (root == null) {
            return false;
        }
        path.add(root);
        if (root == target) {
            return true;
        }
        if (findPath(root.left, target, path)) {
            return true;
        }
        if (findPath(root.right, target, path)) {
            return true;
        }
        path.remove(path.size() - 1);
        return false;
    }
}
