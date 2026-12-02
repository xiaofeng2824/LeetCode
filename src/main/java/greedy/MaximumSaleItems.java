package greedy;

import java.util.Arrays;

/**
 * https://leetcode.cn/problems/maximum-number-of-items-from-sale-ii/?envType=daily-question&envId=2026-11-28
 * MaximumSaleItems
 * 
 * 
代码
测试用例
测试结果
测试结果
Leet
3947. 购买最多物品数目 II
中等
相关标签
premium lock icon
相关企业
提示
给你一个二维整数数组 items，其中 items[i] = [factori, pricei] 表示下标为 i 的物品。同时给你一个整数 budget。

每种物品都有无限个可供购买。你可以购买任意数量的任意物品，但购买物品的总花费最多为 budget。

购买物品后，你可以根据以下规则获得免费的物品：

购买的每一份物品 i 最多 可以让你获得 一份 免费的其他物品 j。
免费物品必须满足 i != j 且 factori 可以整除 factorj。
对于每个有序对 (i, j)，无论你购买了多少个物品 i，你从物品 i 的购买中 最多只能一次 免费获得物品 j。
如果免费物品 j 是通过购买不同种类的物品获得的，那么同一种物品 j 可以被免费获得多次。
返回你在购买物品花费最多为 budget 的前提下，能够获得的 物品最大总数 ，包括购买的物品和免费的物品。

 

示例 1：

输入： items = [[1,6],[2,4],[3,5]], budget = 19

输出： 5

解释：

你可以购买 2 个物品 0 和 1 个物品 1，总花费为 2 * 6 + 4 = 16，不超过 budget = 19。
购买的其中 1 个物品 0 可以免费获得 1 个物品 1，因为 factor0 = 1 可以整除 factor1 = 2。
购买的另一个物品 0 可以免费获得 1 个物品 2，因为 factor0 = 1 可以整除 factor2 = 3。
你最终拥有 3 个购买的物品和 2 个免费物品，总共 5 个物品。
示例 2：

输入： items = [[2,8],[1,10],[6,6],[4,12],[5,20],[5,17]], budget = 35

输出： 7

解释：

你可以购买 2 个物品 0、1 个物品 1 以及 1 个物品 2，总花费为 2 * 8 + 10 + 6 = 32，不超过 budget = 35。
购买的其中 1 个物品 0 可以免费获得 1 个物品 2，因为 factor0 = 2 可以整除 factor2 = 6。
购买的另一个物品 0 可以免费获得 1 个物品 3，因为 factor0 = 2 可以整除 factor3 = 4。
购买的 1 个物品 1 可以免费获得 1 个物品 2，因为 factor1 = 1 可以整除 factor2 = 6。
购买物品 2 没有获得免费物品，因为 factor2 = 6 不能整除任何其他物品的 factor。
你最终拥有 4 个购买的物品和 3 个免费物品，总共 7 个物品。
 */

/*
 * ============================== 解题思路 ==============================
 *
 * 一、把"免费"折算成每份购买的价值
 *
 * 免费次数与其它物品无关：记 c[i] = 满足 i != j 且 factor[i] | factor[j] 的 j 的个数。
 * 那么第 1..c[i] 次购买物品 i，每次都能白嫖 1 份（共 2 份）；之后每次只有 1 份。
 * 即买 k 份物品 i 得到 k + min(k, c[i]) 份。于是原题变成：
 *     Σ k[i] * price[i] <= budget，最大化 Σ (k[i] + min(k[i], c[i]))，各物品之间完全独立。
 *
 * 二、最优解的形状（贪心 + 交换论证）
 *
 * 按价格升序排列后，一定存在一个最优解满足：
 *   1. 被"买满"的（即买了 c[i] 份、把这 c[i] 次白嫖机会全吃掉的）物品是一个价格前缀；
 *   2. 所有"单份"购买（多余份数）都发生在最便宜的那种物品上。
 *
 * 交换论证：
 *   - 若把一份购买从贵的物品 j 挪到更便宜的、还没买满的物品 i，花费变小，而 i 的那份从 1 份变 2 份，
 *     价值不降 —— 所以双倍份数总能用"最便宜的前缀"来吃满；
 *   - 若某份单份购买来自物品 j，而存在更便宜却没买满的物品 i，把它挪到 i 上：花费变小、价值 +1，
 *     矛盾 —— 所以单份购买只会发生在最便宜的那种物品上（先把它的 c[1] 份买满，之后每份都只有 1 份）。
 *
 * 三、只剩一个参数：d = 吃到的白嫖/双倍份数
 *
 * 记按价格升序的 c 前缀和 preCnt[t]、花费前缀和 preCost[t]。买下前 t 种物品全部的 c 份，
 * 花费 preCost[t]、得到 2 * preCnt[t] 份。d 落在某一段内时，花费 cost(d) 是 d 的线性函数（斜率就是该段单价 p），
 * 剩余的钱全买最便宜物品的单份，答案 = 2d + floor((budget - cost(d)) / p_min)
 * （要求 d >= c[1]，否则最便宜的那种还没买满，买不到它的单份）。
 * 每段内 2d + floor((budget - cost(d)) / p_min) 对 d 单调，方向由 2 * p_min - p 的符号决定：
 *   p < 2 * p_min 时递增（越往后吃双倍越划算），p > 2 * p_min 时递减（不如把钱留去买 p_min 的单份）。
 * 所以每段最优只在端点取得，只需枚举 O(n) 个端点即可。
 *
 * 四、复杂度
 *
 * 调和级数筛出 c[i]：O(n log n)（factor[i] <= n）；排序 O(n log n)；枚举端点 O(n)。
 * 总 O(n log n)，空间 O(n)。注意花费前缀和要用 long 并截断，避免 1e19 级溢出。
 * 答案上界是 2 * budget <= 2e9，溢不出 int（平台若要求 int，把返回类型改一下即可）。
 */

