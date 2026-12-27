package org.mycode.BST;

import org.mycode.BinaryTree.Inorder;
import org.mycode.BinaryTree.TreeNode;

public class DeleteBST {
    public TreeNode delete(TreeNode root, int val){
        if(root == null){
            return null;
        }

        //首先要找到删除的节点
        //找到这个节点后
        //左右都为空 null
        //其中一个为空 非空子树替代当前的节点
        //都不为空 找到右子树最小 替换删除的结点 再把这个最小的结点从右子树删除

        if(val < root.data){
            root.left = delete(root.left,val);
        }else if(val > root.data){
            root.right = delete(root.right,val);
        }else{
            if(root.left == null && root.right == null){
                return null;
            }else if(root.left == null){
                return root.right;
            }else if(root.right == null){
                return root.left;
            }else{
                TreeNode minNode = findMinNode(root.right);
                root.data = minNode.data;
                root.right = delete(root.right,minNode.data);
            }
        }
        return root;
    }

    private TreeNode findMinNode(TreeNode root){
        while(root.left != null){
            root = root.left;
        }
        return root;
    }


    public static void main(String[] args) {
        DeleteBST solution = new DeleteBST();
        Inorder inorder = new Inorder();

        TreeNode root = new TreeNode(8);
        root.left = new TreeNode(4);
        root.right = new TreeNode(12);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(6);
        root.right.left = new TreeNode(10);
        root.right.right = new TreeNode(14);
        root.left.right.left = new TreeNode(5);

        // 测试1：删除叶子节点
        root = solution.delete(root, 2);
        System.out.println("测试1：");
        inorder.inorderTraversal(root);

        // 测试2：删除只有一个孩子的节点
        root = solution.delete(root, 6);
        System.out.println("\n测试2：");
        inorder.inorderTraversal(root);

        // 测试3：删除有两个孩子的节点
        root = solution.delete(root, 12);
        System.out.println("\n测试3：");
        inorder.inorderTraversal(root);

        // 测试4：删除根节点
        root = solution.delete(root, 8);
        System.out.println("\n测试4：");
        inorder.inorderTraversal(root);

        // 测试5：删除不存在的节点
        root = solution.delete(root, 100);
        System.out.println("\n测试5：");
        inorder.inorderTraversal(root);

        // 测试6：删除单个节点
        TreeNode root2 = new TreeNode(1);
        root2 = solution.delete(root2, 1);
        System.out.println("\n测试6：" + (root2 == null));

        // 测试7：删除空树
        TreeNode root3 = solution.delete(null, 5);
        System.out.println("测试7：" + (root3 == null));
    }
}
