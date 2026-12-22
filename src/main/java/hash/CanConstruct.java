package hash;

import java.util.HashSet;
import java.util.Set;

public class CanConstruct {
    public static boolean canConstruct(String ransomNote, String magazine) {
        Set<Character> set = new HashSet<>();
        char[] arrs = magazine.toCharArray();
        for (int i = 0; i < arrs.length; i++) {
            set.add(arrs[i]);
        }

        for (int i = 0; i < ransomNote.length(); i++) {
            if (!set.contains(ransomNote.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String s = "aa", t = "aab";
        System.out.println(canConstruct(s, t));
    }
}
