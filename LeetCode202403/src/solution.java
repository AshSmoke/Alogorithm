import com.sun.corba.se.spi.monitoring.MonitoringFactories;
import com.sun.org.apache.xerces.internal.impl.xpath.regex.REUtil;
import org.w3c.dom.ls.LSException;

import java.awt.font.NumericShaper;
import java.util.*;
import java.util.logging.Level;

public class solution {
    public String interpret(String command) {
        int i=0;
        StringBuilder sb=new StringBuilder();
        while (i<command.length()){
            char c=command.charAt(i);
            if(c=='G'){
                sb.append('G');
                i++;
                continue;
            }
            char d=command.charAt(i+1);
            if(d == ')'){
                sb.append('o');
                i+=2;
            }else {
                sb.append("al");
                i+=4;
            }
        }
        return sb.toString();
    }
    public int minPartitions(String n) {
        int len=n.length();
        int max=0;
        for(int i=0;i<len;i++){
            max=Math.max(max,n.charAt(i)-'0');
            if(max==9){
                break;
            }
        }
        return max;
    }
    public int maxDistance(int[][] grid) {
        int[] dx={1,-1,0,0};
        int[] dy={0,0,1,-1};
        Queue<int []> queue=new ArrayDeque<>();
        int len=grid.length;
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len; j++) {
                if(grid[i][j]==1){
                    queue.offer(new int[]{i,j});
                }
            }
        }
        int[] point=null;
        boolean hasOcean=false;
        while (!queue.isEmpty()){
            point=queue.poll();
            int x=point[0],y=point[1];
            for(int i=0;i<4;i++){
                int newx=x+dx[i];
                int newy=y+dy[i];
                if(newx<0||newx>=len||newy<0||newy>=len||grid[newx][newy]!=0){
                    continue;
                }
                grid[newx][newy]=grid[x][y]+1;
                hasOcean=true;
                queue.offer(new int[]{newx,newy});
            }
        }
        if(Objects.isNull(point)||!hasOcean){
            return -1;
        }
        return grid[point[0]][point[1]]-1;
    }
    public int kConcatenationMaxSum(int[] arr, int k) {
        long mod=1000000007;
        long thisSum=0,maxSum=0;
        for (int i=0;i<arr.length;i++){
            thisSum+=arr[i]%mod;
            if(thisSum>maxSum){
                maxSum=thisSum;
            }else if(thisSum<0){
                thisSum=0;
            }
        }
        //System.out.println(maxSum);
        if(k==1){
            return (int) (maxSum%mod);
        }else if(k==2){
            long[] s=new long[arr.length+1];
            s[0]=0;
            long maxLeft=0;
            long maxRight=0;
            for (int i = 0; i < arr.length; i++) {
                s[i+1]=(arr[i]+s[i])%mod;
                maxLeft=Math.max(maxLeft,s[i+1]);
            }
            for (int i=arr.length-1;i>=0;i--){
                maxRight=Math.max(maxRight,s[arr.length]-s[i]);
            }
            if(maxLeft+maxRight<maxSum){
                return (int) Math.max(Math.max(maxRight,maxLeft),maxSum);
            }else {
                return (int) ((maxLeft+maxRight)%mod);
            }
        }else {
            long[] s=new long[arr.length+1];
            s[0]=0;
            long maxLeft=0;
            long maxRight=0;
            for (int i = 0; i < arr.length; i++) {
                s[i+1]=(arr[i]+s[i])%mod;
                maxLeft=Math.max(maxLeft,s[i+1]);
            }
            for (int i=arr.length-1;i>=0;i--){
                maxRight=Math.max(maxRight,s[arr.length]-s[i]);
            }
            //System.out.println(maxLeft);
            //System.out.println(maxRight);
            if(maxLeft+maxRight<maxSum){
                return (int) Math.max(Math.max(maxRight,maxLeft),maxSum);
            }
            if(s[arr.length]>0){
                return (int) ((maxLeft%mod+maxRight%mod+(k-2)%mod*s[arr.length]%mod)%mod);
            }else {
                return (int) ((maxLeft+maxRight)%mod);
            }
        }
    }
    public String minRemoveToMakeValid(String s) {
        StringBuilder sb=new StringBuilder();
        Stack<Integer> stack=new Stack<>();
        boolean[] out=new boolean[s.length()];
        Arrays.fill(out,Boolean.TRUE);
        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i)=='('){
                stack.push(i);
            }else if(s.charAt(i)==')'){
                if(!stack.isEmpty()) {
                    stack.pop();
                }else {
                    out[i]=false;
                }
            }
        }
        while (!stack.isEmpty()){
            out[stack.pop()]=false;
        }
        for(int i=0;i<s.length();i++){
            if(out[i]==false){
                continue;
            }
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }
    public String removeDuplicates(String s, int k) {
        Stack<Integer> nums=new Stack<>();
        Stack<Character> characters=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(characters.isEmpty()){
                characters.push(s.charAt(i));
                nums.push(1);
                continue;
            }
            if(s.charAt(i)==characters.peek()&&nums.peek()==(k-1)){
                for(int j=k-1;j>0;j--){
                    characters.pop();
                    nums.pop();
                }
            }else if(s.charAt(i)==characters.peek()&&nums.peek()<(k-1)){
                characters.push(s.charAt(i));
                nums.push(nums.peek()+1);
            }else {
                characters.push(s.charAt(i));
                nums.push(1);
            }
        }
        StringBuilder sb=new StringBuilder();
        while (!characters.isEmpty()){
            sb.append(characters.pop());
        }
        return sb.reverse().toString();
    }
    public boolean isPossibleDivide(int[] nums, int k) {
        if(nums.length%k!=0){
            return false;
        }
        PriorityQueue<Integer> minHeap=new PriorityQueue<>();
        for (int num : nums) {
            minHeap.offer(num);
        }
        while (!minHeap.isEmpty()){
            Integer poll = minHeap.poll();
            for (int i =1 ; i < k; i++) {
                if(!minHeap.remove(poll+i)){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean judgePoint24(int[] cards) {
        double[] nums=new double[4];
        for(int i=0;i<4;i++){
            nums[i]=(double) cards[i];
        }
        return dfs(nums);
    }
    private boolean dfs(double[] cards){
        if(cards.length==1){
            return cards[0]>23.9&&cards[0]<24.1;
        }
        int len =cards.length;
        for (int i=0;i<len;i++){
            for(int j=0;j<len;j++){
                if (i==j){
                    continue;
                }
                double nextcards[]=new double[len-1];
                int cnt=0;
                for(int k=0;k<len;k++){
                    if(k==i||k==j){
                        continue;
                    }
                    nextcards[cnt++]=cards[k];
                }
                boolean flag=false;
                nextcards[cnt]=cards[i]+cards[j];
                flag|=dfs(nextcards);
                if(flag)return true;
                nextcards[cnt]=cards[i]-cards[j];
                flag|=dfs(nextcards);
                if(flag)return true;
                nextcards[cnt]=cards[i]*cards[j];
                flag|=dfs(nextcards);
                if(flag)return true;
                nextcards[cnt]=cards[i]/cards[j];
                flag|=dfs(nextcards);
                if(flag)return true;
            }
        }
        return false;
    }
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int len= nums.length;
        return Math.max(nums[len-1]*nums[len-2]*nums[len-3],nums[0]*nums[1]*nums[len-1]);
    }
    public int minSteps(int n) {
        int[] prime=getPrime(n);
        int k=n;
        int res=0;
        int count=0;
        while (k>1){
            if(k%prime[count]==0){
                res+=prime[count];
                k/=prime[count];
                count=0;
            }else {
                count++;
            }
        }
        return res;
    }
    private int[] getPrime(int n){
        int[] prime=new int[n+1];
        int count=0;
        boolean[] vis=new boolean[n+1];
        for(int i=2;i<=n;i++){
            if(!vis[i]){
                prime[count++]=i;
            }
            for(int j=0;(j<count)&&(i*prime[j]<=n);j++){
                vis[i*prime[j]]=true;
                if(i%prime[j]==0){
                    break;
                }
            }
        }
        return Arrays.copyOf(prime,count);
    }
    public boolean isSubstringPresent(String s) {
        StringBuilder sb=new StringBuilder(s).reverse();
        for (int i = 0; i < s.length(); i++) {
            if(sb.toString().contains(s.substring(i,i+2))){
                return true;
            }
        }
        return false;
    }
    public long countSubstrings(String s, char c) {
        long sum=0;
        for (int i=0;i<s.length();i++){
            if(s.charAt(i)==c){
                sum++;
            }
        }
        return sum+sum*(sum-1)/2;
    }
    public int maximumScore(int[] nums, int k) {
        Deque<Integer> deque=new ArrayDeque<>();
        int len= nums.length;
        int[] left=new int[len];
        int[] right=new int[len];
        for(int i=0;i<len;i++){
            int temp=nums[i];
            while (!deque.isEmpty()&&temp<=nums[deque.peek()]){
                deque.pop();
            }
            left[i]=deque.isEmpty()?-1:deque.peek();
            deque.push(i);
        }
        deque.clear();
        for(int i=len-1;i>=0;i--){
            int temp=nums[i];
            while (!deque.isEmpty()&&temp<=nums[deque.peek()]){
                deque.pop();
            }
            right[i]=deque.isEmpty()?len:deque.peek();
            deque.push(i);
        }
        int res=0;
        for(int i=0;i<len;i++){
            if(k<right[i]&&k>left[i]){
                res=Math.max(res,nums[i]*(right[i]-left[i]-1));
            }
        }
        return res;
    }
    public int minNonZeroProduct(int p) {
        long mod=1000000000+7;
        long res=(1<<p)-1;
        return (int) (BinaryPow(res-1,res-1>>1,mod)*(res%mod)%mod);
    }
    private long BinaryPow(long a,long b,long mod){
        long res=1;
        while (b>0){
            if(b%2==1){
                res=res*(a%mod)%mod;
            }
            b>>=1;
            a=(a*a)%mod;
        }
        return res;
    }
    public int minimumDeletions(String word, int k) {
        int[] nums=new int[26];
        for (int i=0;i<word.length();i++){
            nums[word.charAt(i)-'a']++;
        }
        nums=Arrays.stream(nums).filter(num -> num>0).sorted().toArray();
        int res=word.length();
        for (int num : nums) {
            int minCount=num;
            int maxCount=num+k;
            int sum=0;
            for(int next :nums){
                if(next<minCount){
                    sum+=next;
                }
                if(next>maxCount){
                    sum+=next-maxCount;
                }
            }
            res=Math.min(res,sum);
        }
        return res;
    }
    public int chalkReplacer(int[] chalk, int k) {
        long sum=0;
        for(int i=0;i<chalk.length;i++){
            sum+=chalk[i];
        }
        long t=k%sum;
        for(int i=0;i<chalk.length;i++){
            t-=chalk[i];
            if(t<0){
                return i;
            }
        }
        return 0;
    }
    public int reverse(int x) {
        long n=0;
        while (x!=0){
            n=n*10+x%10;
            x=x/10;
        }
        return (int) n==n?(int) n:0;
    }
    public boolean isLongPressedName(String name, String typed) {
        int i=0,j=0;
        while (j<typed.length()){
            if(i<name.length()&&name.charAt(i)==typed.charAt(j)){
                i++;
                j++;
            }else if(j>0&&typed.charAt(j)==typed.charAt(j-1)){
                j++;
            }else {
                return false;
            }
        }
        return i==name.length();
    }
    public int distMoney(int money, int children) {
        if(children>money){
            return -1;
        }
        int k=money/8;
        int reserveMoney=money-k*8;
        int reserverChildren=children-k;
        if(k>children){
            return children-1;
        }
        if(reserverChildren==1&&reserveMoney==4){
            return k-1;
        }
        if(reserveMoney>0&&reserverChildren<=0){
            return k-1;
        }
        while (reserveMoney<reserverChildren&&k>0){
            reserveMoney+=8;
            reserverChildren+=1;
            k--;
        }
        return k;
    }

    /**
     * 前序遍历
     * @param root
     * @return
     */
    public int sumOfLeftLeaves(TreeNode root) {
        if(root==null){
            return 0;
        }
        int res=0;
        if(root.left!=null&&root.left.left==null&&root.left.right==null){
            res+=root.left.val;
        }
        return sumOfLeftLeaves(root.left)+sumOfLeftLeaves(root.right)+res;
    }
    public int maxCoins(int[] piles) {
        int res=0;
        int len=piles.length;
        int k=len/3;
        Arrays.sort(piles);
        while (k>0){
            res+=piles[len-2];
            len-=2;
            k--;
        }
        return res;
    }
    public char slowestKey(int[] releaseTimes, String keysPressed) {
        int len=releaseTimes.length;
        int[] dis=new int[len];
        dis[0]=releaseTimes[0];
        int max=0;
        for(int i=1;i<len;i++){
            dis[i]=releaseTimes[i]-releaseTimes[i-1];
        }
        for(int i=0;i<len;i++){
            if(dis[i]>dis[max]){
                max=i;
            }else if(dis[i]==dis[max]){
                if(keysPressed.charAt(i)>keysPressed.charAt(max)){
                    max=i;
                }
            }
        }
        return keysPressed.charAt(max);
    }
    public String getSmallestString(int n, int k) {
        int[] nums=new int[n];
        Arrays.fill(nums,1);
        k-=n;
        for (int i=n-1;i>=0&&k!=0;i--){
            int temp=Math.min(25,k);
            nums[i]+=temp;
            k-=temp;
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            char t=(char) ('a'+nums[i]-1);
            sb.append(t);
        }
        return sb.toString();
    }
    public int minMoves(int[] nums) {
        int min=nums[0];
        for(int i=0;i<nums.length;i++){
            min=Math.min(min,nums[i]);
        }
        int res=0;
        for (int num : nums) {
            res+=num-min;
        }
        return res;
    }
    public int coinChange(int[] coins, int amount) {
        int reserve=amount;
        int res=0;
        Arrays.sort(coins);
        for(int i=coins.length-1;i>=0;i--){
            if(reserve>=coins[i]){
                res+=reserve/coins[i];
                reserve=reserve%coins[i];
            }
        }
        if(reserve==0){
            return res;
        }else {
            return -1;
        }
    }
    public int minimumSum(int[] nums) {
        int len=nums.length;
        int[] minLeft=new int[len];
        int[] minRight=new int[len];
        minLeft[0]=nums[0];
        minRight[len-1]=nums[len-1];
        for(int i=1;i<len;i++){
            minLeft[i]=Math.min(minLeft[i-1],nums[i]);
        }
        for (int i=len-2;i>=0;i--){
            minRight[i]=Math.min(minRight[i+1],nums[i]);
        }
        double minSum=Double.POSITIVE_INFINITY;
        boolean flag=false;
        for(int i=1;i<len-1;i++){
            if(nums[i]>minLeft[i-1]&&nums[i]>minRight[i+1]){
                flag=true;
                minSum=Math.min(minSum,minLeft[i-1]+minRight[i+1]+nums[i]);
            }
        }
        if(flag){
            return (int) minSum;
        }else {
            return -1;
        }
    }
    public void moveZeroes(int[] nums) {
        int len= nums.length;
        int slow=0;
        int count=0;
        for(int fast=0;fast<len;fast++){
            if(nums[fast]!=0){
                nums[slow++]=nums[fast];
            }
            else {
                count++;
            }
        }
        for(int i=1;i<count;i++){
            nums[len-i]=0;
        }
    }
    public int removeElement(int[] nums, int val) {
        int len=nums.length;
        int slow=0;
        for(int fast=0;fast<len;fast++){
            if(nums[fast]!=val){
                nums[slow++]=nums[fast];
            }
        }
        return slow;
    }
    public void rotate(int[] nums, int k) {
        int len=nums.length;
        k%=len;
        int index=0;
        int temp=nums[index];
        nums[index]=-1;
        int count=0;
        while(count<len){
            index=(index+k)%len;
            count++;
            int num=nums[index];
            if(num==-1){
                nums[index]=temp;
                index=(index+1)%len;
                temp=nums[index];
                if(count!=len){
                    nums[index]=-1;
                }
            }else{
                nums[index]=temp;
                temp=num;
            }
        }
    }
    public int maxRotateFunction(int[] nums) {
        int len= nums.length;
        int sum=0,res=0;
        for(int i=0;i<len;i++){
            sum+=nums[i];
            res+=i*nums[i];
        }
        int max=res;
        for(int i=1;i<len;i++){
            int temp=res+sum-(len*nums[len-i]);
            res=temp;
            max=Math.max(max,temp);
        }
        return max;
    }
    public int[] findErrorNums(int[] nums) {
        int len= nums.length;
        int repeat=0;
        long sum=(len+1)*len/2;
        long res=0;
        int count[]=new int[len+1];
        for(int i=0;i<len;i++){
            count[nums[i]]++;
            if(count[nums[i]]>1){
                repeat=nums[i];
            }
            res+=nums[i];
        }
        long loss=sum-(res-repeat);
        return new int[]{repeat,(int) loss};
    }
    public int findShortestSubArray(int[] nums) {
        Map<Integer,int[]>mp =new HashMap<>();
        for(int i=0;i< nums.length;i++){
            if(mp.containsKey(nums[i])){
                mp.get(nums[i])[0]++;
                mp.get(nums[i])[2]=i;
            }else {
                mp.put(nums[i],new int[]{1,i,i});
            }
        }
        int max=0,min=0;
        for (Map.Entry<Integer, int[]> entry : mp.entrySet()) {
            int[] arr=entry.getValue();
            if(max<arr[0]){
                max=arr[0];
                min=arr[2]-arr[1]+1;
            }else if(max==arr[0]){
                if(min>arr[2]-arr[1]+1){
                    min=arr[2]-arr[1]+1;
                }
            }
        }
        return min;
    }
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int len= nums.length;
        for (int i = 0; i <len; i++) {
            while (nums[i]!=nums[nums[i]-1]){
                swap(nums,i,nums[i]-1);
            }
        }
        List<Integer>list=new ArrayList<>();
        for (int i = 0; i < len; i++) {
            if(nums[i]-1!=i){
                list.add(nums[i]);
            }
        }
        return list;
    }
    public void swap(int[] nums,int a,int b){
        int temp=nums[a];
        nums[a]=nums[b];
        nums[b]=temp;
    }
    public int firstMissingPositive(int[] nums) {
        int len=nums.length;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i]<=0){
                nums[i]= len+1;
            }
        }
        for(int i=0;i<len;i++){
            int num=Math.abs(nums[i]);
            if(num<=len){
                nums[num-1]=-Math.abs(nums[num-1]);
            }
        }
        for(int i=0;i<len;i++){
            if(nums[i]>0){
                return i+1;
            }
        }
        return len+1;
    }
    public boolean find(int[] nums){
        for (int i = 0; i < nums.length; i++) {
            if (nums[i]==1){
                return true;
            }
        }
        return false;
    }
    public int findMaxConsecutiveOnes(int[] nums) {
        int max=0;
        int guard=0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i]==0){
                guard=0;
            }else {
                guard++;
                max=Math.max(guard,max);
            }
        }
        return max;
    }
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int len=timeSeries.length;
        if(len==1){
            return duration;
        }
        int sum=duration;
        for (int i = 1; i < len; i++) {
            if(timeSeries[i]-timeSeries[i-1]<duration){
                sum+=timeSeries[i]-timeSeries[i-1];
            }else {
                sum+=duration;
            }
        }
        return sum;
    }
    public int thirdMax(int[] nums) {
        long a = Long.MIN_VALUE, b = Long.MIN_VALUE, c = Long.MIN_VALUE;
        for (long num : nums) {
            if(num>a){
                c=b;
                b=a;
                a=num;
            }else if(a>num&&num>b){
                c=b;
                a=num;
            }else if(b>num&&num>c){
                c=num;
            }
        }
        return c==Long.MIN_VALUE?(int)a:(int) c;
    }
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>>lists=new ArrayList<>();
        List<Integer>list=new ArrayList<>();
        list.add(1);
        lists.add(list);
        for(int i=1;i<numRows;i++){
            List<Integer>now=new ArrayList<>();
            now.add(1);
            for(int j=1;j<i;j++){
                now.add(lists.get(i-1).get(j-1)+lists.get(i-1).get(j));
            }
            now.add(1);
            lists.add(now);
        }
        return lists;
    }
    public List<Integer> getRow(int rowIndex) {
        List<Integer>list=new ArrayList<>();
        long c=1;
        for(int i=0;i<=rowIndex;i++){
            list.add((int) c);
            c=c*(rowIndex-i)/(i+1);
        }
        return list;
    }
    public int[][] imageSmoother(int[][] img) {
        int m=img.length;
        int n=img[0].length;
        int[][] avg=new int[m][n];
        int[] dis=new int[]{-1,0,1};
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                double sum=0;
                int count=0;
                int newX=0,newY=0;
                for(int a=0;a<3;a++){
                    for(int b=0;b<3;b++){
                        newX=i+dis[a];
                        newY=j+dis[b];
                        if(newX>=0&&newX<m&&newY>=0&&newY<n){
                            sum+=img[newX][newY];
                            count++;
                        }
                    }
                }
                avg[i][j]=(int)Math.floor(sum/count);
            }
        }
        return avg;
    }
    public int maxCount(int m, int n, int[][] ops) {
        int a=m,b=n;
        for(int i=0;i<ops.length;i++){
            a=Math.min(ops[i][0],a);
            b=Math.min(ops[i][1],b);
        }
        return a*b;
    }
    public int countBattleships(char[][] board) {
        int ans=0;
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[i].length;j++){
                if(board[i][j]=='X'&&(j==0||board[i][j-1]!='X')&&(i==0||board[i-1][j]!='X')){
                    ans++;
                }
            }
        }
        return ans;
    }

    /*
    螺旋矩阵，顺时针遍历二维数组，加入到list中即可
     */
    public List<Integer> spiralOrder(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        boolean[][] vis =new boolean[m][n];
        int[][] dis=new int[][]{{0,1},{1,0},{0,-1},{-1,0}};
        int count=0,flag=1;
        List<Integer> list=new ArrayList<>();
        list.add(matrix[0][0]);
        vis[0][0]=true;
        int a=0,b=0;
        while (flag<m*n){
            int newX=a+dis[count][0];
            int newY=b+dis[count][1];
            if(newX>=m||newY>=n||newX<0||newY<0||vis[newX][newY]==true){
                count=(count+1)%4;
            }
            a+=dis[count][0];
            b+=dis[count][1];
            vis[a][b]=true;
            list.add(matrix[a][b]);
            flag++;
        }
        return list;
    }
    public int[][] generateMatrix(int n) {
        int[][] matrix=new int[n][n];
        boolean[][] vis=new boolean[n][n];
        int[][] dis=new int[][]{{0,1},{1,0},{0,-1},{-1,0}};
        int count=0,flag=1;
        vis[0][0]=true;
        matrix[0][0]=1;
        int a=0,b=0;
        while (flag<n*n){
            int newX=a+dis[count][0];
            int newY=b+dis[count][1];
            if(newX>=n||newY>=n||newX<0||newY<0||vis[newX][newY]==true){
                count=(count+1)%4;
            }
            a+=dis[count][0];
            b+=dis[count][1];
            vis[a][b]=true;
            flag++;
            matrix[a][b]=flag;
        }
//        for (int[] ints : matrix) {
//            System.out.println(Arrays.toString(ints));
//        }
        return matrix;
    }
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m=mat.length;
        int n=mat[0].length;
        if(m*n!=r*c){
            return mat;
        }
        int[][] newMat=new int[r][c];
        int flag=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                int a=(int)Math.floor(flag/c);
                int b=((int)flag)%c;
                newMat[a][b]=mat[i][j];
                flag++;
            }
        }
