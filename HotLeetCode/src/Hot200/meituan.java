package Hot200;

import java.util.*;

public class meituan {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int t=in.nextInt();
//        while (t>0){
//            t--;
//            int n=in.nextInt();
//            int m=in.nextInt();
//            int w2=in.nextInt();
//            int w3=in.nextInt();
//            int ans=0;
//            if(w2>=w3){
//                ans+=m/n;
//            }else {
//
//            }
//            System.out.println(ans);
//        }
        System.out.println(isBeauty(t));
    }
    public static List<Integer> getPrime(int n){
        boolean[] isPrime=new boolean[n+1];
        HashSet<Integer> set=new HashSet<>();
        Arrays.fill(isPrime,true);
        isPrime[0]=isPrime[1]=false;
        for(int i=2;i*i<=n;i++){
            if(isPrime[i]){
                for(int j=i*i;j<=n;j+=i){
                    if(j%i==0&&i*i>=j){
                        set.add(j);
                    }
                    isPrime[j]=false;
                }
            }
        }
        List<Integer> primes=new ArrayList<>();
        for(int i=2;i<=n;i++){
            if(isPrime[i]){
                primes.add(i);
            }
        }
        System.out.println(set.size()+primes.size());
        return primes;
    }
    public static int isBeauty(int n){
        List<Integer> prime = getPrime(n);
        int ans=0;
        for(int i=2;i<=n;i++){
            for (Integer num : prime) {
                if(i%num==0&&num*num>=i){
                    ans++;
                    break;
                }
            }
        }
        return ans;
    }
}
