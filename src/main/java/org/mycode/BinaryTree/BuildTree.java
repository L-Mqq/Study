package org.mycode.BinaryTree;

import java.util.HashMap;
import java.util.Map;

public class BuildTree {

    //时间复杂度 O(n)
    //空间复杂度 O(n)
    public TreeNode buildTree(int[] preorder,int[] inorder) {
        if (preorder == null || inorder == null || preorder.length != inorder.length) {
            return null;
        }
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i],i);
        }

        TreeNode root = buildTreeHelper(preorder,inorder,0,preorder.length - 1,0,inorder.length - 1,map);

        return root;
    }

    /*  - 先序确定根节点。
        - 中序划分左右子树。
        - 利用左子树的节点数量划分先序区间。
        - 递归返回构建好的子树根节点。*/
    private TreeNode buildTreeHelper(int[] preorder,int[] inorder,int preStart,int preEnd,int inStart,int inEnd,Map<Integer,Integer> map){
        if (preStart > preEnd || inStart > inEnd){
            return null;
        }

        TreeNode root = new TreeNode(preorder[preStart]);
        int i = map.get(preorder[preStart]);

        root.left = buildTreeHelper(preorder,inorder,preStart + 1,i - inStart + preStart,inStart,i -1 ,map);
        root.right = buildTreeHelper(preorder,inorder,i - inStart + preStart + 1,preEnd,i + 1,inEnd,map);

        return root;
    }

    public TreeNode myBuildTree(int[] preorder,int[] inorder){
        if (preorder == null || inorder == null || preorder.length != inorder.length){
            return null;
        }

        Map<Integer,Integer> map = new HashMap<>();

        for (int i = 0; i < inorder.length;i++){
            map.put(inorder[i],i);
        }

        return myBuildTreeHelper(preorder,inorder,0,preorder.length - 1,0,inorder.length - 1,map);
    }


    private TreeNode myBuildTreeHelper(int[] preorder,int[] inorder,int preStart,int preEnd,int inStart,int inEnd,Map<Integer,Integer> map){
        if (preStart > preEnd || inStart > inEnd){
            return null;
        }

        //找到每一层的根节点
        TreeNode root = new TreeNode(preorder[preStart]);
        int i = map.get(preorder[preStart]);
        //划分区间
        //对于每一层都是递归进行构建 主要是判断区间范围
        root.left = myBuildTreeHelper(preorder,inorder,preStart + 1,i - inStart + preStart,inStart,i - 1,map);
        root.right = myBuildTreeHelper(preorder,inorder,i - inStart + preStart + 1,preEnd,i + 1,inEnd,map);

        return root;
    }

    public static void main(String[] args) {
        System.out.println("build Tree");

        BuildTree solution = new BuildTree();
        LevelOrder levelOrder = new LevelOrder();

        // 测试1：普通二叉树
        int[] pre1 = {3, 9, 20, 15, 7};
        int[] in1 = {9, 3, 15, 20, 7};

        // 测试2：只有左子树
        int[] pre2 = {1, 2, 3};
        int[] in2 = {3, 2, 1};

        // 测试3：只有右子树
        int[] pre3 = {1, 2, 3};
        int[] in3 = {1, 2, 3};

        // 测试4：满二叉树
        int[] pre4 = {1, 2, 4, 5, 3, 6, 7};
        int[] in4 = {4, 2, 5, 1, 6, 3, 7};

        // 测试5：单个节点
        int[] pre5 = {1};
        int[] in5 = {1};

        // 测试6：空树
        int[] pre6 = {};
        int[] in6 = {};

        System.out.println("测试1：");
        levelOrder.levelOrder(solution.myBuildTree(pre1, in1));

        System.out.println("\n测试2：");
        levelOrder.levelOrder(solution.myBuildTree(pre2, in2));

        System.out.println("\n测试3：");
        levelOrder.levelOrder(solution.myBuildTree(pre3, in3));

        System.out.println("\n测试4：");
        levelOrder.levelOrder(solution.myBuildTree(pre4, in4));

        System.out.println("\n测试5：");
        levelOrder.levelOrder(solution.myBuildTree(pre5, in5));

        System.out.println("\n测试6：");
        levelOrder.levelOrder(solution.myBuildTree(pre6, in6));
    }
}
