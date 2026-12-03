package org.mycode.MyWork;

public class CircleLinkList {
    class LinkNode {
        int data;
        LinkNode next;

        public LinkNode(int data) {
            this.data = data;
        }
    }

    //判断是否有环
    public boolean hasCircle(LinkNode head){
        if (head == null){
            return false;
        }

        LinkNode slow = head;
        LinkNode fast = head;
        while (fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast){
                return true;
            }
        }
        return false;
    }

    //找出环的入口
    public LinkNode circleEntrance(LinkNode head){
        if (head == null){
            return null;
        }

        LinkNode slow = head;
        LinkNode fast = head;
        while (fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast){
                LinkNode entranceNode = head;
                while (entranceNode != slow){
                    entranceNode = entranceNode.next;
                    slow = slow.next;
                }
                return entranceNode;

            }
        }
        return null;
    }

    //环的长度
    public int circleLength(LinkNode head){
        if (head == null){
            return 0;
        }

        LinkNode slow = head;
        LinkNode fast = head;
        while (fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast){
                //找环的入口
                LinkNode entranceNode = head;
                while (entranceNode != slow){
                    entranceNode = entranceNode.next;
                    slow = slow.next;
                }

                //确定环的长度
                int length = 1;
                slow = slow.next;
                while (entranceNode != slow){
                    slow = slow.next;
                    length++;
                }
                return length;
            }
        }
        return 0;
    }


    //构造有环链表
    public LinkNode createCycleList(int[] arr, int pos) {
        if (arr == null || arr.length == 0) {
            return null;
        }

        LinkNode head = createList(arr);

        if (pos < 0 || pos >= arr.length) {
            return head;
        }

        LinkNode cur = head;
        LinkNode cycleEntry = null;
        LinkNode tail = null;

        int index = 0;

        while (cur != null) {
            if (index == pos) {
                cycleEntry = cur;
            }

            tail = cur;
            cur = cur.next;
            index++;
        }

        tail.next = cycleEntry;

        return head;
    }

    private LinkNode createList(int[] arr) {
        if (arr == null || arr.length == 0){
            return null;
        }

       LinkNode head = new LinkNode(arr[0]);
        LinkNode cur = head;
        for (int i = 1;i < arr.length;i++){
            LinkNode newNode = new  LinkNode(arr[i]);
            cur.next = newNode;
            cur = newNode;
        }
        return head;
    }

    public static void main(String[] args) {
        CircleLinkList circleLinkList = new CircleLinkList();

        LinkNode head = circleLinkList.createCycleList(
                new int[]{1, 2, 3, 4, 5}, 2
        );

        System.out.println(circleLinkList.hasCircle(head));
        // true

        System.out.println(circleLinkList.circleEntrance(head).data);
        // 3

        System.out.println(circleLinkList.circleLength(head));
        // 3
    }

}
