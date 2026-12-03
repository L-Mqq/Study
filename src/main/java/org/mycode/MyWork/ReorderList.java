package org.mycode.MyWork;

import java.util.Stack;

public class ReorderList {
    class LinkNode {
        int data;
        LinkNode next;

        public LinkNode(int data) {
            this.data = data;
        }
    }

        public LinkNode reorderList(LinkNode head) {
            if (head == null || head.next == null || head.next.next == null) {
                return head;
            }
            Stack<LinkNode> stack = new Stack<>();
            LinkNode cur = head;
            while (cur != null) {
                stack.push(cur);
                cur = cur.next;
            }

            int num = (stack.size() - 1) / 2;
            LinkNode preNode = head;
            for (int i= 0;i < num;i++){
                //插入结点
                LinkNode insertNode = stack.pop();
                LinkNode nextNode = preNode.next;
                preNode.next = insertNode;
                insertNode.next = nextNode;
                preNode = preNode.next.next;
            }

            //断开插入后的节点
            stack.peek().next = null;
            return head;
        }
    private LinkNode createList(int[] arr) {
        if (arr == null || arr.length == 0){
            return null;
        }

        LinkNode head = new LinkNode(arr[0]);
        LinkNode cur = head;
        for (int i = 1;i < arr.length;i++){
            LinkNode newNode = new LinkNode(arr[i]);
            cur.next = newNode;
            cur = newNode;
        }
        return head;
    }

    public void  printList(LinkNode head){
        while (head != null){
            System.out.print(head.data + "->");
            head = head.next;
        }
    }

    public static void main(String[] args) {
        ReorderList link = new ReorderList();
        // 测试1：奇数个节点
        LinkNode test1 = link.createList(
                new int[]{1, 2, 3, 4, 5}
        );
        link.reorderList(test1);
        link.printList(test1);
        System.out.println("");

        // 测试2：偶数个节点
        LinkNode test2 = link.createList(
                new int[]{1, 2, 3, 4, 5, 6}
        );
        link.reorderList(test2);
        link.printList(test2);
        System.out.println("");

        // 测试3：三个节点
        LinkNode test3 = link.createList(
                new int[]{1, 2, 3}
        );
        link.reorderList(test3);
        link.printList(test3);
        System.out.println("");

        // 测试4：两个节点
        LinkNode test4 = link.createList(
                new int[]{1, 2}
        );
        link.reorderList(test4);
        link.printList(test4);
        System.out.println("");

        // 测试5：空链表
        LinkNode test5 = null;
        link.reorderList(test5);
        link.printList(test5);
        System.out.println("");
    }
}
