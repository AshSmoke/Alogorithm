package Hot200;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Parttion {
    public boolean[][] dp;
    public List<List<String>> lists=new ArrayList<>();
    public List<String> ans=new ArrayList<>();
    public int n;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Parttion p = new Parttion();
        List<List<String>> partition = p.partition(s);
        partition.forEach(list -> {list.forEach(System.out::println);});
    }
    public List<List<String>> partition(String s){
        n=s.length();
        dp=new boolean[n][n];
        for (boolean[] booleans : dp) {
            Arrays.fill(booleans, true);
        }
        for(int i=n-1;i>=0;i--){
            for(int j=i+1;j<n;j++){
                dp[i][j]=(s.charAt(i)==s.charAt(j))&&dp[i+1][j-1];
            }
        }
        dfs(s,0);
        return lists;
    }
    private void  dfs(String s,int index){
        if(index==n){
            lists.add(new ArrayList<String>(ans));
            return;
        }
        for(int i=index;i<n;i++){
            if(dp[index][i]){
                ans.add(s.substring(index,i+1));
                dfs(s,i+1);
                ans.remove(ans.size()-1);
            }
        }
    }
}
