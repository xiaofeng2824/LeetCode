package myString;

/**
 * https://leetcode.cn/problems/replace-all-digits-with-characters/?envType=daily-question&envId=2026-12-13
 * 将所有数字用字符替换
 */
public class ReplaceDigits {

    public static String replaceDigits(String s) {

        // 边界判断
        if (s == null || s.isEmpty()) {
            return s;
        }
        char[] charArray = s.toCharArray();

        for (int i = 0; i < s.length() - 1; i = i + 2) {
            charArray[i + 1] = (char) (charArray[i] + charArray[i + 1] - '0');
        }

         return String.valueOf(charArray);
    }

    public static void main(String[] args) {
        // String s = "a1c1e1";
        
    }
}