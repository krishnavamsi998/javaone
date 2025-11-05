package google.googleSDESheet;

import java.util.HashMap;

/*
https://leetcode.com/problems/lru-cache/description/
 */
class LRUCache {

    class Node {
        Node prev, next;
        int key, val;
        Node() {}
        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }
    private Node head, tail;
    private HashMap<Integer, Node> nodeCache = new HashMap<>();
    int capacity;
    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.head = new Node(-1,-1);
        this.tail = new Node(-1,-1);
        head.next = tail;
        tail.prev = head;
    }

    private Node addNode(Node node) {
        node.next = head.next;
        head.next.prev = node;
        node.prev = head;
        head.next = node;
        return node;
    }

    private Node removeNode(Node node) {
        Node next = node.next;
        Node prev = node.prev;
        next.prev = prev;
        prev.next = next;

        return node;
    }

    private void moveToFront(Node node) {
        removeNode(node);
        addNode(node);
    }
    private void evictLRU() {
        Node node = removeNode(tail.prev);
        nodeCache.remove(node.key);
    }

    public int get(int key) {
        if(nodeCache.containsKey(key)) {
            Node node = nodeCache.get(key);
            moveToFront(node);
            return node.val;
        } else {
            return -1;
        }
    }

    public void put(int key, int value) {
        if(nodeCache.containsKey(key)) {
            Node node = nodeCache.get(key);
            node.val = value;
            moveToFront(node);
        } else {
            if(nodeCache.size() == capacity)evictLRU();
            Node node = new Node(key, value);
            addNode(node);
            nodeCache.put(key, node);
        }
    }
}
