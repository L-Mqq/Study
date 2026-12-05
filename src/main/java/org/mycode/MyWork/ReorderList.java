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

    //我的思路 使用栈 时间复杂度为 O(n)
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


    //文档思路
    public LinkNode recorderListTest(LinkNode head){
        if (head == null || head.next == null || head.next.next == null){
            return head;
        }

        //找出中点
        LinkNode slow = head;
        LinkNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        //反转链表
        LinkNode secondHead = reverseList(slow.next);

        //断开后半部分
        slow.next = null;


        //合并链表
        LinkNode cur1 = head;
        LinkNode cur2 = secondHead;
        while (cur2 != null) {
            LinkNode cur1Temp = cur1.next;
            LinkNode cur2Temp = cur2.next;
            cur1.next = cur2;
            cur2.next = cur1Temp;
            cur1 = cur1Temp;
            cur2 = cur2Temp;
        }
        return head;
    }

    private LinkNode reverseList(LinkNode secondHalf){
        LinkNode pre = null;
        LinkNode p = secondHalf;
        while (p != null){
            LinkNode next = p.next;
            p.next = pre;
            pre = p;
            p = next;
        }
        return pre;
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
        link.recorderListTest(test1);
        link.printList(test1);
        System.out.println("");

        // 测试2：偶数个节点
        LinkNode test2 = link.createList(
                new int[]{1, 2, 3, 4, 5, 6}
        );
        link.recorderListTest(test2);
        link.printList(test2);
        System.out.println("");

        // 测试3：三个节点
        LinkNode test3 = link.createList(
                new int[]{1, 2, 3}
        );
        link.recorderListTest(test3);
        link.printList(test3);
        System.out.println("");

        // 测试4：两个节点
        LinkNode test4 = link.createList(
                new int[]{1, 2}
        );
        link.recorderListTest(test4);
        link.printList(test4);
        System.out.println("");

        // 测试5：空链表
        LinkNode test5 = null;
        link.recorderListTest(test5);
        link.printList(test5);
        System.out.println("");
    }
}
