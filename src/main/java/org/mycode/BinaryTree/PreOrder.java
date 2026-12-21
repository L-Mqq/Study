package org.mycode.BinaryTree;

import javax.swing.tree.TreeNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PreOrder {

    static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;

        public TreeNode(int data) {
            this.data = data;
        }
    }

    public void preOrderTraversal(TreeNode root) {
        if (root == null) {
            return;
        }

        System.out.print(root.data + "");
        System.out.println();
        preOrderTraversal(root.left);
        preOrderTraversal(root.right);
    }

    public void preOrderWithStack(TreeNode root){
        if (root == null){
            return;
        }

        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()){
            TreeNode cur = stack.pop();
            System.out.println(cur.data);

            if (cur.right != null){
                stack.push(cur.right);
            }

            if (cur.left != null){
                stack.push(cur.left);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("preOrder");

        PreOrder solution = new PreOrder();

        // 测试1：普通二叉树
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);
        root1.left.left = new TreeNode(4);
        root1.left.right = new TreeNode(5);

        // 测试2：只有右子树
        TreeNode root2 = new TreeNode(1);
        root2.right = new TreeNode(2);
        root2.right.left = new TreeNode(3);

        // 测试3：只有左子树
        TreeNode root3 = new TreeNode(1);
        root3.left = new TreeNode(2);
        root3.left.left = new TreeNode(3);

        // 测试4：单个结点
        TreeNode root4 = new TreeNode(1);

        // 测试5：空树
        TreeNode root5 = null;

        System.out.println("测试1：");
        solution.preOrderWithStack(root1);

        System.out.println("测试2：");
        solution.preOrderWithStack(root2);

        System.out.println("测试3：");
        solution.preOrderWithStack(root3);

        System.out.println("测试4：");
        solution.preOrderWithStack(root4);

        System.out.println("测试5：");
        solution.preOrderWithStack(root5);
    }
}
