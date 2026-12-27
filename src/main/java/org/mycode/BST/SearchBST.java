package org.mycode.BST;

import org.mycode.BinaryTree.TreeNode;

public class SearchBST {
    public boolean search(TreeNode root, int target){
        //递归出口
        //判断目标在左边还是右边
        if( root == null){
            return false;
        }

        if(target < root.data){
            return search(root.left,target);
        }else if(target > root.data){
            return search(root.right,target);
        }else{
            return true;
        }

    }

    public static void main(String[] args) {
        System.out.println("search");

        SearchBST solution = new SearchBST();

        TreeNode root = new TreeNode(8);
        root.left = new TreeNode(4);
        root.right = new TreeNode(12);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(6);
        root.right.left = new TreeNode(10);
        root.right.right = new TreeNode(14);

        System.out.println("测试1：" + solution.search(root, 8));
        System.out.println("测试2：" + solution.search(root, 4));
        System.out.println("测试3：" + solution.search(root, 12));
        System.out.println("测试4：" + solution.search(root, 6));
        System.out.println("测试5：" + solution.search(root, 14));
        System.out.println("测试6：" + solution.search(root, 7));
        System.out.println("测试7：" + solution.search(root, 20));
        System.out.println("测试8：" + solution.search(null, 5));
    }
}
