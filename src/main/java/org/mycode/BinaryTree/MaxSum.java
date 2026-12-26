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


    public int myMaxSum(TreeNode root){
        if (root == null) {
            return 0;
        }

        int[] result = {Integer.MIN_VALUE};

        //执行方法 忽略返回值
        findMaxSum(root,result);

        return result[0];
    }

    private int findMyMaxSum(TreeNode root,int[] result){
        if (root == null ){
            return 0;
        }

        int left = findMyMaxSum(root.left,result);
        int right = findMyMaxSum(root.right,result);

        //对于每一层 左右都为空 返回root
        // 其中一个为空 返回其中一个
        // 两个都不为空 比较出最大路径 返回和大的那一边的子树 更新全局最长路径
        if (root.left == null && root.right == null){
            return root.data;
        } else if (root.left == null || root.right == null) {
            return root.left == null ? root.data + right : root.data + left;
        }else {
            result[0] = Math.max(result[0],left + right + root.data);
            return root.data + Math.max(left,right);
        }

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

        System.out.println("测试1：" + solution.myMaxSum(root1));
        System.out.println("测试2：" + solution.myMaxSum(root2));
        System.out.println("测试3：" + solution.myMaxSum(root3));
        System.out.println("测试4：" + solution.myMaxSum(root4));
        System.out.println("测试5：" + solution.myMaxSum(root5));
    }
}