//        for (int[] ints : newMat) {
//            System.out.println(Arrays.toString(ints));
//        }
        return newMat;
    }
    public int temperatureTrend(int[] temperatureA, int[] temperatureB) {
        int len=temperatureA.length;
        int[] subA=new int[len];
        int[] subB=new int[len];
        for (int i = 1; i < len; i++) {
            if(temperatureA[i-1]>temperatureA[i]){
                subA[i]=-1;
            }else if(temperatureA[i-1]<temperatureA[i]){
                subA[i]=1;
            }else {
                subA[i]=0;
            }
            if(temperatureB[i-1]>temperatureB[i]){
                subB[i]=-1;
            }else if(temperatureB[i-1]<temperatureB[i]){
                subB[i]=1;
            }else {
                subB[i]=0;
            }
        }
        subA[0]=0;
        subB[0]=0;
        int maxlen=0;
        int temp=0;
        for(int i=1;i<len;i++){
            if(subA[i]==subB[i]){
                temp++;
            }else {
                temp=0;
            }
            maxlen=Math.max(temp,maxlen);
        }
        return maxlen;
    }
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1=m-1,p2=n-1;
        for(int i=m+n-1;i>=0;i--){
            if(p1==-1){
                nums1[i]=nums2[p2];
                p2--;
                continue;
            }
            if(p2==-1){
                nums1[i]=nums1[p1];
                p1--;
                continue;
            }
            if(nums1[p1]>nums2[p2]){
                nums1[i]=nums1[p1];
                p1--;
            }else{
                nums1[i]=nums2[p2];
                p2--;
            }
        }
    }
    public int removeDuplicates(int[] nums) {
         int slow=0;
         boolean flag=false;
         for(int fast=1;fast< nums.length;fast++){
             if(nums[fast]==nums[slow]&&!flag){
                 nums[++slow]=nums[fast];
                 flag=true;
             } else if (nums[fast]>nums[slow]){
                 flag=false;
                 nums[++slow]=nums[fast];
             }
         }
         return slow+1;
    }
    public int majorityElement(int[] nums) {
        int num=nums[0];
        int count=1;
        for(int i=1;i<nums.length;i++){
            if(count==0){
                num=nums[i];
                count++;
            }else if(nums[i]==num){
                count++;
            }else {
                count--;
            }
        }
        return num;
    }
    public int maxProfit(int[] prices) {
        if(prices.length<=1){
            return 0;
        }
        int max=0;
        for(int i=1;i<prices.length;i++){
            if(prices[i]>prices[i-1]){
                max+=(prices[i]-prices[i-1]);
            }
        }
        return max;
    }
    public boolean canJump(int[] nums) {
        int len=nums.length;
        if(len<=1){
            return true;
        }
        int count=0;
        for(int i=len-2;i>=0;i--){
            if(nums[i]<=count){
                count++;
            }else {
                count=0;
            }
        }
        if(count==0){
            return true;
        }else {
            return false;
        }
    }
    public int jump(int[] nums) {
        int len= nums.length;
        int[] dis=new int[len];
        dis[len-1]=0;
        for (int i=len-2;i>=0;i--){
            if(nums[i]==0){
                dis[i]=len+1;
            }else if(nums[i]>=len-i-1){
                dis[i]=1;
            }else {
                int min=dis[i+1];
                for(int j=1;j<=nums[i];j++){
                    min=Math.min(dis[i+j],min);
                }
                dis[i]=min+1;
            }
        }
        return dis[0];
    }
    public int hIndex(int[] citations) {
        int len=citations.length;
        int[] cnt=new int[len+1];
        for (int i = 0; i < len; i++) {
            cnt[Math.min(citations[i],len)]++;
        }
        int h=0;
        for(int i=len;;i--){
            h+=cnt[i];
            if(h>=i){
                return i;
            }
        }
    }
    public int[] productExceptSelf(int[] nums) {
        int len=nums.length;
        int[] ans=new int[len];
        ans[0]=1;
        int right=nums[len-1];
        for(int i=1;i<len;i++){
            ans[i]=ans[i-1]*nums[i-1];
        }
        for(int i=len-2;i>=0;i--){
            ans[i]*=right;
            right*=nums[i];
        }
        return ans;
    }
    public int pivotIndex(int[] nums) {
        int sum=0;
        int left=0;
        int index=-1;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        for (int i = 0; i < nums.length; i++) {
            if(left==sum-left-nums[i]){
                index=i;
                break;
            }
            left+=nums[i];
        }
        return index;
    }
    public int trap(int[] height) {
        int len= height.length;
        int[] left=new int[len];
        int[] right=new int[len];
        left[0]=height[0];
        for(int i=1;i<len;i++){
             left[i]=Math.max(left[i-1],height[i]);
        }
        right[len-1]=height[len-1];
        for(int i=len-2;i>=0;i--){
            right[i]=Math.max(right[i+1],height[i]);
        }
        int ans=0;
        for(int i=0;i<len;i++){
            ans+=Math.min(left[i],right[i])-height[i];
        }
        return ans;
    }
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int sum=0;
        int min=Integer.MAX_VALUE;
        int minIndex=-1;
        for (int i = 0; i < gas.length; i++) {
            sum+=gas[i]-cost[i];
            if(sum<min&&sum<0){
                min=sum;
                minIndex=i;
            }
        }
        return sum<0?-1:(minIndex+1)% gas.length;
    }
    public String intToRoman(int num) {
        int[] values={1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String[] reps={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<13;i++){
            while (num>=values[i]){
                num-=values[i];
                sb.append(reps[i]);
            }
        }
        return sb.toString();
    }
    public int lengthOfLastWord(String s) {
        String[] split = s.split(" ");
        return split[split.length-1].length();
    }
    public String reverseWords(String s) {
        String[] split = s.split(" ");
        StringBuilder sb=new StringBuilder();
        int len=split.length;
        for(int i=len-1;i>=0;i--){
            if(split[i].contains(" ")||split[i].isEmpty()){
                continue;
            }
            sb.append(split[i]);
            sb.append(" ");
        }
        sb.setLength(sb.length()-1);
        return sb.toString();
    }
    public String convert(String s, int numRows) {
        if(numRows<2)return s;
        List<StringBuilder> rows=new ArrayList<>();
        for(int i=0;i<numRows;i++){
            rows.add(new StringBuilder());
        }
        int i=0,flag=-1;
        for(char c:s.toCharArray()){
            rows.get(i).append(c);
            if(i==0||i==numRows-1){
                flag=-flag;
            }
            i+=flag;
        }
        StringBuilder res=new StringBuilder();
        for (StringBuilder row : rows) {
            res.append(row);
        }
        return res.toString();
    }
    private int[] get_Next(String s){
        int len=s.length();
        int[] next=new int[len];
        for(int i=1,j=0;i<len;i++){
            while (j>0&&s.charAt(i)!=s.charAt(j)){
                j=next[j-1];
            }
            if(s.charAt(i)==s.charAt(j)){
                j++;
            }
            next[i]=j;
        }
        return next;
    }
    public int strStr(String haystack, String needle) {
        int[] next=get_Next(needle);
        for(int i=0,j=0;i<haystack.length();i++){
            while (j>0&&haystack.charAt(i)!=needle.charAt(j)){
                j=next[j-1];
            }
            if(haystack.charAt(i)==needle.charAt(j)){
                j++;
            }
            if(j==needle.length()){
                return i-needle.length()+1;
            }
        }
        return -1;
    }
    public boolean isPalindrome(String s) {
        char[] chars = s.toCharArray();
        StringBuilder sb=new StringBuilder();
        for (int i = 0; i < chars.length; i++) {
            if((chars[i]>='a'&&chars[i]<='z')||(chars[i]>='A'&&chars[i]<='Z')||(chars[i]>='0'&&chars[i]<='9')){
                sb.append(chars[i]);
            }
        }
        String lowerCase = sb.toString().toLowerCase();
        String reverse = sb.reverse().toString().toLowerCase();
        if(reverse.equals(lowerCase)){
            return true;
        }
        return false;
    }

    public int maxVowels(String s, int k) {
        int ans=0;
        char[] chars = s.toCharArray();
        int flag=checkVowels(chars[0])?-1:0;
        for(int i=0;i<k;i++){
            if(checkVowels(chars[i])){
                ans++;
            }
        }
        int res=ans;
        for(int i=1,j=k;j<chars.length;i++,j++){
            int dis=checkVowels(chars[j])?1:0;
            ans+=dis+flag;
            flag=checkVowels(chars[i])?-1:0;
            res=Math.max(ans,res);
        }
        return res;
    }
    private boolean checkVowels(char c){
        if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'){
            return true;
        }else {
            return false;
        }
    }
    public int divisorSubstrings(int num, int k) {
        StringBuilder sb=new StringBuilder();
        sb.append(num);
        String s = sb.toString();
        int ans=0;
        for(int i=0,j=k-1;j<s.length();i++,j++){
            String substring = s.substring(i, j + 1);
            int parseInt = Integer.parseInt(substring);
            if(parseInt==0){
                continue;
            }
            if (num%parseInt==0){
                ans++;
            }
        }
        return ans;
    }

    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);
        if(k==1){
            return 0;
        }
        int min=Integer.MAX_VALUE;
        for(int i=0,j=k-1;j< nums.length;i++,j++){
            min=Math.min(nums[j]-nums[i],min);
        }
        return min;
    }
    public double findMaxAverage(int[] nums, int k) {
        double sum=0;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        double max=sum/k;
        for(int i=1,j=k;j<nums.length;i++,j++){
            sum=sum-nums[i-1]+nums[j];
            max=Math.max(sum/k,max);
        }
        return max;
    }
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int count=0;
        int sumTarget=k*threshold;
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=arr[i];
        }
        if(sum>=sumTarget){
            count++;
        }
        for(int i=1,j=k;j<arr.length;i++,j++){
            sum=sum-arr[i-1]+arr[j];
            if(sum>=sumTarget){
                count++;
            }
        }
        return count;
    }
    public int[] getAverages(int[] nums, int k) {
        if(k==0){
            return nums;
        }
        int len=nums.length;
        int[] res=new int[len];
        for(int i=0;i<k&&i<len;i++){
            res[i]=-1;
            res[len-1-i]=-1;
        }
        if(nums.length<=2*k){
            return res;
        }
        long sum=0L;
        for(int i=0;i<=2*k;i++){
            sum+=nums[i];
        }
        int div=2*k+1;
        res[k]=(int) Math.floorDiv(sum,div);
        for(int i=0,j=2*k+1;j<len;i++,j++){
            sum=sum-nums[i]+nums[j];
            res[k+i+1]=(int) Math.floorDiv(sum,div);;
        }
        return res;
    }
    public int minimumRecolors(String blocks, int k) {
        char[] chars = blocks.toCharArray();
        int len=chars.length;
        int count=0;
        for(int i=0;i<k;i++){
            if(chars[i]=='W'){
                count++;
            }
        }
        int flag=chars[0]=='W'?-1:0;
        int min=count;
        for(int i=1,j=k;j<len;i++,j++){
            int next=chars[j]=='W'?1:0;
            count=count+flag+next;
            min=Math.min(min,count);
            flag=chars[i]=='W'?-1:0;
        }
        return min;
    }
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int ans=0;
        int len=customers.length;
        for(int i=0;i<len;i++){
            if(grumpy[i]==0){
                ans+=customers[i];
            }
        }
        for (int i=0;i<minutes;i++){
            if(grumpy[i]==1){
                ans+=customers[i];
            }
        }
        int max=ans;
        int pre=grumpy[0]==1?-customers[0]:0;
        for(int i=1,j=minutes;j<len;i++,j++){
            int next=grumpy[j]==1?customers[j]:0;
            ans=ans+pre+next;
            max=Math.max(max,ans);
            pre=grumpy[i]==1?-customers[i]:0;
        }
        return max;
    }
    public long maxSum(List<Integer> nums, int m, int k) {
        Integer[] array = nums.toArray(new Integer[nums.size()]);
        Map<Integer,Integer> map=new HashMap<>();
        long sum=0;
        for(int i=0;i<k;i++){
            sum+=array[i];
            if(map.containsKey(array[i])){
                Integer v = map.get(array[i]);
                map.put(array[i],v+1);
            }else {
                map.put(array[i],1);
            }
        }
        long max=0;
        if(map.size()>=m){
            max=sum;
        }
        for (int i =0,j=k; j < array.length; i++,j++) {
            Integer count = map.get(array[i]);
            if(count>1){
                map.put(array[i],count-1);
            }else {
                map.remove(array[i]);
            }
            if(map.containsKey(array[j])){
                map.put(array[j],map.get(array[j])+1);
            }else {
                map.put(array[j],1);
            }
            sum=sum-array[i]+array[j];
            if(map.size()>=m){
                max=Math.max(max,sum);
            }
        }
        return max;
    }
    public boolean isSubsequence(String s, String t) {
        if(s.length()==0){
            return true;
        }
        int count=0;
        for(int i=0,j=0;j<t.length();j++){
            if(s.charAt(i)==t.charAt(j)){
                count++;
                i++;
            }
            if(i>=s.length()){
                break;
            }
        }
        if(count==s.length()){
            return true;
        }else {
            return false;
        }
    }
    public long maximumSubarraySum(int[] nums, int k) {
        long max=0;
        long sum=0;
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<k;i++){
            sum+=nums[i];
            if(map.containsKey(nums[i])){
                Integer v = map.get(nums[i]);
                map.put(nums[i],v+1);
            }else {
                map.put(nums[i],1);
            }
        }
        if(map.size()==k){
            max=sum;
        }
        for (int i=0,j=k;j<nums.length;i++,j++){
            if(map.get(nums[i])==1){
                map.remove(nums[i]);
            }else {
                map.put(nums[i],map.get(nums[i])-1);
            }
            if(map.containsKey(nums[j])){
                map.put(nums[j],map.get(nums[j])+1);
            }else {
                map.put(nums[j],1);
            }
            sum=sum-nums[i]+nums[j];
            if(map.size()==k){
                max=Math.max(max,sum);
            }
        }
        return max;
    }
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer>map=new HashMap<>();
        int max=0;
        for(int i=0,j=0;j<s.length();j++){
            if(map.containsKey(s.charAt(j))){
                int index=map.get(s.charAt(j));
                while (i<=index){
                    map.remove(s.charAt(i));
                    i++;
                }
                map.put(s.charAt(j),j);
            }else {
                map.put(s.charAt(j),j);
                max=Math.max(max,j-i+1);
            }
        }
        return max;
    }
    public int longestSubarray(int[] nums) {
        int max=0;
        int flag=-1;
        for(int i=0,j=0;j<nums.length;j++){
            if(nums[j]==0&&flag!=-1){
                i=flag+1;
                flag=j;
            }else if(nums[j]==0&&flag==-1){
                flag=j;
            }
            max=Math.max(max,j-i);
        }
        return max;
    }
    public int longestSemiRepetitiveSubstring(String s) {
        char[] chars = s.toCharArray();
        char pre='-';
        int flag=-1;
        int max=0;
        for(int i=0,j=0;j<chars.length;j++){
            if(chars[j]==pre&&flag!=-1){
                i=flag;
                flag=j;
            }else if(chars[j]==pre&&flag==-1){
                flag=j;
            }
            max=Math.max(max,j-i+1);
            pre=chars[j];
        }
        return max;
    }
    public int totalFruit(int[] fruits) {
        int max=1;
        Map<Integer,Integer>map=new TreeMap<>();
        map.put(fruits[0],0);
        for(int i=0,j=1;j<fruits.length;j++){
            if(map.size()==2&&!map.containsKey(fruits[j])){
                i=map.get(fruits[j-1]);
                map.clear();
                map.put(fruits[j-1],i);
            }
            if(fruits[j]!=fruits[j-1]){
                map.put(fruits[j],j);
            }
            max=Math.max(max,j-i+1);
        }
        return max;
    }
    public int minOperations(int[] nums) {
        int count=0;
        for (int i = 0; i < nums.length; i++) {
            int j=0;
            if(nums[i]==1) continue;
            while (j<3){
                if(i+j>=nums.length){
                    return -1;
                }
                nums[i+j]=nums[i+j]==0?1:0;
                j++;
            }
            count++;
        }
        return count;
    }
    public int[] searchRange(int[] nums, int target) {
        int index=binarySerach(nums,target);
        if(index==-1){
            return new int[]{-1,-1};
        }
        int left=index;
        int right=index;
        while (left-1>=0&&nums[left-1]==target){
            left--;
        }
        while (right+1<nums.length&&nums[right+1]==target){
            right++;
        }
        return new int[]{left,right};
    }
    public int binarySerach(int[] nums,int target){
        int left=0;
        int right=nums.length-1;
        while (left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]==target){
                return mid;
            }else if (nums[mid]<target){
                left=mid+1;
            }else {
                right=mid-1;
            }
        }
        return -1;
    }
    public int searchInsert(int[] nums, int target) {
        return binarySerach(nums,target);
    }
    public int smallestRangeI(int[] nums, int k) {
        int min=10001;
        int max=-1;
        for(int i=0;i<nums.length;i++){
            min=Math.min(min,nums[i]);
            max=Math.max(max,nums[i]);
        }
        min=min+Math.abs(k);
        max=max-Math.abs(k);
        return max<=min?0:max-min;
    }
