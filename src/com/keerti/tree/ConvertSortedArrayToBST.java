package com.keerti.tree;

public class ConvertSortedArrayToBST {

    TreeNode helper(int l,int r,int []nums){
        if(l>r){
            return null;
        }
        int mid=l+(r-l)/2;
        TreeNode root= new TreeNode(nums[mid]);
        root.left= helper(l,mid-1, nums);
        root.right= helper(mid+1,r, nums);
        return root;
    }

    public TreeNode sortedArrayToBST(int[] nums) {
        if (nums == null || nums.length == 0) {
            return null;
        }
        return helper(0,nums.length-1, nums);
    }

    public static void main(String arg[]){
        int nums[] = {-10,-3,0,5,9};



        new ConvertSortedArrayToBST().sortedArrayToBST(nums);

    }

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
