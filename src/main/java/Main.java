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

    public static int maxArea(int[] height) {

        int maxArea = 0;
        int l = 0, r = height.length - 1;
        while (l < r) {
            int area = Math.min(height[l], height[r]) * (r - l);
            maxArea = Math.max(maxArea, area);
            if (height[l] > height[r]) {
                r--;
            } else {
                l++;
            }

        }
        return maxArea;
    }

    public static void main(String[] args) {
        // int[] heights = ArrayUtils.stringToArray("[1,8,6,2,5,4,8,3,7]");
        int[] heights = ArrayUtils.stringToArray("[1,1]");
        System.out.println(maxArea(heights));
    }
}