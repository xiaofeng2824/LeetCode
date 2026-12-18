import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

// 注意类名必须为 Main, 不要有任何 package xxx 信息
public class Main {

    public static boolean isIsomorphic(String s, String t) {

        if (s.length() < 2) {
            return true;
        }

        Map<Character, Character> mapS = new HashMap<>();
        Map<Character, Character> mapT = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char chars = s.charAt(i);
            char chart = t.charAt(i);
            if (mapS.containsKey(chars) && mapS.get(chars) != chart) {
                return false;
            }
            if (mapT.containsKey(chart) && mapT.get(chart) != chars) {
                return false;
            }

                
            mapS.put(chars, chart);
            mapT.put(chart, chars);
            

        }
        return true;
    }

    public static void main(String[] args) {
        String s1 = "paper";
        String s2 = "title";
        System.out.println(isIsomorphic(s1, s2));
        System.out.println(isIsomorphic("badc", "baba"));
    }
}