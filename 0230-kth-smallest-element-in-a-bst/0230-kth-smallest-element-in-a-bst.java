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
//     public static void inorder(TreeNode root, ArrayList<Integer> list){
//         if(root == null){
//             return;
//         }

//         inorder(root.left,list);
//         list.add(root.val);
//         inorder(root.right,list);
//     }
//     public int kthSmallest(TreeNode root, int k) {
//         ArrayList<Integer> list = new ArrayList<>();
//         inorder(root,list);

//         return list.get(k-1);
//     }
// }

class Solution{
    int count = 0;
    int res = 0;

    public int kthSmallest(TreeNode root, int k){
        dfs(root,k);
        return res;
    }

    private void dfs(TreeNode node, int k){
        if(node==null)return ;
        dfs(node.left, k);
        count++;
        if(count==k){
            res=node.val;
            return;
        }
        dfs(node.right, k);
    }    
}