//    public int countCompleteDayPairs(int[] hours) {
//        int[] mods=new int[24];
//        for (int i = 0; i < hours.length; i++) {
//            mods[hours[i]%24]++;
//        }
//        int ans=mods[12]*(mods[12]-1)/2+mods[0]*(mods[0]-1)/2;
//        for(int i=1;i<12;i++){
//            ans+=mods[i]*mods[24-i];
//        }
//        return ans;
//    }
    public long countCompleteDayPairs(int[] hours) {
        long[] mods=new long[24];
        for (int i = 0; i < hours.length; i++) {
            mods[hours[i]%24]++;
        }
        long ans=mods[12]*(mods[12]-1)/2+mods[0]*(mods[0]-1)/2;
        for(int i=1;i<12;i++){
            ans+=mods[i]*mods[24-i];
        }
        return ans;
    }
    public char binaryCharSerach(char[] letters,char target){
        int left=0;
        int right=letters.length-1;
        while (left<=right){
            int mid=left+(right-left)/2;
            if(letters[mid]==target){
                for(left=mid;left<letters.length;left++){
                    if(letters[left]!=target){
                        return letters[left];
                    }
                }
            }else if (letters[mid]<target){
                left=mid+1;
            }else {
                right=mid-1;
            }
        }
        return left<letters.length?letters[left]:letters[0];
    }
    public char nextGreatestLetter(char[] letters, char target) {
        return binaryCharSerach(letters,target);
    }
    public int zeroBinarySearch(int[] nums){
        int left=0;
        int right= nums.length-1;
        while (left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]==0){
                for(left=mid;left>=0;left--){
                    if(nums[left]!=0){
                        break;
                    }
                }
                for(right=mid;right<nums.length;right++){
                    if(nums[right]!=0){
                        break;
                    }
                }
                return Math.max(left+1,nums.length-right);
            }else if(nums[mid]<0){
                left=mid+1;
            }else {
                right=mid-1;
            }
        }
        return Math.max(left,nums.length-left);
    }
    public int maximumCount(int[] nums) {
        return zeroBinarySearch(nums);
    }
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        Arrays.sort(arr2);
        int ans=0;
        for(int i=0;i<arr1.length;i++){
            int low=arr1[i]-d;
            int high=arr1[i]+d;
            if(scopeBinarySearch(arr2,low,high)){
                ans++;
            }
        }
        return ans;
    }
    public boolean scopeBinarySearch(int[] nums,int low,int high){
        int left=0;
        int right=nums.length-1;
        while (left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]<=high&&nums[mid]>=low){
                return false;
            }else if(nums[mid]<low){
                left=mid+1;
            }else if(nums[mid]>high){
                right=mid-1;
            }
        }
        return true;
    }
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        Arrays.sort(potions);
        int[] ans=new int[spells.length];
        Map<Long,Integer>mp=new HashMap<>();
        for(int i=0;i<spells.length;i++){
//            int target=(int) Math.ceil(success/spells[i]);
            long target=(success+spells[i]-1)/spells[i];
            if (mp.containsKey(target)) {
                ans[i]=mp.get(target);
            }else {
                ans[i]=lagerNumByBinarySearch(potions,target);
                mp.put(target,ans[i]);
            }
        }
        return ans;
    }
    public int lagerNumByBinarySearch(int[] nums,long target){
        int left=0;
        int right=nums.length-1;
        while (left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]==target){
                for (left=mid;left>=0;left--){
                    if (nums[left]!=target){
                        break;
                    }
                }
                return nums.length-left-1;
            }else if(nums[mid]<target){
                left=mid+1;
            }else{
                right=mid-1;
            }
        }
        return nums.length-left;
    }
    public int climbStairs(int n) {
        int[] dp=new int[46];
        dp[1]=1;
        dp[2]=2;
        for(int i=3;i<46;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
    }
    public int minCostClimbingStairs(int[] cost) {
        int len=cost.length;
        int[] dp=new int[len+1];
        dp[0]=cost[0];
        dp[1]=cost[1];
        for(int i=2;i<len;i++){
            dp[i]=cost[i]+Math.min(dp[i-1],dp[i-2]);
        }
        return Math.min(dp[len-2],dp[len-1]);
    }
    public int combinationSum4(int[] nums, int target) {
        int[] dp=new int[target+1];
        Arrays.sort(nums);
        dp[0]=1;
        for (int i=1;i<=target;i++){
            int sum=0;
            for(int j=0;j<nums.length;j++){
                if(nums[j]>i){
                    break;
                }
                sum+=dp[i-nums[j]];
            }
            dp[i]=sum;
        }
        return dp[target];
    }
    public int countGoodStrings(int low, int high, int zero, int one) {
        int mod=1_000_000_007;
        int[] dp=new int[high+1];
        dp[0]=1;
        for(int i=1;i<=high;i++){
            int temp=0;
            temp=(temp+(i-zero>=0?dp[i-zero]:0))%mod;
            temp=(temp+(i-one>=0?dp[i-one]:0))%mod;
            dp[i]=temp;
        }
        int ans=0;
        for(int i=low;i<=high;i++){
            ans=(ans+dp[i])%mod;
        }
        return ans;
    }
    public int rob(int[] nums) {
        int[] dp=new int[nums.length];
        dp[0]=nums[0];
        if(nums.length<2){
            return dp[0];
        }
        dp[1]=Math.max(nums[0],nums[1]);
        for(int i=2;i<nums.length;i++){
            dp[i]=Math.max(dp[i-2]+nums[i],dp[i-1]);
        }
        return dp[nums.length-1];
    }
    public int deleteAndEarn(int[] nums) {
        int[] arr=new int[10001];
        for(int i=0;i<nums.length;i++){
            arr[nums[i]]+=nums[i];
        }
        int[] dp=new int[arr.length];
        dp[0]=0;
        dp[1]=arr[1];
        for(int i=2;i<arr.length;i++){
            dp[i]=Math.max(dp[i-1],dp[i-2]+arr[i]);
        }
        return dp[dp.length-1];
    }
    public int maxSubArray(int[] nums) {
        int[] dp=new int[nums.length];
        dp[0]=nums[0];
        int res=dp[0];
        for(int i=1;i<nums.length;i++){
            dp[i]=Math.max(dp[i-1],0)+nums[i];
            res=Math.max(dp[i],res);
        }
        return res;
    }
    public int minSubArray(int[] nums){
        int min=Integer.MIN_VALUE;
        int[] dp=new int[nums.length];
        dp[0]=nums[0];
        int res=dp[0];
        for(int i=1;i<nums.length;i++){
            dp[i]=Math.min(dp[i-1],0)+nums[i];
            res=Math.min(dp[i],res);
        }
        return res;
    }
    public int maximumCostSubstring(String s, String chars, int[] vals) {
        int length = s.length();
        int[] nums=new int[length];
        for(int i=0;i<length;i++){
            char c=s.charAt(i);
            int index = chars.indexOf(c);
            if(index==-1){
                nums[i]=c-'a'+1;
            }else {
                nums[i]=vals[index];
            }
        }
        return Math.max(0,maxSubArray(nums));
    }
    public int maxAbsoluteSum(int[] nums) {
        int max=maxSubArray(nums);
        int min=minSubArray(nums);
        return Math.max(Math.abs(max),Math.abs(min));
    }
    public int kkConcatenationMaxSum(int[] arr, int k){
        int mod=1_000_000_007;
        if(k==1){
            return Math.max(0,maxSubArraymod(arr,mod));
        }
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=(sum+arr[i])%mod;
        }
        int[] nums=Arrays.copyOf(arr,arr.length*2);
        for(int i=0;i<arr.length;i++){
            nums[arr.length+i]=arr[i];
        }
        int max=maxSubArraymod(nums,mod)%mod;
        int res=((k-2)*sum)%mod;
        res=(res+max)%mod;
        return res;
    }
    public int maxSubArraymod(int[] nums,int mod) {
        int[] dp=new int[nums.length];
        dp[0]=nums[0];
        int res=dp[0];
        for(int i=1;i<nums.length;i++){
            dp[i]=(Math.max(dp[i-1],0)+nums[i])%mod;
            res=Math.max(dp[i],res)%mod;
        }
        return res;
    }
    public int[] twoSum(int[] numbers, int target) {
        int left=0,right=numbers.length-1;
        while (left<right){
            int sum=numbers[left]+numbers[right];
            if(sum>target){
                right--;
            }else if(sum<target){
                left++;
            }else {
                return new int[]{left+1,right+1};
            }
        }
        return null;
    }

}
