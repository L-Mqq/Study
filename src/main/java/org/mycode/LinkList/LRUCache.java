package org.mycode.LinkList;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {
    class ListNode{
        int key;
        int value;
        ListNode pre;
        ListNode next;
        public ListNode(int key,int value){
            this.key = key;
            this.value = value;
        }
    }

    private int capacity;
    private Map<Integer,ListNode> map;
    private ListNode dummyHead;
    private ListNode dummyTail;

    //初始化LRU缓存 构造方法不能有返回值
    public LRUCache(int capacity){
        this.capacity = capacity;
        map = new HashMap<>();
        dummyHead = new ListNode(0,0);
        dummyTail = new ListNode(0,0);
        dummyHead.next = dummyTail;
        dummyTail.pre = dummyHead;
    }

    //添加元素
    public void put(int key,int value){
        if (!map.containsKey(key)){
            //没有这个key
            ListNode listNode = new ListNode(key,value);

            map.put(key,listNode);
            updateHead(listNode);

            //判断capacity！！！ 要添加新节点之后判断会不会超出capacity
            if (map.size() > capacity){
                map.remove(dummyTail.pre.key);
                removeNode(dummyTail.pre);
            }
        }else {
            ListNode listNode = map.get(key);
            listNode.value = value;
            removeNode(listNode);
            updateHead(listNode);
        }


    }

    public int get(int key){
        if (!map.containsKey(key)){
            return -1;
        }
        ListNode listNode = map.get(key);
        removeNode(listNode);
        updateHead(listNode);
        return listNode.value;
    }

    //拿出这个结点
    private void removeNode(ListNode listNode){
        listNode.next.pre = listNode.pre;
        listNode.pre.next = listNode.next;
    }
    //放在头结点
    private void updateHead(ListNode listNode){
        listNode.next = dummyHead.next;
        dummyHead.next.pre = listNode;
        listNode.pre = dummyHead;
        dummyHead.next = listNode;
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);
        cache.put(1,20);
        cache.put(2,30);  //1,2

        System.out.println(cache.get(1));

        cache.put(3,30);//3,1

        System.out.println(cache.get(2));  //-1
        System.out.println(cache.get(1));  //20
        System.out.println(cache.get(3));  //30

        cache.put(4,40); //4,3

        System.out.println(cache.get(1)); //-1
        System.out.println(cache.get(3)); //30
        System.out.println(cache.get(4)); //40


    }

}
