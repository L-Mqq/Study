package org.mycode.BinaryTree;

public class MaxSumTest {
//    当前节点从左子树拿些信息，也从右子树拿些信息  左子树的和 右子树的和
//    当前节点对拿到的信息做整合  更新max
//    返回什么信息给父节点   返回路径大的那一侧

    public int maxSumTest(TreeNode root){
        if (root == null){
            return 0;
        }

        int[] result = {Integer.MIN_VALUE};
        findMax(root,result);
        return result[0];
    }

    private int findMax(TreeNode root,int[] result){
        if (root == null){
            return 0;
        }

        int left = Math.max( findMax(root.left,result),0);
        int right = Math.max(findMax(root.right,result),0);

        result[0] = Math.max(result[0],root.data + left +right);

        return right > left ? root.data + right : root.data + left;

    }
    public static void main(String[] args) {
        System.out.println("max sum");

        MaxSumTest solution = new MaxSumTest();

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

        // 测试3：最大路径不经过根节点
        TreeNode root3 = new TreeNode(-100);
        root3.left = new TreeNode(10);
        root3.right = new TreeNode(1);
        root3.left.left = new TreeNode(20);
        root3.left.right = new TreeNode(30);

        // 测试4：全部为负数
        TreeNode root4 = new TreeNode(-1);
        root4.left = new TreeNode(-2);
        root4.right = new TreeNode(-3);

        // 测试5：舍弃负数路径
        TreeNode root5 = new TreeNode(1);
        root5.left = new TreeNode(2);
        root5.right = new TreeNode(3);
        root5.left.left = new TreeNode(-5);

        // 测试6：单个节点
        TreeNode root6 = new TreeNode(-8);

        // 测试7：只有单侧路径
        TreeNode root7 = new TreeNode(-10);
        root7.left = new TreeNode(4);
        root7.left.left = new TreeNode(5);

        System.out.println("测试1：" + solution.maxSumTest(root1));
        System.out.println("测试2：" + solution.maxSumTest(root2));
        System.out.println("测试3：" + solution.maxSumTest(root3));
        System.out.println("测试4：" + solution.maxSumTest(root4));
        System.out.println("测试5：" + solution.maxSumTest(root5));
        System.out.println("测试6：" + solution.maxSumTest(root6));
        System.out.println("测试7：" + solution.maxSumTest(root7));
    }
}
