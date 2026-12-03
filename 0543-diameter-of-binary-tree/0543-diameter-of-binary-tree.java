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

// class Solution {
//     public int height(TreeNode root){
//         if(root == null){
//             return 0;
//         }

//         int lh = height(root.left);
//         int rh = height(root.right);

//         return Math.max(lh,rh)+1;
//     }
//     public int diameterOfBinaryTree(TreeNode root) {
//         if(root == null){
//             return 0;
//         }

//         int ld = diameterOfBinaryTree(root.left);
//         int lh = height(root.left);

//         int rd = diameterOfBinaryTree(root.right);
//         int rh = height(root.right);

//         int sd = lh + rh;

//         return Math.max(sd,Math.max(ld,rd));
//     }
// }

class Solution {
    class Info{
        int diam; //diameter
        int ht;  //height

        public Info(int diam, int ht){
            this.diam = diam;
            this.ht = ht;
        }
    }

    public Info diameter(TreeNode root){
        if(root == null){
            return new Info(0,0);
        }

        Info leftInfo = diameter(root.left);
        Info rightInfo = diameter(root.right);

        int diam = Math.max(Math.max(leftInfo.diam,rightInfo.diam),leftInfo.ht+rightInfo.ht);
        int ht = Math.max(leftInfo.ht,rightInfo.ht)+1;

        return new Info(diam,ht);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        Info ans = diameter(root);
        return ans.diam;
    }
}