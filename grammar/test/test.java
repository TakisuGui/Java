package test;

import org.w3c.dom.Node;
import org.w3c.dom.ls.LSException;
import org.w3c.dom.ls.LSInput;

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
    public TreeNode invertTree(TreeNode root) {
        if(root==null) return null;
        TreeNode left=root.left;
        TreeNode right=root.right;
        root.left=right; root.right=left;
        if(root.left!=null) invertTree(root.left);
        if(root.right!=null) invertTree(root.right);

        return root;
    }
}
