package com.problems;

public class MaximumDepthOfBinaryTreeExmple {

    public static void main(String[] args) {
        System.out.println("Find out Maximum Depth of a Binary Search Tree!");

        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(20);
        root.right = new TreeNode(25);
        root.left.left = new TreeNode(12);
        root.right.right = new TreeNode(26);
        root.right.right.right = new TreeNode(29);

        MaximumDepthOfBST maximumDepthOfBST = new MaximumDepthOfBST();
        System.out.println(maximumDepthOfBST.maxDepth(root));
    }
}

class TreeNode{
    int value;
    TreeNode left;
    TreeNode right;

    TreeNode(int value){
        this.value = value;
    }
}
class MaximumDepthOfBST{
    int maxDepth(TreeNode root){
        if(root == null){
            return 0;
        }
        int iRight = maxDepth(root.right);
        int iLeft = maxDepth(root.left);

        return iRight > iLeft ? iRight + 1 : iLeft + 1;
    }
}
