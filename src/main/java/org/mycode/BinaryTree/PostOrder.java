package org.mycode.BinaryTree;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PostOrder {
    static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;

        public TreeNode(int data) {
            this.data = data;
        }
    }

    public void postOrderTraversal(TreeNode root){
        if (root == null){
          return;
        }
        postOrderTraversal(root.left);
        postOrderTraversal(root.right);
        System.out.println(root.data + "");
    }


    //时间复杂度 O(n)
    //空间复杂度 O(n)
    //根 右 左 再倒过来
    public void postOrderWithStack(TreeNode root){
        List<Integer> result = new ArrayList<>();

        if (root == null){
            return;
        }

        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()){

            TreeNode cur = stack.pop();
            result.add(cur.data);

            if (cur.left != null){
                stack.push(cur.left);
            }

            if (cur.right != null){
                stack.push(cur.right);
            }
        }

        for (int i = result.size() - 1;i >= 0;i--){
            System.out.print(result.get(i));
        }
    }


    //时间复杂度 O(n)
    //空间复杂度 O(n)
    public void postOrderTest(TreeNode root){

        List<Integer> result = new ArrayList<>();

        if (root == null){
            return;
        }

        TreeNode cur = root;
        TreeNode prev = null;
        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()){

            cur = stack.peek();

            if ((cur.left == null && cur.right == null) ||
                    (prev != null && prev == cur.left) ||
                    (prev != null && prev == cur.right)){
                result.add(cur.data);
                stack.pop();
                prev = cur;
            }else {
                if (cur.right != null){
                    stack.push(cur.right);
                }

                if (cur.left != null){
                    stack.push(cur.left);
                }
            }
        }

        for (int i = 0;i < result.size();i++){
            System.out.print(result.get(i));
        }
    }




    public static void main(String[] args) {
        System.out.println("post order");

        PostOrder solution = new PostOrder();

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

        // 测试4：单个节点
        TreeNode root4 = new TreeNode(1);

        // 测试5：空树
        TreeNode root5 = null;

        System.out.println("测试1：");
        solution.postOrderTest(root1);

        System.out.println("\n测试2：");
        solution.postOrderTest(root2);

        System.out.println("\n测试3：");
        solution.postOrderTest(root3);

        System.out.println("\n测试4：");
        solution.postOrderTest(root4);

        System.out.println("\n测试5：");
        solution.postOrderTest(root5);
    }
}
