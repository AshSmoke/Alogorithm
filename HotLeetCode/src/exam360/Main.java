package exam360;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int T=Integer.parseInt(sc.nextLine().trim());
        System.out.println(T);
        while(T-->0){
            String str=sc.nextLine().trim();
            String[] parts = str.split(" ");
            String[] f1 = parts[0].split("/");
            String[] f2 = parts[1].split("/");
            String A = f1[0],B=f1[1];
            String C = f2[0],D=f2[1];
            List<Character> delA = new ArrayList<>();
            List<Character> delB = new ArrayList<>();

            boolean b1 = isSub(A,C,delA);
            boolean b2 = isSub(B,D,delB);

            if(b1&&b2&&delA.equals(delB)){
                System.out.println("Yes");
            }else{
                System.out.println("No");
            }

        }
    }

    static boolean isSub(String s, String t, List<Character>deletion){
        int i = 0,j=0;
        while(i<s.length()&&j<t.length()){
            if (s.charAt(i)==t.charAt(j)){
                i++;
                j++;
            }else{
                deletion.add(s.charAt(i));
                i++;
            }
        }
        if(j<t.length()){
            return false;
        }
        while(i<s.length()){
            deletion.add(s.charAt(i));
            i++;
        }
        return j ==t.length();
    }
}
