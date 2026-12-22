import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

import utils.ArrayUtils;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

// 注意类名必须为 Main, 不要有任何 package xxx 信息
public class Main {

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