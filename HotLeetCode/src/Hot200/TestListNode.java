package Hot200;

public class TestListNode {
    public static void main(String[] args) {
        ListNode node = new ListNode(1);
        ListNode node1 = new ListNode(2);
        ListNode node2 = new ListNode(3);
        ListNode node3 = new ListNode(4);
        ListNode node4 = new ListNode(5);
        node.next=node1;
        node1.next=node2;
        node2.next=node3;
        node3.next=node4;
//        while (node!=null){
//            System.out.print(node.val);
//            node=node.next;
//        }
//        Solution solution=new Solution();
//        ListNode nodetrail=solution.reverseList(node);
//        System.out.println(nodetrail.val);
        Optimize optimize=new Optimize();
        ListNode listNode = optimize.reverseKGroup(node, 2);
        while(listNode!=null){
            System.out.println(listNode.val);
            listNode=listNode.next;
        }
    }


}
