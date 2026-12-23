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

    public static int lengthOfLongestSubstring(String s) {

        // 边界处理
        if (s.length() < 2) {
            return s.length();
        }
        int res = 0, l = 0, r = 0;
        while (r < s.length() - 1) {
            if (!s.substring(l, r + 1).contains(s.charAt(r + 1) + "")) {
                r++;
            } else {
                r++;
                l = l + s.substring(l, r + 1).indexOf(s.charAt(r)) + 1;
            }
            res = Math.max(res, r - l + 1);
        }
        return res;
    }

    public static void main(String[] args) {

        System.out.println(lengthOfLongestSubstring("abcabcbb"));
        System.out.println(lengthOfLongestSubstring("bbbbb"));
        System.out.println(lengthOfLongestSubstring("pwwkew"));
    }
}