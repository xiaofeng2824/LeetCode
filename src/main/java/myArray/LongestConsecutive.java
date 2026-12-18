package myArray;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * https://leetcode.cn/problems/longest-consecutive-sequence
 */
public class LongestConsecutive {

    public static void main(String[] args) {

        // int[] nums = {100,4,200,1,3,2};
        // int[] nums = {0,3,7,2,5,8,4,6,0,1};
        int[] nums = { 1, 2, 0, 1 };
        int len = longestConsecutive(nums);
        System.out.println(len);

    }

    public static int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;
        if (nums.length == 1)
            return 1;

        Arrays.sort(nums);

        int len = 0, start = 0, end = 0;
        while (end < nums.length - 1) {
            if (nums[end] == nums[end + 1] - 1) {
                end++;
            } else if (nums[end] == nums[end + 1]) {
                start++;
                end++;
            } else {
                start = end = end + 1;
            }
            len = Math.max(len, end - start + 1);
        }
        return len;
    }

    public static int longestConsecutive2(int[] nums) {
        // 边界处理
        if (nums.length < 2) {
            return nums.length;
        }

        Set<Integer> set = new HashSet<Integer>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        Object[] singleArr = set.toArray();
        Arrays.sort(singleArr);

        int max = 1;
        int temp = 1;
        for (Object i : singleArr) {
            int j = (int) i;
            if (set.contains(j + 1)) {
                temp++;
                if (temp > max) {
                    max = temp;
                }
            } else {
                temp = 1;
            }
        }
        return max;
    }

    public static int longestConsecutive3(int[] nums) {
        // 边界处理
        if (nums.length < 2) {
            return nums.length;
        }

        Set<Integer> set = new HashSet<Integer>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        int max = 1;
        for (int num : set) {
            // 开头
            if (!set.contains(num - 1)) {
                int tempStep = 1;
                int p = num;
                while (set.contains(p + 1)) {
                    tempStep++;
                    p++;
                }
                if (tempStep > max) {
                    max = tempStep;
                }
            }
        }
        return max;
    }

}
