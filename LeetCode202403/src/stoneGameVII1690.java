
public class stoneGameVII1690 {
    public static void main(String[] args) {
        int[] stones={7,90,5,1,100,10,10,2};
        System.out.println(stoneGameVII(stones));
    }
    public static int stoneGameVII(int[] stones) {
        int len=stones.length;
        int[] s=new int[len+1];
        s[0]=0;
        for (int i = 0; i < len; i++) {
            s[i+1]=s[i]+stones[i];
        }
        int[][] f=new int[len][len];
        for(int i=len-2;i>=0;i--){
            for(int j=i+1;j<len;j++){
                f[i][j]=Math.max(s[j]-s[i]-f[i][j-1],s[j+1]-s[i+1]-f[i+1][j]);
            }
        }
        return f[0][len-1];
    }
}
