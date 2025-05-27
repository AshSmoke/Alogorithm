import java.util.Objects;

public class SegmentTree {
    public static int MAXN=100007;
    public Node[] tree=new Node[MAXN];
    public int[] nums;
    public void build(int now,int left,int right){
        tree[now].left=left;
        tree[now].right=right;
        if(left==right){
            tree[now].sum=nums[left];
            return;
        }
        int mid=left+right>>1;
        build(now<<1,left,mid);
        build(now<<1|1,mid+1,right);
    }
    public int search(int now,int left,int right){
        if(tree[now].left>=left&&tree[now].right<=right){
            return tree[now].sum;
        }
        if(tree[now].right<left||tree[now].left>right){
            return 0;
        }
        int res=0;
        if(tree[now<<1].right>=left){
            res+=search(now<<1,left,right);
        }
        if(tree[now<<1|1].left<=right){
            res+=search(now<<1|1,left,right);
        }
        return res;
    }
    
}
class Node{
    int left;
    int right;
    int sum;

    public Node(int left, int right, int sum) {
        this.left = left;
        this.right = right;
        this.sum = sum;
    }

    public Node() {
    }

    public int getLeft() {
        return left;
    }

    public void setLeft(int left) {
        this.left = left;
    }

    public int getRight() {
        return right;
    }

    public void setRight(int right) {
        this.right = right;
    }

    public int getSum() {
        return sum;
    }

    public void setSum(int sum) {
        this.sum = sum;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Node node = (Node) o;
        return left == node.left && right == node.right && sum == node.sum;
    }

    @Override
    public int hashCode() {
        return Objects.hash(left, right, sum);
    }

    @Override
    public String toString() {
        return "Node{" +
                "left=" + left +
                ", right=" + right +
                ", sum=" + sum +
                '}';
    }
}