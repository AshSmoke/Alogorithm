package Hot200;
/**
 *
 146. LRU 缓存
 */

import java.util.HashMap;

/**
 * todo： 字节面试要求 带过期时间，线程安全
 * 拓展讲法 先讲一遍LinkedHashMap 然后用LinkedHashMap实现
 */
import java.util.HashMap;

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
public class LRUCache {
    private class Node{
        int key,value;
        Node pre,next;
        Node(int key,int value){
            this.key=key;
            this.value=value;
        }
    }
    private final Node head=new Node(0,0);
    private final HashMap<Integer,Node> map=new HashMap<>();
    private final int capacity;
    public LRUCache(int capacity) {
        this.capacity=capacity;
        head.pre=head;
        head.next=head;
    }

    public int get(int key) {
        Node node = getNode(key);
        return node!=null?node.value:-1;
    }

    public void put(int key, int value) {
        Node node=getNode(key);
        if(node!=null){
            node.value=value;
            return;
        }
        Node newNode = new Node(key, value);
        map.put(key,newNode);
        addToFirst(newNode);
        if(map.size()>capacity){
            Node back=head.pre;
            map.remove(back.key);
            remove(back);
        }
    }
    private Node getNode(int key){
        if(!map.containsKey(key)){
            return null;
        }
        Node node = map.get(key);
        remove(node);
        addToFirst(node);
        return node;
    }
    private void remove(Node node){
        node.next.pre=node.pre;
        node.pre.next=node.next;
    }
    private void addToFirst(Node node){
        node.next=head.next;
        node.pre=head;
        head.next.pre=node;
        head.next=node;
    }
}
