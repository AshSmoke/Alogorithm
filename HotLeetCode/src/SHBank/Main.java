package SHBank;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        input = input.trim();
        if (input.startsWith("[") && input.endsWith("]")) {
            input = input.substring(1, input.length() - 1);
        }
        if (input.trim().isEmpty()) {
            System.out.println("[]");
            scanner.close();
            return;
        }
        String[] parts = input.split(",");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i].trim());
        }
        // 转换为区间表示
        List<String> result = convertToIntervals(nums);
        // 直接输出结果，不包含任何提示信息
        System.out.println(result);
        StringBuilder sb=new StringBuilder();
        sb.append("[");
        for (int i = 0; i < result.size()-1; i++) {
            sb.append(result.get(i)).append(",");
        }
        sb.append(result.get(result.size()-1)).append("]");
        System.out.println(sb.toString());
        scanner.close();
    }

    public static List<String> convertToIntervals(int[] nums) {
        List<String> result = new ArrayList<>();
        if (nums == null || nums.length == 0) {
            return result;
        }

        int start = nums[0];
        int end = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == end + 1) {
                end = nums[i];
            } else {
                if (start == end) {
                    result.add(String.valueOf(start));
                } else {
                    result.add(start + "->" + end);
                }
                start = nums[i];
                end = nums[i];
            }
        }

        if (start == end) {
            result.add(String.valueOf(start));
        } else {
            result.add(start + "->" + end);
        }

        return result;
    }
}