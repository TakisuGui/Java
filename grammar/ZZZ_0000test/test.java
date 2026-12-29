package ZZZ_0000test;


import org.w3c.dom.Node;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class test {

}





 class TreeNode {
     int val;
   TreeNode left;
   TreeNode right;
    TreeNode() {}
   TreeNode(int val) { this.val = val; }
  TreeNode(int val, TreeNode left, TreeNode right) {
         this.val = val;
        this.left = left;
        this.right = right;
    }


 }

class Solution {
    public int maxPathSum(TreeNode root) {
        dfs(root);
        return ans;
    }

    int get_max(TreeNode root) // 子路径最大值(包括自己)
    {
        if(root==null) return 0;
        int left=get_max(root.left);
        int right=get_max(root.right);
        return root.val+Math.max(left,right);
    }

    void dfs(TreeNode root)
    {
        if(root==null) return;
        ans=Math.max(ans,get_max(root.left)+get_max((root.right))+root.val);
        dfs(root.left);
        dfs(root.right);
    }

    int ans=-Integer.MIN_VALUE;
}
