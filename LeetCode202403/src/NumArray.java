import java.math.BigInteger;
import java.util.Arrays;

public class NumArray {
    private int[] nums;
    public NumArray(int[] nums) {
        this.nums=Arrays.copyOf(nums,nums.length);
    }

    public int sumRange(int left, int right) {
        int sum=0;
        for(int i=left;i<=right;i++){
            sum+=this.nums[i];
        }
        return sum;
    }

}
