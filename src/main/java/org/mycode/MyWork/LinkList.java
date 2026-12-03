package org.mycode.MyWork;

public class LinkList {
    static class LinkNode{
        int data;
        LinkNode next;
        public LinkNode(int data){
            this.data = data;
        }
    }

    //反转链表
    public LinkNode reverseLink(LinkNode head){
        if (head == null){
            return null;
        }
        LinkNode pre = null;
        LinkNode p = head;
        while (p != null){
            LinkNode next = p.next;
            p.next = pre;
            pre = p;
            p = next;
        }
        return pre;
    }


    //定位中间节点
    public LinkNode middleNode(LinkNode head){
        if (head == null){
            return null;
        }

        LinkNode slow = head;
        LinkNode fast = head;
        while (fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    //合并链表
    public LinkNode mergeTwoLists(LinkNode head1,LinkNode head2){
        if (head1 == null){
            return head2;
        }
        if (head2 == null){
            return head1;
        }

        LinkNode dummyNode = new LinkNode(0);
        LinkNode cur = dummyNode;
        LinkNode cur1 = head1;
        LinkNode cur2 = head2;

        while (cur1 != null && cur2 != null){
            if (cur1.data <= cur2.data){
                cur.next = cur1;
                cur = cur1;
                cur1 = cur1.next;
            }else {
                cur.next = cur2;
                cur = cur2;
                cur2 = cur2.next;
            }
        }

        if (cur1 != null){
            cur.next = cur1;
        }

        if (cur2 != null){
            cur.next = cur2;
        }

        return dummyNode.next;
    }

    public void  printList(LinkNode head){
        while (head != null){
            System.out.print(head.data + "->");
            head = head.next;
        }
    }

    public LinkNode createList(int[] arr){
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

    public static void main(String[] args) {
        LinkList link = new LinkList();

        LinkNode test1 = link.createList(new int[]{1, 2, 3, 4, 5, 6});
        link.printList(test1);
        System.out.println("");

//        反转
//        System.out.println("");
//        link.printList(link.reverseLink(test1));

//        中点
//        System.out.println("");
//        System.out.println(link.middleNode(test1).data);

//        合并链表
//        // 测试1：普通合并
//        LinkNode list1 = link.createList(new int[]{1, 2, 4});
//        LinkNode list2 = link.createList(new int[]{1, 3, 4});
//
//        LinkNode result = link.mergeTwoLists(list1, list2);
//        link.printList(result);
//        System.out.println("");
//
//        // 测试2：交替合并
//        LinkNode list3 = link.createList(new int[]{1, 3, 5});
//        LinkNode list4 = link.createList(new int[]{2, 4, 6});
//
//        result = link.mergeTwoLists(list3, list4);
//        link.printList(result);
//        System.out.println("");
//
//        // 测试3：一个链表为空
//        LinkNode list5 = null;
//        LinkNode list6 = link.createList(new int[]{1, 2, 3});
//
//        result = link.mergeTwoLists(list5, list6);
//        link.printList(result);
//        System.out.println("");
//
//        // 测试4：两个链表都为空
//        result = link.mergeTwoLists(null, null);
//        link.printList(result);


    }
}
