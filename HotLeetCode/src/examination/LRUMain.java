package examination;



import java.util.HashMap;
import java.util.Scanner;

public class LRUMain {

    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int capacity=in.nextInt();
        LRUCache lruCache = new LRUCache(capacity);
        while (in.hasNext()){
            String s= in.nextLine();
            switch (s) {
                case "put":lruCache.put(1,1);
            }
        }

    }
}
class LRUCache {
    private class Node{
        int key,value;
        Node pre,next;
        Node(int key,int value){
            this.key=key;
            this.value=value;
        }
    }
    private final Node head=new Node(0,0);
    private final HashMap<Integer, Node> map=new HashMap<>();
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
