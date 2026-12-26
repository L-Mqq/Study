package org.mycode.BinaryTree;

import javax.sound.midi.MidiFileFormat;
import javax.swing.table.TableRowSorter;

public class LowestCommonAncestor {

    public TreeNode lowestCommonAncestor(TreeNode root,TreeNode p,TreeNode q){
        if (root == null || p == null ||q == null){
            return null;
        }

        return findLowestCommonAncestor(root,p,q);
    }


    //时间复杂度 O(n)
    //空间复杂度 O(h) 最坏O(n)
    private TreeNode findLowestCommonAncestor(TreeNode root,TreeNode p,TreeNode q){

        if (root == null || root == p ||root == q){
            return root;
        }

        TreeNode left = findLowestCommonAncestor(root.left,p,q);
        TreeNode right = findLowestCommonAncestor(root.right,p,q);

        if (left != null && right != null) {
            return root;
        } else if (left != null) {
            return left;
        }else {
            return right;
        }
    }

    public TreeNode myLowestCommonAncestor(TreeNode root,TreeNode p,TreeNode q){
        if (root == null || p == null || q == null){
            return null;
        }

        return findMyLowestCommonAncestor(root,p,q);
    }

    private TreeNode findMyLowestCommonAncestor(TreeNode root,TreeNode p,TreeNode q){
         if (root == null ||root == p || root == q){
             return root;
         }

         //本身为p或q 返回本身
        //左右递归后为空 返回null
        //其中一个递归后为空 返回另一个
        //两个递归后都不为空 返回root

        TreeNode left = findLowestCommonAncestor(root.left,p,q);
         TreeNode right = findLowestCommonAncestor(root.right,p,q);

         if (left == null && right == null){
             return null;
         } else if (left == null || right == null) {
             return left == null ? right : left;
         }else {
             return root;
         }
    }



    public static void main(String[] args) {
        System.out.println("hel");

        LowestCommonAncestor solution = new LowestCommonAncestor();

        // 构建二叉树
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(5);
        root.right = new TreeNode(1);
        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);
        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);
        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);

        // 测试1：分别位于左右子树
        System.out.println("测试1：" +
                solution.myLowestCommonAncestor(
                        root, root.left, root.right).data);

        // 测试2：一个节点是另一个节点的祖先
        System.out.println("测试2：" +
                solution.myLowestCommonAncestor(
                        root, root.left, root.left.right.right).data);

        // 测试3：两个节点拥有相同的父节点
        System.out.println("测试3：" +
                solution.myLowestCommonAncestor(
                        root, root.left.right.left, root.left.right.right).data);

        // 测试4：两个节点位于同一侧子树
        System.out.println("测试4：" +
                solution.myLowestCommonAncestor(
                        root, root.left.left, root.left.right.right).data);

        // 测试5：两个节点位于右子树
        System.out.println("测试5：" +
                solution.myLowestCommonAncestor(
                        root, root.right.left, root.right.right).data);

        // 测试6：其中一个节点是根节点
        System.out.println("测试6：" +
                solution.myLowestCommonAncestor(
                        root, root, root.left.left).data);
    }
}
