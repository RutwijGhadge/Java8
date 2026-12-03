package LRUCache;

import java.awt.*;
import java.util.HashMap;

public class LRUCache {

    private static class Node{
        int key;
        int val;
        Node prev;
        Node next;

        public Node(int key,int val){
            this.key=key;
            this.val=val;
        }
    }

    private final int capacity;
    private final HashMap<Integer,Node>hm;
    private final Node head;
    private final Node tail;


    public LRUCache(int capacity){
        this.capacity=capacity;
        hm = new HashMap<>();
        head = new Node(-1,-1);
        tail = new Node(-1,-1);

        head.next = tail;
        tail.prev = head;
    }

    public void removeNode(Node node){
        Node nodePrev = node.prev;
        Node nodeNext = node.next;

        nodePrev.next = nodeNext;
        nodeNext.prev = nodePrev;
    }

    //always adding to a 1st position of Array
    public void addNode(Node node){
        Node nodeNext = head.next;

        node.next = nodeNext;
        head.next = node;

        nodeNext.prev = node;
        node.prev = head;
    }

    public void moveToFirstPosition(Node node){
        removeNode(node);
        addNode(node);
    }

    public int get(int key){
        if(!hm.containsKey(key))
            return -1;

        Node node = hm.get(key);
        moveToFirstPosition(node);
        return node.key;
    }

    //check the capacity first -> check if key already exists : if yes - update the Value
    public void put(int key,int val){
        if(capacity <= 0) {
            return;
        }

        //if exists already : update value and move to 1st position
         if(hm.containsKey(key)){
            Node node = hm.get(key);  //retrieve the node from map and update the value
            node.val = val;
            moveToFirstPosition(node); // this method will remove from last position and add it to the 1st
            return;
         }

        //if not exists : add it in hashmap and move to 1st position
            Node node = new Node(key,val);
            hm.put(key,node);
            addNode(node);

        //if map size > capacity : need to flush the last element from cache
            if(hm.size() > capacity) {
                Node nodeFlush = tail.prev;
                removeNode(nodeFlush);
                hm.remove(nodeFlush.key);
            }
    }


    public void printCache(){
        Node currentNode = head.next;
        System.out.println("Cache:");
        while(currentNode != tail){
            System.out.print(" " + currentNode.key + " : " + currentNode.val + " - ");
            currentNode = currentNode.next;
        }
        System.out.println(" ");
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(3);
        cache.put(1, 100);
        cache.put(2, 200);
        cache.put(3, 300);

        cache.printCache();

        System.out.println("Get 1: " + cache.get(1));

        cache.printCache();

        cache.put(4, 400);

        cache.printCache();


    }
}
