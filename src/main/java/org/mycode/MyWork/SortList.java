package org.mycode.MyWork;

public class SortList {
    class LinkNode{
        int data;
        LinkNode next;
        public LinkNode(int data){
            this.data = data;
        }
    }

//    注意问题 !!!!
//    拆分时没有把拆分节点与原链表断开
//    结点移动的时机判断
//    修改结点的指向 vs 修改结点的连接关系

    //单索引递增 双索引递减
    public LinkNode sortLinkList(LinkNode head){
        if (head == null){
            return null;
        }

        //分离单双索引
        //pre是奇数 p是偶数
        LinkNode pre = head;
        LinkNode p = pre.next;
        LinkNode secondHalf  = new LinkNode(0);
        LinkNode cur = secondHalf;
        while (pre != null && p != null){
            //取出偶结点放到第二个链表
            cur.next = p;
            cur = cur.next;

            //移除原链表中的偶结点
            pre.next = p.next;
            pre = pre.next;
            p.next = null;
            if (pre != null){
                p = pre.next;
            }
        }

        //反转链表
        LinkNode secondHead = reverseList(secondHalf.next);

        //合并链表
        LinkNode cur1 = head;
        LinkNode cur2 = secondHead;
        LinkNode dummyNode = new LinkNode(0);
        LinkNode curNode = dummyNode;
        while (cur1 != null && cur2 != null){
            if (cur1.data <= cur2.data){
                curNode.next = cur1;
                cur1 = cur1.next;
            }else {
                curNode.next = cur2;
                cur2 = cur2.next;
            }
            curNode = curNode.next;
        }

        if (cur1 != null){
            curNode.next = cur1;
        }
        if (cur2 != null){
            curNode.next = cur2;
        }
        return dummyNode.next;
    }


    private LinkNode reverseList(LinkNode head){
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

    private LinkNode createList(int[] arr) {
        if (arr == null || arr.length == 0){
            return null;
        }

        LinkNode head =new LinkNode(arr[0]);
        LinkNode cur = head;
        for (int i = 1;i < arr.length;i++){
            LinkNode newNode =new LinkNode(arr[i]);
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
        SortList sortList = new SortList();

        int[][] tests = {
                {1, 6, 3, 4, 5, 2},
                {1, 8, 3, 6},
                {2, 9, 4, 7, 6},
                {1, 12, 3, 10, 5, 8, 7, 6},
                {-5, 10, 0, 8, 4, 3},
                {1},
                {2, 1},
                {1, 3, 2},
                {1, 5, 3, 4, 6}
        };

        for (int[] arr : tests) {
            LinkNode head = sortList.createList(arr);

            head = sortList.sortLinkList(head);

            sortList.printList(head);
            System.out.println();
        }
    }
}
