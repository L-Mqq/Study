package org.mycode.BinaryTree;

import java.util.Stack;

public class Inorder {
    static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;

        public TreeNode(int data) {
            this.data = data;
        }
    }

    public void inorderTraversal(TreeNode root){
        if (root == null){
            return;
        }

        inorderTraversal(root.left);
        System.out.print(root.data + "");
        inorderTraversal(root.right);
    }

    //时间复杂度 O(n)
    //空间复杂度 O(n)
    public void inorderWithStack(TreeNode root){
        if (root == null){
            return;
        }

        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);

        TreeNode cur = root.left;

        while (!stack.isEmpty() || cur != null){
            if (cur != null){
                stack.push(cur);
                cur = cur.left;
            }

            if (cur == null) {
                TreeNode elem = stack.pop();
                System.out.println(elem.data);
                cur = elem.right;
            }
        }

    }

    public static void main(String[] args) {
        System.out.println("in order");

        Inorder solution = new Inorder();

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

        // 测试3：只有左子树
        TreeNode root3 = new TreeNode(1);
        root3.left = new TreeNode(2);
        root3.left.left = new TreeNode(3);

        // 测试4：单个结点
        TreeNode root4 = new TreeNode(1);

        // 测试5：空树
        TreeNode root5 = null;

        System.out.println("测试1：");
        solution.inorderWithStack(root1);

        System.out.println("\n测试2：");
        solution.inorderWithStack(root2);

        System.out.println("\n测试3：");
        solution.inorderWithStack(root3);

        System.out.println("\n测试4：");
        solution.inorderWithStack(root4);

        System.out.println("\n测试5：");
        solution.inorderWithStack(root5);
    }
}