public class MaximumSaleItems {

    public static void main(String[] args) {
        // 5
        System.out.println(maximumSaleItems(new int[][]{{1, 6}, {2, 4}, {3, 5}}, 19));
        // 7
        System.out.println(maximumSaleItems(new int[][]{{2, 8}, {1, 10}, {6, 6}, {4, 12}, {5, 20}, {5, 17}}, 35));
    }

    /**
     * @param items  items[i] = [factor, price]
     * @param budget 最多花费
     * @return 能获得的物品最大总数（购买 + 免费）
     */
    public static long maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] factor = new int[n];
        long[] price = new long[n];
        int maxFactor = 1;
        for (int i = 0; i < n; i++) {
            factor[i] = items[i][0];
            price[i] = items[i][1];
            maxFactor = Math.max(maxFactor, factor[i]);
        }

        // multiples[f] = factor 是 f 的倍数的物品个数
        // factor[i] <= n <= 1e5，调和级数枚举倍数：O(n log n)
        int[] multiples = new int[maxFactor + 1];
        for (int i = 0; i < n; i++) {
            multiples[factor[i]]++;
        }
        for (int f = 1; f <= maxFactor; f++) {
            int sum = 0;
            for (int m = f; m <= maxFactor; m += f) {
                sum += multiples[m]; // m > f 时还没被覆盖，仍是原始计数
            }
            multiples[f] = sum;
        }

        // 按价格升序
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Long.compare(price[a], price[b]));

        // preCnt[t] / preCost[t]：前 t 种物品"买满"（各买 c[i] 份）后的双倍份数 / 花费
        long[] preCnt = new long[n + 1];
        long[] preCost = new long[n + 1];
        long cap = budget + 1L; // 花费超过 budget 之后截断，避免溢出
        for (int t = 1; t <= n; t++) {
            int i = order[t - 1];
            long c = multiples[factor[i]] - 1; // 排除自己
            preCnt[t] = preCnt[t - 1] + c;
            preCost[t] = Math.min(cap, preCost[t - 1] + c * price[i]);
        }

        // dMax：预算内最多能吃到多少个双倍份
        long dMax = preCnt[n];
        if (preCost[n] > budget) {
            for (int t = 1; t <= n; t++) {
                if (preCost[t] > budget) {
                    long canBuy = (budget - preCost[t - 1]) / price[order[t - 1]];
                    dMax = preCnt[t - 1] + Math.min(canBuy, preCnt[t] - preCnt[t - 1]);
                    break;
                }
            }
        }

        long minPrice = price[order[0]];
        long freeOfMin = preCnt[1]; // 最便宜那种物品的白嫖次数
        long ans = 0;
        // 枚举每一段的两个端点
        for (int t = 1; t <= n; t++) {
            long lo = preCnt[t - 1];
            if (lo > dMax) {
                break;
            }
            long hi = Math.min(preCnt[t], dMax);
            long p = price[order[t - 1]];
            long costLo = preCost[t - 1];
            long costHi = costLo + (hi - lo) * p; // hi <= dMax，故 costHi <= budget
            ans = Math.max(ans, total(lo, costLo, budget, minPrice, freeOfMin));
            ans = Math.max(ans, total(hi, costHi, budget, minPrice, freeOfMin));
        }
        return ans;
    }

    /**
     * 吃了 doubles 个双倍份、花掉 cost 之后，剩余的钱全去买最便宜物品的单份。
     * 注意：最便宜的那种物品必须先买满 c[1] 份（即 doubles >= freeOfMin），才能继续买它的单份。
     */
    private static long total(long doubles, long cost, long budget, long minPrice, long freeOfMin) {
        long res = 2 * doubles;
        if (doubles >= freeOfMin) {
            res += (budget - cost) / minPrice;
        }
        return res;
    }
}
