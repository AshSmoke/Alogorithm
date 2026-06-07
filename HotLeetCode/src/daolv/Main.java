package daolv;

import java.util.*;

public class Main {

    public static int solve(int n, int m){
        int count = 0;
        // n==m
        if(n==m){
            return n;
        }
        while(n!=m){
            int dis=Math.abs(n-m);
            if(dis<=Math.min(n,m)){
                n--;
                m--;
                count++;
            }else {

            }
        }
        return 0;
    }

    /**
     * 冒泡排序
     * @param list
     */
    public static void sortArray(ArrayList<Integer> list){
        for(int i=0;i<list.size();i++){
            for(int j=i+1;j<list.size();j++){
                if(list.get(i)>list.get(j)){
                    Collections.swap(list,i,j);
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for (int i=0;i<n;i++){
            list.add(sc.nextInt());
        }
        sortArray(list);
        list.forEach(System.out::println);
    }
}
