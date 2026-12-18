import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

// 注意类名必须为 Main, 不要有任何 package xxx 信息
public class Main {

    public static int longestConsecutive(int[] nums) {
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

    public static int longestConsecutive2(int[] nums) {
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

    public static void main(String[] args) {
        int[] nums = { 1, 0, 1, 2 };
        System.out.println(longestConsecutive(nums));
        System.out.println(longestConsecutive2(nums));
    }
}