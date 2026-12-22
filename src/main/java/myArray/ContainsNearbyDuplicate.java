
package myArray;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import utils.ArrayUtils;

/**
 * 
 * ContainsNearbyDuplicate
 * https://leetcode.cn/problems/contains-duplicate-ii/description/
 */
public class ContainsNearbyDuplicate {

    // 暴力解法
    public static boolean containsNearbyDuplicate(int[] nums, int k) {
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j] && Math.abs(i - j) <= k) {
                    return true;
                }
            }
        }
        return false;
    }

    // 优化版本解法1
    public static boolean containsNearbyDuplicate2(int[] nums, int k) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int value = nums[i];
            if (map.containsKey(value)) {
                map.get(value).add(i);
            } else {
                List<Integer> list = new ArrayList<>();
                list.add(i);
                map.put(value, list);
            }
        }

        for (Integer key : map.keySet()) {
            List<Integer> list = map.get(key);
            if (list.size() >= 2) {
                Collections.sort(list);
                for (int i = 0; i < list.size() - 1; i++) {
                    if (Math.abs(list.get(i) - list.get(i + 1)) <= k) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    // 最优解法3
    public boolean containsNearbyDuplicate3(int[] nums, int k) {
        Map<Integer, Integer> last = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            if (last.containsKey(x) && i - last.get(x) <= k) {
                return true;
            }
            last.put(x, i);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums = ArrayUtils.stringToArray("[1,2,3,1]");
        int k = 3;
        System.out.println(containsNearbyDuplicate(nums, k));
        System.out.println(containsNearbyDuplicate2(nums, k));
    }

}