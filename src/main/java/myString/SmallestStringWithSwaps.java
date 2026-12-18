package myString;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * https://leetcode.cn/problems/smallest-string-with-swaps/?envType=daily-question&envId=2026-12-02
 * SmallestStringWithSwaps
 */
public class SmallestStringWithSwaps {
    /**
     * 并查集
     * 
     * @param s
     * @param pairs
     * @return
     */
    public static String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        // 1. 初始化并查集
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // 2. 合并同组的元素
        for (int i = 0; i < pairs.size(); i++) {
            List<Integer> pair = pairs.get(i);
            int pa = fundParent(parent, pair.get(0));
            int pb = fundParent(parent, pair.get(1));
            // 两者不是同一个祖先，那么合并成同一组
            if (pa != pb) {
                parent[pa] = pb;
            }
        }

        // 3. 按照组长分组
        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            groups.computeIfAbsent(fundParent(parent, i), k -> new ArrayList<>()).add(i);
        }

        // 4.每组元素排序
        char[] ans = s.toCharArray();
        for (List<Integer> idxList : groups.values()) {
            char[] cards = new char[idxList.size()];
            for (int k = 0; k < cards.length; k++) {
                cards[k] = s.charAt(idxList.get(k));
            }
            // 排序
            Arrays.sort(cards);
            for (int k = 0; k < cards.length; k++) {
                ans[idxList.get(k)] = cards[k];
            }
        }
        return new String(ans);
    }

    /**
     * 找出当前元素在并查集中的祖先
     * 
     * @param parent
     * @param x
     * @return
     */
    public static int fundParent(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    public static void main(String[] args) {

        String s = "dcab";
        // List<List<Integer>> pairs = List.of(
        //         List.of(0, 3),
        //         List.of(1, 2));

        // System.out.println(smallestStringWithSwaps(s, pairs));
    }
}
