package org.mycode.BST;

import org.mycode.BinaryTree.Inorder;
import org.mycode.BinaryTree.TreeNode;

public class InsertBST {

    public TreeNode insert(TreeNode root, int val){
        if(root == null){
            return new TreeNode(val);
        }

        if(val < root.data){
            root.left = insert(root.left,val);
        }else if(val > root.data){
            root.right =  insert(root.right,val);
        }

        return root;
    }

    public static void main(String[] args) {
        InsertBST solution = new InsertBST();
        Inorder inorder = new Inorder();

        TreeNode root = new TreeNode(8);
        root.left = new TreeNode(4);
        root.right = new TreeNode(12);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(6);
        root.right.left = new TreeNode(10);
        root.right.right = new TreeNode(14);

        // 测试1：插入普通节点
        root = solution.insert(root, 5);
        System.out.println("测试1：");
        inorder.inorderTraversal(root);

        // 测试2：插入最小值
        root = solution.insert(root, 1);
        System.out.println("\n测试2：");
        inorder.inorderTraversal(root);

        // 测试3：插入最大值
        root = solution.insert(root, 16);
        System.out.println("\n测试3：");
        inorder.inorderTraversal(root);

        // 测试4：插入重复值（不允许重复）
        root = solution.insert(root, 8);
        System.out.println("\n测试4：");
        inorder.inorderTraversal(root);

        // 测试5：向空树插入节点
        TreeNode root2 = solution.insert(null, 100);
        System.out.println("\n测试5：");
        inorder.inorderTraversal(root2);
    }
}
