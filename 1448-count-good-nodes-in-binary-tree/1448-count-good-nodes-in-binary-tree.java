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
    int good = 0;
    public int goodNodes(TreeNode root) {
        good = 0;
        helper(root, root.val);
        return good;

    }
    /*
    We are gonna need to traverse
    During traversal - I want a max value seen so far down the path above it (need info from parent to childrens -> Preorder traversal)
    I will compare it against the maxValue -> if current node is greater -> increment good and store this as maxValue for further down calculation
    the base case will be when we reach the leaf node -> in that case jusr return nothing to do

    */
    private void helper(TreeNode root, int maxValue){

        if(root == null) return;

        if(root.val >= maxValue){
            good++;
            maxValue = root.val;
        }

        helper(root.left, maxValue);
        helper(root.right, maxValue);
        

    }
}