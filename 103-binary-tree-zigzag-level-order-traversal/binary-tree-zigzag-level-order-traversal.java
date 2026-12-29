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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>>ans=new ArrayList<>();
Queue<TreeNode>q = new LinkedList<>();
if(root==null) return ans;
q.offer(root);
boolean rev=false;
while(!q.isEmpty()){
int size = q.size();
ArrayList<Integer>level=new ArrayList<>();
for(int i=0;i<size;i++){
TreeNode temp = q.poll();
level.add(temp.val);
if(temp.left != null)
q.offer(temp.left);
if(temp.right != null)
q.offer(temp.right);
}
if(rev==true)
Collections.reverse(level);
rev=!rev;
ans.add(level);
}
return ans;
    }
}