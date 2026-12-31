package ZZZ_0000test;


import java.util.*;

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

    List<Integer> list=new ArrayList<>();

    public int getMinimumDifference(TreeNode root) {

        int ans=Integer.MAX_VALUE;
        order(root);

        for(int i=0;i<list.size()-1;i++)
        {
            ans=Math.min(ans,Math.abs(list.get(i+1)-list.get(i)));
        }

        return ans;
    }

    void order(TreeNode root)
    {
        if(root==null) return;
        order(root.left);
        list.add(root.val);
        order(root.right);
    }


}