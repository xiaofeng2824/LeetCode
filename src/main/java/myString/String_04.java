package myString;

import java.util.Arrays;

/*
 * 有效的字母异位词
 * */
public class String_04 {
    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagarma";
        boolean flag = isAnagram(s, t);
        System.out.println(flag);
    }

    // 优化解法
    public static boolean isAnagram(String s, String t) {

        // 累计字母表在字母表数据中的次数
        int[] alphabet = new int[26];
        for (int i = 0; i < s.length(); i++)
            alphabet[s.charAt(i) - 'a']++;

        // 相同的字母 -1
        for (int i = 0; i < t.length(); i++)
            alphabet[t.charAt(i) - 'a']--;

        // 最后校验字母表是否都是0
        for (int i : alphabet)
            if (i != 0)
                return false;
        return true;
    }

    // 普通解法
    public static boolean isAnagram2(String s, String t) {
        // 边界条件处理
        if (s.length() != t.length()) {
            return false;
        }

        char[] arrs = s.toCharArray();
        char[] arrt = t.toCharArray();
        Arrays.sort(arrs);
        Arrays.sort(arrt);

        for (int i = 0; i < arrs.length; i++) {
            if (arrs[i] != arrt[i]) {
                return false;
            }
        }
        return true;
    }
}