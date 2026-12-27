package org.mycode.BST;

import org.mycode.BinaryTree.TreeNode;

public class ValidBST {

    //判断是不是二叉搜索树
    public boolean isValid(TreeNode root){
        if (root == null){
            return true;
        }

        return isValidBST(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }


    private boolean isValidBST(TreeNode root,long min,long max){
        if (root == null){
            return true;
        }
        //对于每一层的递归
        //判断当前是否符合
        //向左递归 更新上界
        //向右递归 更新下界
        //左右都要合法

        if(root.data <= min || root.data >= max){
            return false;
        }

        return isValidBST(root.left,min,root.data) && isValidBST(root.right,root.data,max);


    }

    public static void main(String[] args) {
        System.out.println("bst test");

        ValidBST solution = new ValidBST();

        // 测试1：合法的二叉搜索树
        TreeNode root1 = new TreeNode(5);
        root1.left = new TreeNode(3);
        root1.right = new TreeNode(7);

        // 测试2：左节点大于根节点
        TreeNode root2 = new TreeNode(5);
        root2.left = new TreeNode(6);
        root2.right = new TreeNode(7);

        // 测试3：不满足祖先节点的范围限制
        TreeNode root3 = new TreeNode(10);
        root3.left = new TreeNode(5);
        root3.right = new TreeNode(15);
        root3.left.right = new TreeNode(12);

        // 测试4：存在重复元素
        TreeNode root4 = new TreeNode(5);
        root4.left = new TreeNode(5);

        // 测试5：单个节点
        TreeNode root5 = new TreeNode(1);

        // 测试6：空树
        TreeNode root6 = null;

        // 测试7：整数最小值
        TreeNode root7 = new TreeNode(Integer.MIN_VALUE);

        // 测试8：整数最大值
        TreeNode root8 = new TreeNode(Integer.MAX_VALUE);

        System.out.println("测试1：" + solution.isValid(root1));
        System.out.println("测试2：" + solution.isValid(root2));
        System.out.println("测试3：" + solution.isValid(root3));
        System.out.println("测试4：" + solution.isValid(root4));
        System.out.println("测试5：" + solution.isValid(root5));
        System.out.println("测试6：" + solution.isValid(root6));
        System.out.println("测试7：" + solution.isValid(root7));
        System.out.println("测试8：" + solution.isValid(root8));
    }
}
