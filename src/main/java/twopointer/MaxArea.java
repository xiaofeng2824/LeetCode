package twopointer;

import utils.ArrayUtils;

/**
 * https://leetcode.cn/problems/container-with-most-water/description/
 * MaxArea
 */
public class MaxArea {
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
