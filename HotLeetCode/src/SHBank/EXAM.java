package SHBank;

import sun.awt.geom.AreaOp;

import java.util.*;

public class EXAM {
    //
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sumNums = sumNums(a, b);
        System.out.println(sumNums);
    }
    public static int sumNums(int a,int b){
        int[] getdigit = getdigit(a);
        int lenMax=getdigit.length-b+1;
        int sum=0;
        for(int i=0;i<lenMax;i++){
            sum=sum*10+getdigit[i];
        }
        for(int j=lenMax;j<getdigit.length;j++){
            sum+=getdigit[j];
        }
        return sum;
    }
    public static int[] getdigit(int n){
        List<Integer> list=new LinkedList<>();
        while(n>0){
            list.add(n%10);
            n=n/10;
        }
        return list.stream().sorted((o1, o2) -> o2-o1).mapToInt(x->x).toArray();
    }
}
