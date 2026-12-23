package org.mycode.BinaryTree;

import java.util.LinkedList;
import java.util.Queue;

public class LevelOrder {

    public void levelOrder(TreeNode root){
        if (root == null){
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()){
            TreeNode cur = queue.poll();
            System.out.print(cur.data + "");

            if (cur.left != null){
                queue.offer(cur.left);
            }

            if (cur.right != null){
                queue.offer(cur.right);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("level order");

        LevelOrder solution = new LevelOrder();

        // 测试1：普通二叉树
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);
        root1.left.left = new TreeNode(4);
        root1.left.right = new TreeNode(5);

        // 测试2：右子树包含左孩子
        TreeNode root2 = new TreeNode(1);
        root2.right = new TreeNode(2);
        root2.right.left = new TreeNode(3);

        // 测试3：左斜树
        TreeNode root3 = new TreeNode(1);
        root3.left = new TreeNode(2);
        root3.left.left = new TreeNode(3);

        // 测试4：单个节点
        TreeNode root4 = new TreeNode(1);

        // 测试5：空树
        TreeNode root5 = null;

        System.out.println("测试1：");
        solution.levelOrder(root1);

        System.out.println("\n测试2：");
        solution.levelOrder(root2);

        System.out.println("\n测试3：");
        solution.levelOrder(root3);

        System.out.println("\n测试4：");
        solution.levelOrder(root4);

        System.out.println("\n测试5：");
        solution.levelOrder(root5);
    }
}
