package org.mycode.MyWork;

import java.beans.PropertyEditorManager;
import java.util.HashMap;
import java.util.Map;

public class LRUCache {
    class Node{
        int key;
        int value;
        Node pre;
        Node next;
        public Node(int key,int value){
            this.key = key;
            this.value = value;
        }
    }

    int capacity;
    Map<Integer,Node> map;
    Node dummmyHead;
    Node dummyTail;

    public LRUCache(int capacity){
        this.capacity = capacity;
        map = new HashMap<>();
        dummmyHead = new Node(0,0);
        dummyTail = new Node(0,0);
        dummmyHead.next = dummyTail;
        dummyTail.pre = dummmyHead;
    }

    public Integer get(int key){
        if (!map.containsKey(key)){
             return -1;
        }

        Node updateNode = map.get(key);
        remove(updateNode);
        updateHead(updateNode);

        return updateNode.value;
    }

    public void put(int key,int value){
        if(map.containsKey(key)){
            map.get(key).value = value;
            Node node = map.get(key);
            remove(node);
            updateHead(node);
        }
        Node newNode = new Node(key,value);
        map.put(key,newNode);
        if (map.size() > capacity){
            map.remove(dummyTail.pre.key);
            remove(dummyTail.pre);
        }
        updateHead(newNode);
    }

    private void remove(Node node){
        node.next.pre = node.pre;
        node.pre.next = node.next;
    }

    private void updateHead(Node node){
        node.next = dummmyHead.next;
        dummmyHead.next.pre = node;
        dummmyHead.next = node;
        node.pre = dummmyHead;
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);

        cache.put(1, 10);
        cache.put(2, 20);

        System.out.println(cache.get(1)); // 10

        cache.put(3, 30);

        System.out.println(cache.get(2)); // -1
        System.out.println(cache.get(3)); // 30

        cache.put(1, 100);

        System.out.println(cache.get(1)); // 100

        cache.put(4, 40);

        System.out.println(cache.get(3)); // -1
        System.out.println(cache.get(1)); // 100
        System.out.println(cache.get(4)); // 40
    }
}
