package hash;

import java.util.HashMap;
import java.util.Map;

public class MajorityElement {
    public static int majorityElement(int[] nums) {
        if (nums.length < 2) {
            return nums[0];
        }

        Map<Integer, Integer> map = new HashMap();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        int max = 0;
        int maxValue = 0;
        for (int key : map.keySet()) {
            if (map.get(key) > max) {
                max = Math.max(max, map.get(key));
                maxValue = key;
            }
        }
        return maxValue;
    }

    public static void main(String[] args) {
        int[] nums = { 2, 2, 1, 1, 1, 2, 2 };
        System.out.println(majorityElement(nums));

    }
}
