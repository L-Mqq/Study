package org.mycode.BinaryTree;

import org.mycode.MyWork.LinkList;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class SnakeOrder {

    public void snakeTraversal(TreeNode root){

        if (root == null){
            return;
        }

        Deque<TreeNode> deque = new ArrayDeque<>();
        deque.addFirst(root);
        int count = 1;

        while (!deque.isEmpty()){

            //当前层数的结点
            int size = deque.size();

            for (int i = 0;i < size;i++){

                if (count % 2 != 0){
                    TreeNode cur = deque.pollLast();
                    System.out.print(cur.data + "");


                    if (cur.right != null){
                        deque.addFirst(cur.right);
                    }

                    if (cur.left != null){
                        deque.addFirst(cur.left);
                    }
                }else {
                    TreeNode elem = deque.pollFirst();
                    System.out.print(elem.data + "");


                    if (elem.left != null){
                        deque.addLast(elem.left);
                    }

                    if (elem.right != null){
                        deque.addLast(elem.right);
                    }
                }
            }
            count++;
        }
        return;
    }



    public static void main(String[] args) {
        System.out.println("snake order");

        SnakeOrder solution = new SnakeOrder();

        // 测试1：满二叉树
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);
        root1.left.left = new TreeNode(4);
        root1.left.right = new TreeNode(5);
        root1.right.left = new TreeNode(6);
        root1.right.right = new TreeNode(7);

        // 测试2：普通二叉树
        TreeNode root2 = new TreeNode(1);
        root2.left = new TreeNode(2);
        root2.right = new TreeNode(3);
        root2.left.left = new TreeNode(4);
        root2.right.right = new TreeNode(5);

        // 测试3：左斜树
        TreeNode root3 = new TreeNode(1);
        root3.left = new TreeNode(2);
        root3.left.left = new TreeNode(3);

        // 测试4：单个节点
        TreeNode root4 = new TreeNode(1);

        // 测试5：空树
        TreeNode root5 = null;

        System.out.println("测试1：");
        solution.snakeTraversal(root1);

        System.out.println("\n测试2：");
        solution.snakeTraversal(root2);

        System.out.println("\n测试3：");
        solution.snakeTraversal(root3);

        System.out.println("\n测试4：");
        solution.snakeTraversal(root4);

        System.out.println("\n测试5：");
        solution.snakeTraversal(root5);
    }
}
