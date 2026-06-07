package SHBank;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ArrayToIntervals {
    public static List<String> convertToIntervals(int[] nums) {
        List<String> result = new ArrayList<>();
        if (nums == null || nums.length == 0) {
            return result;
        }

        int start = nums[0];
        int end = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == end + 1) {
                // 连续，更新end
                end = nums[i];
            } else {
                // 不连续，将之前的区间或单个数字加入结果
                if (start == end) {
                    result.add(String.valueOf(start));
                } else {
                    result.add(start + ">" + end);
                }
                // 重置start和end
                start = nums[i];
                end = nums[i];
            }
        }

        // 处理最后一个区间或数字
        if (start == end) {
            result.add(String.valueOf(start));
        } else {
            result.add(start + ">" + end);
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("请输入有序整数数组（格式如：[1,2,3,-4]）：");
        String input = scanner.nextLine();

        // 处理输入格式：去除方括号，按逗号分割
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

        try {
            for (int i = 0; i < parts.length; i++) {
                nums[i] = Integer.parseInt(parts[i].trim());
            }
        } catch (NumberFormatException e) {
            System.out.println("输入格式错误！请确保输入的是整数数组。");
            scanner.close();
            return;
        }

        // 转换为区间表示
        List<String> result = convertToIntervals(nums);

        // 输出结果
        System.out.println("区间表示结果：");
        System.out.println(result);

        scanner.close();
    }
}