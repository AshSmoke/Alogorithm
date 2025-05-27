package Hot200;

import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static Long minCount(Long n,Long m,Long w2,Long w3){
        if(n>=m){
            return 0L;
        }
        BigInteger bigN=BigInteger.valueOf(n);
        BigInteger bigM=BigInteger.valueOf(m);
        Long i_max=0L;
        Long current=n;
        while (n<m){
            current=current*2L;
            i_max++;
        }
        Long min_Cost=Long.MAX_VALUE;
        for(int i=0;i<=i_max;i++){
            Long currentI=n;
            for(int k=0;k<i;k++){
                n*=2;
            }
            if(currentI.compareTo(m)>=0){
                Long cost=i*w2;
                if(cost<min_Cost){
                    min_Cost=cost;
                }
            }else {
                int j=0;
                Long cost=i*w2+j*w3;
                if(cost<min_Cost){
                    min_Cost=cost;
                }
            }
        }
        return min_Cost;
    }
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int t=in.nextInt();
        while (t>0){
            t--;
            Long n=in.nextLong();
            Long m=in.nextLong();
            Long w2=in.nextLong();
            Long w3=in.nextLong();
            System.out.println(minCount(n, m, w2, w3));
        }
    }
}
