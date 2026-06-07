package Hot100;

public class Main {
    public static Solution solution = new Solution();
    public static void main(String[] args) {
        longestConsecutiveTest();
    }
    public static void longestConsecutiveTest(){
        int longestConsecutive = solution.longestConsecutive(new int[]{100, 4, 200, 1, 3, 2});
        System.out.println(longestConsecutive);
    }
}
