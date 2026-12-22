package hash;

import java.util.ArrayList;
import java.util.List;

import utils.ArrayUtils;

/**
 * https://leetcode.cn/problems/find-all-numbers-disappeared-in-an-array/description/
 * FindDisappearedNumbers
 */
public class FindDisappearedNumbers {
    public static List<Integer> findDisappearedNumbers(int[] nums) {
        int[] arr = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            arr[nums[i]] = 1;
        }
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= nums.length; i++) {
            if (arr[i] != 1) {
                list.add(i);
            }
        }
        return list;
    }

    public static void main(String[] args) {
        int[] nums = ArrayUtils.stringToArray("[4,3,2,7,8,2,3,1]");
        List<Integer> list = findDisappearedNumbers(nums);
        System.out.println(list);
    }
}
