package org.mycode.BinaryTree;

import java.util.Map;

public class MaxSum {

    public int maxSum(TreeNode root){
        if (root == null){
            return 0;
        }
        int[] result = {Integer.MIN_VALUE};
        findMaxSum(root,result);
        return result[0];
    }


    //时间复杂度 O(n)
    //空间复杂度 O(h)  最坏 O(n)
    private int findMaxSum(TreeNode root,int[] result){
        if (root == null){
            return 0;
        }
        // 1. 判断是否为叶子节点
        if (root.left == null && root.right == null){
            return root.data;
        }
        // 2. 递归获取左子树最大路径和
        int left = findMaxSum(root.left,result);
        // 3. 递归获取右子树最大路径和
        int right = findMaxSum(root.right,result);
        // 4. 如果有两个孩子，更新
        if (root.left != null && root.right != null){
            result[0] = Math.max(result[0],root.data + left + right);
            return root.data + Math.max(left,right);
        }
        // 5. 返回最大有效单侧路径和
        return root.left == null ? root.data + right : root.data + left;
    }

    public static void main(String[] args) {
        System.out.println("max sum");

        MaxSum solution = new MaxSum();

        // 测试1：课件中的二叉树
        TreeNode root1 = new TreeNode(12);
        root1.left = new TreeNode(-5);
        root1.right = new TreeNode(15);
        root1.left.left = new TreeNode(3);
        root1.left.right = new TreeNode(7);
        root1.right.left = new TreeNode(13);
        root1.right.right = new TreeNode(10);
        root1.left.left.left = new TreeNode(0);
        root1.left.right.right = new TreeNode(-2);
        root1.right.right.left = new TreeNode(1);

        // 测试2：普通二叉树
        TreeNode root2 = new TreeNode(1);
        root2.left = new TreeNode(2);
        root2.right = new TreeNode(3);

        // 测试3：最大路径不经过整棵树的根节点
        TreeNode root3 = new TreeNode(-100);
        root3.left = new TreeNode(10);
        root3.right = new TreeNode(1);
        root3.left.left = new TreeNode(20);
        root3.left.right = new TreeNode(30);

        // 测试4：全部为负数
        TreeNode root4 = new TreeNode(-1);
        root4.left = new TreeNode(-2);
        root4.right = new TreeNode(-3);

        // 测试5：存在只有一个孩子的节点
        TreeNode root5 = new TreeNode(1);
        root5.left = new TreeNode(2);
        root5.right = new TreeNode(3);
        root5.left.left = new TreeNode(-5);

        System.out.println("测试1：" + solution.maxSum(root1));
        System.out.println("测试2：" + solution.maxSum(root2));
        System.out.println("测试3：" + solution.maxSum(root3));
        System.out.println("测试4：" + solution.maxSum(root4));
        System.out.println("测试5：" + solution.maxSum(root5));
    }
}
