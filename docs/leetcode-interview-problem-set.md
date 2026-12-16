# LeetCode 面试高频题集（分类版）

> 以 **LeetCode 热题 100** 为主干，补充 **50 道**面试经典 150 / 高频题，共 **150 题**；另附 **55 道**扩展选刷。
> 优先级为面试导向的整理；**状态列统一留空**，方便你按自己的进度填写。点击题目可直接打开 LeetCode。

## 一、速览

- 主清单 **150 题**：P0 必刷 **53** 道、P1 高频 **88** 道、P2 进阶 **9** 道
- 扩展选刷 **55** 题（更偏 Hard / 低频 / 设计类，时间充足再刷）
- **状态列留空**，可自行填写（如：未做 / 复习中 / 已掌握）

### 优先级定义

- **P0 必刷**：面试最高频，必须能在 25 分钟内独立写对，**先刷这些**
- **P1 高频**：常见中等题，覆盖主要模式，P0 刷完接着刷
- **P2 进阶**：Hard 或低频加分项，冲刺阶段再看

### 建议刷法

1. **按分类块刷**，不要按题号刷：同一模式连续做 3-5 题，形成模板。
2. **每天 2-3 题**：1 道新题 + 1 道旧题重做（限时 20 分钟）+ 1 道变体或复盘。
3. **间隔复习**：做完后第 3、7、14 天各重做一次；重做时先口述思路再写代码。
4. 每道题记三行：**模式 / 触发条件 / 我为什么没想到**。

## 二、主题集（150 题）

### 哈希 / 计数（4）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 状态 |
|---:|---|---|---|---|---|
| 1 | [两数之和](https://leetcode.cn/problems/two-sum/) | 简单 | P0 | 热100 |  |
| 49 | [字母异位词分组](https://leetcode.cn/problems/group-anagrams/) | 中等 | P0 | 热100 |  |
| 128 | [最长连续序列](https://leetcode.cn/problems/longest-consecutive-sequence/) | 中等 | P0 | 热100 |  |
| 169 | [多数元素](https://leetcode.cn/problems/majority-element/) | 简单 | P1 | 热100 |  |

### 双指针 / 滑动窗口（15）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 状态 |
|---:|---|---|---|---|---|
| 283 | [移动零](https://leetcode.cn/problems/move-zeroes/) | 简单 | P0 | 热100 |  |
| 11 | [盛最多水的容器](https://leetcode.cn/problems/container-with-most-water/) | 中等 | P0 | 热100 |  |
| 15 | [三数之和](https://leetcode.cn/problems/3sum/) | 中等 | P0 | 热100 |  |
| 42 | [接雨水](https://leetcode.cn/problems/trapping-rain-water/) | 困难 | P1 | 热100 |  |
| 3 | [无重复字符的最长子串](https://leetcode.cn/problems/longest-substring-without-repeating-characters/) | 中等 | P0 | 热100 |  |
| 438 | [找到字符串中所有字母异位词](https://leetcode.cn/problems/find-all-anagrams-in-a-string/) | 中等 | P1 | 热100 |  |
| 239 | [滑动窗口最大值](https://leetcode.cn/problems/sliding-window-maximum/) | 困难 | P1 | 热100 |  |
| 76 | [最小覆盖子串](https://leetcode.cn/problems/minimum-window-substring/) | 困难 | P1 | 热100 |  |
| 75 | [颜色分类](https://leetcode.cn/problems/sort-colors/) | 中等 | P1 | 热100 |  |
| 26 | [删除有序数组中的重复项](https://leetcode.cn/problems/remove-duplicates-from-sorted-array/) | 简单 | P0 | 补充 |  |
| 167 | [两数之和 II - 输入有序数组](https://leetcode.cn/problems/two-sum-ii-input-array-is-sorted/) | 中等 | P1 | 补充 |  |
| 209 | [长度最小的子数组](https://leetcode.cn/problems/minimum-size-subarray-sum/) | 中等 | P0 | 补充 |  |
| 567 | [字符串的排列](https://leetcode.cn/problems/permutation-in-string/) | 中等 | P1 | 补充 |  |
| 680 | [验证回文串 II](https://leetcode.cn/problems/valid-palindrome-ii/) | 简单 | P1 | 补充 |  |
| 977 | [有序数组的平方](https://leetcode.cn/problems/squares-of-a-sorted-array/) | 简单 | P1 | 补充 |  |

### 数组 / 前缀和 / 矩阵（11）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 状态 |
|---:|---|---|---|---|---|
| 560 | [和为 K 的子数组](https://leetcode.cn/problems/subarray-sum-equals-k/) | 中等 | P0 | 热100 |  |
| 53 | [最大子数组和](https://leetcode.cn/problems/maximum-subarray/) | 中等 | P0 | 热100 |  |
| 56 | [合并区间](https://leetcode.cn/problems/merge-intervals/) | 中等 | P0 | 热100 |  |
| 189 | [轮转数组](https://leetcode.cn/problems/rotate-array/) | 中等 | P1 | 热100 |  |
| 238 | [除自身以外数组的乘积](https://leetcode.cn/problems/product-of-array-except-self/) | 中等 | P1 | 热100 |  |
| 41 | [缺失的第一个正数](https://leetcode.cn/problems/first-missing-positive/) | 困难 | P2 | 热100 |  |
| 73 | [矩阵置零](https://leetcode.cn/problems/set-matrix-zeroes/) | 中等 | P1 | 热100 |  |
| 54 | [螺旋矩阵](https://leetcode.cn/problems/spiral-matrix/) | 中等 | P1 | 热100 |  |
| 48 | [旋转图像](https://leetcode.cn/problems/rotate-image/) | 中等 | P1 | 热100 |  |
| 240 | [搜索二维矩阵 II](https://leetcode.cn/problems/search-a-2d-matrix-ii/) | 中等 | P1 | 热100 |  |
| 57 | [插入区间](https://leetcode.cn/problems/insert-interval/) | 中等 | P1 | 补充 |  |

### 二分查找（9）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 状态 |
|---:|---|---|---|---|---|
| 35 | [搜索插入位置](https://leetcode.cn/problems/search-insert-position/) | 简单 | P0 | 热100 |  |
| 74 | [搜索二维矩阵](https://leetcode.cn/problems/search-a-2d-matrix/) | 中等 | P0 | 热100 |  |
| 34 | [在排序数组中查找元素的第一个和最后一个位置](https://leetcode.cn/problems/find-first-and-last-position-of-element-in-sorted-array/) | 中等 | P0 | 热100 |  |
| 33 | [搜索旋转排序数组](https://leetcode.cn/problems/search-in-rotated-sorted-array/) | 中等 | P0 | 热100 |  |
| 153 | [寻找旋转排序数组中的最小值](https://leetcode.cn/problems/find-minimum-in-rotated-sorted-array/) | 中等 | P1 | 热100 |  |
| 4 | [寻找两个正序数组的中位数](https://leetcode.cn/problems/median-of-two-sorted-arrays/) | 困难 | P1 | 热100 |  |
| 287 | [寻找重复数](https://leetcode.cn/problems/find-the-duplicate-number/) | 中等 | P1 | 热100 |  |
| 278 | [第一个错误的版本](https://leetcode.cn/problems/first-bad-version/) | 简单 | P1 | 补充 |  |
| 875 | [爱吃香蕉的珂珂](https://leetcode.cn/problems/koko-eating-bananas/) | 中等 | P1 | 补充 |  |

### 栈 / 单调栈（8）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 状态 |
|---:|---|---|---|---|---|
| 20 | [有效的括号](https://leetcode.cn/problems/valid-parentheses/) | 简单 | P0 | 热100 |  |
| 394 | [字符串解码](https://leetcode.cn/problems/decode-string/) | 中等 | P1 | 热100 |  |
| 739 | [每日温度](https://leetcode.cn/problems/daily-temperatures/) | 中等 | P1 | 热100 |  |
| 84 | [柱状图中最大的矩形](https://leetcode.cn/problems/largest-rectangle-in-histogram/) | 困难 | P2 | 热100 |  |
| 71 | [简化路径](https://leetcode.cn/problems/simplify-path/) | 中等 | P1 | 补充 |  |
| 150 | [逆波兰表达式求值](https://leetcode.cn/problems/evaluate-reverse-polish-notation/) | 中等 | P1 | 补充 |  |
| 496 | [下一个更大元素 I](https://leetcode.cn/problems/next-greater-element-i/) | 简单 | P1 | 补充 |  |
| 503 | [下一个更大元素 II](https://leetcode.cn/problems/next-greater-element-ii/) | 中等 | P1 | 补充 |  |

### 链表（15）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 状态 |
|---:|---|---|---|---|---|
| 160 | [相交链表](https://leetcode.cn/problems/intersection-of-two-linked-lists/) | 简单 | P0 | 热100 |  |
| 206 | [反转链表](https://leetcode.cn/problems/reverse-linked-list/) | 简单 | P0 | 热100 |  |
| 234 | [回文链表](https://leetcode.cn/problems/palindrome-linked-list/) | 简单 | P1 | 热100 |  |
| 141 | [环形链表](https://leetcode.cn/problems/linked-list-cycle/) | 简单 | P0 | 热100 |  |
| 142 | [环形链表 II](https://leetcode.cn/problems/linked-list-cycle-ii/) | 中等 | P1 | 热100 |  |
| 21 | [合并两个有序链表](https://leetcode.cn/problems/merge-two-sorted-lists/) | 简单 | P0 | 热100 |  |
| 2 | [两数相加](https://leetcode.cn/problems/add-two-numbers/) | 中等 | P1 | 热100 |  |
| 19 | [删除链表的倒数第 N 个结点](https://leetcode.cn/problems/remove-nth-node-from-end-of-list/) | 中等 | P1 | 热100 |  |
| 24 | [两两交换链表中的节点](https://leetcode.cn/problems/swap-nodes-in-pairs/) | 中等 | P1 | 热100 |  |
| 138 | [随机链表的复制](https://leetcode.cn/problems/copy-list-with-random-pointer/) | 中等 | P1 | 热100 |  |
| 148 | [排序链表](https://leetcode.cn/problems/sort-list/) | 中等 | P1 | 热100 |  |
| 23 | [合并 K 个升序链表](https://leetcode.cn/problems/merge-k-sorted-lists/) | 困难 | P1 | 热100 |  |
| 25 | [K 个一组翻转链表](https://leetcode.cn/problems/reverse-nodes-in-k-group/) | 困难 | P2 | 热100 |  |
| 143 | [重排链表](https://leetcode.cn/problems/reorder-list/) | 中等 | P0 | 补充 |  |
| 82 | [删除排序链表中的重复元素 II](https://leetcode.cn/problems/remove-duplicates-from-sorted-list-ii/) | 中等 | P1 | 补充 |  |

### 二叉树（19）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 状态 |
|---:|---|---|---|---|---|
| 94 | [二叉树的中序遍历](https://leetcode.cn/problems/binary-tree-inorder-traversal/) | 简单 | P0 | 热100 |  |
| 104 | [二叉树的最大深度](https://leetcode.cn/problems/maximum-depth-of-binary-tree/) | 简单 | P0 | 热100 |  |
| 226 | [翻转二叉树](https://leetcode.cn/problems/invert-binary-tree/) | 简单 | P0 | 热100 |  |
| 101 | [对称二叉树](https://leetcode.cn/problems/symmetric-tree/) | 简单 | P0 | 热100 |  |
| 543 | [二叉树的直径](https://leetcode.cn/problems/diameter-of-binary-tree/) | 简单 | P1 | 热100 |  |
| 102 | [二叉树的层序遍历](https://leetcode.cn/problems/binary-tree-level-order-traversal/) | 中等 | P0 | 热100 |  |
| 108 | [将有序数组转换为二叉搜索树](https://leetcode.cn/problems/convert-sorted-array-to-binary-search-tree/) | 简单 | P1 | 热100 |  |
| 98 | [验证二叉搜索树](https://leetcode.cn/problems/validate-binary-search-tree/) | 中等 | P0 | 热100 |  |
| 230 | [二叉搜索树中第 K 小的元素](https://leetcode.cn/problems/kth-smallest-element-in-a-bst/) | 中等 | P1 | 热100 |  |
| 199 | [二叉树的右视图](https://leetcode.cn/problems/binary-tree-right-side-view/) | 中等 | P1 | 热100 |  |
| 114 | [二叉树展开为链表](https://leetcode.cn/problems/flatten-binary-tree-to-linked-list/) | 中等 | P1 | 热100 |  |
| 105 | [从前序与中序遍历序列构造二叉树](https://leetcode.cn/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) | 中等 | P1 | 热100 |  |
| 437 | [路径总和 III](https://leetcode.cn/problems/path-sum-iii/) | 中等 | P2 | 热100 |  |
| 236 | [二叉树的最近公共祖先](https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree/) | 中等 | P0 | 热100 |  |
| 124 | [二叉树中的最大路径和](https://leetcode.cn/problems/binary-tree-maximum-path-sum/) | 困难 | P2 | 热100 |  |
| 106 | [从中序与后序遍历序列构造二叉树](https://leetcode.cn/problems/construct-binary-tree-from-inorder-and-postorder-traversal/) | 中等 | P1 | 补充 |  |
| 103 | [二叉树的锯齿形层序遍历](https://leetcode.cn/problems/binary-tree-zigzag-level-order-traversal/) | 中等 | P1 | 补充 |  |
| 235 | [二叉搜索树的最近公共祖先](https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-search-tree/) | 中等 | P1 | 补充 |  |
| 129 | [求根节点到叶节点数字之和](https://leetcode.cn/problems/sum-root-to-leaf-numbers/) | 中等 | P1 | 补充 |  |

### 图论 / 拓扑 / 并查集（9）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 状态 |
|---:|---|---|---|---|---|
| 200 | [岛屿数量](https://leetcode.cn/problems/number-of-islands/) | 中等 | P0 | 热100 |  |
| 994 | [腐烂的橘子](https://leetcode.cn/problems/rotting-oranges/) | 中等 | P1 | 热100 |  |
| 207 | [课程表](https://leetcode.cn/problems/course-schedule/) | 中等 | P0 | 热100 |  |
| 210 | [课程表 II](https://leetcode.cn/problems/course-schedule-ii/) | 中等 | P0 | 补充 |  |
| 133 | [克隆图](https://leetcode.cn/problems/clone-graph/) | 中等 | P1 | 补充 |  |
| 130 | [被围绕的区域](https://leetcode.cn/problems/surrounded-regions/) | 中等 | P1 | 补充 |  |
| 695 | [岛屿的最大面积](https://leetcode.cn/problems/max-area-of-island/) | 中等 | P0 | 补充 |  |
| 547 | [省份数量](https://leetcode.cn/problems/number-of-provinces/) | 中等 | P1 | 补充 |  |
| 785 | [判断二分图](https://leetcode.cn/problems/is-graph-bipartite/) | 中等 | P1 | 补充 |  |

### 回溯（12）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 状态 |
|---:|---|---|---|---|---|
| 46 | [全排列](https://leetcode.cn/problems/permutations/) | 中等 | P0 | 热100 |  |
| 78 | [子集](https://leetcode.cn/problems/subsets/) | 中等 | P0 | 热100 |  |
| 17 | [电话号码的字母组合](https://leetcode.cn/problems/letter-combinations-of-a-phone-number/) | 中等 | P0 | 热100 |  |
| 39 | [组合总和](https://leetcode.cn/problems/combination-sum/) | 中等 | P0 | 热100 |  |
| 22 | [括号生成](https://leetcode.cn/problems/generate-parentheses/) | 中等 | P1 | 热100 |  |
| 79 | [单词搜索](https://leetcode.cn/problems/word-search/) | 中等 | P1 | 热100 |  |
| 131 | [分割回文串](https://leetcode.cn/problems/palindrome-partitioning/) | 中等 | P2 | 热100 |  |
| 51 | [N 皇后](https://leetcode.cn/problems/n-queens/) | 困难 | P2 | 热100 |  |
| 77 | [组合](https://leetcode.cn/problems/combinations/) | 中等 | P1 | 补充 |  |
| 40 | [组合总和 II](https://leetcode.cn/problems/combination-sum-ii/) | 中等 | P1 | 补充 |  |
| 47 | [全排列 II](https://leetcode.cn/problems/permutations-ii/) | 中等 | P1 | 补充 |  |
| 90 | [子集 II](https://leetcode.cn/problems/subsets-ii/) | 中等 | P1 | 补充 |  |

### 堆 / TopK（2）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 状态 |
|---:|---|---|---|---|---|
| 215 | [数组中的第 K 个最大元素](https://leetcode.cn/problems/kth-largest-element-in-an-array/) | 中等 | P0 | 热100 |  |
| 347 | [前 K 个高频元素](https://leetcode.cn/problems/top-k-frequent-elements/) | 中等 | P0 | 热100 |  |

### 贪心（8）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 状态 |
|---:|---|---|---|---|---|
| 121 | [买卖股票的最佳时机](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock/) | 简单 | P0 | 热100 |  |
| 55 | [跳跃游戏](https://leetcode.cn/problems/jump-game/) | 中等 | P0 | 热100 |  |
| 45 | [跳跃游戏 II](https://leetcode.cn/problems/jump-game-ii/) | 中等 | P1 | 热100 |  |
| 763 | [划分字母区间](https://leetcode.cn/problems/partition-labels/) | 中等 | P1 | 热100 |  |
| 122 | [买卖股票的最佳时机 II](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-ii/) | 中等 | P0 | 补充 |  |
| 134 | [加油站](https://leetcode.cn/problems/gas-station/) | 中等 | P1 | 补充 |  |
| 135 | [分发糖果](https://leetcode.cn/problems/candy/) | 困难 | P2 | 补充 |  |
| 455 | [分发饼干](https://leetcode.cn/problems/assign-cookies/) | 简单 | P1 | 补充 |  |

### 动态规划（21）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 状态 |
|---:|---|---|---|---|---|
| 70 | [爬楼梯](https://leetcode.cn/problems/climbing-stairs/) | 简单 | P0 | 热100 |  |
| 118 | [杨辉三角](https://leetcode.cn/problems/pascals-triangle/) | 简单 | P2 | 热100 |  |
| 198 | [打家劫舍](https://leetcode.cn/problems/house-robber/) | 中等 | P0 | 热100 |  |
| 279 | [完全平方数](https://leetcode.cn/problems/perfect-squares/) | 中等 | P1 | 热100 |  |
| 322 | [零钱兑换](https://leetcode.cn/problems/coin-change/) | 中等 | P0 | 热100 |  |
| 139 | [单词拆分](https://leetcode.cn/problems/word-break/) | 中等 | P0 | 热100 |  |
| 300 | [最长递增子序列](https://leetcode.cn/problems/longest-increasing-subsequence/) | 中等 | P0 | 热100 |  |
| 152 | [乘积最大子数组](https://leetcode.cn/problems/maximum-product-subarray/) | 中等 | P0 | 热100 |  |
| 416 | [分割等和子集](https://leetcode.cn/problems/partition-equal-subset-sum/) | 中等 | P1 | 热100 |  |
| 32 | [最长有效括号](https://leetcode.cn/problems/longest-valid-parentheses/) | 困难 | P1 | 热100 |  |
| 62 | [不同路径](https://leetcode.cn/problems/unique-paths/) | 中等 | P0 | 热100 |  |
| 64 | [最小路径和](https://leetcode.cn/problems/minimum-path-sum/) | 中等 | P0 | 热100 |  |
| 5 | [最长回文子串](https://leetcode.cn/problems/longest-palindromic-substring/) | 中等 | P1 | 热100 |  |
| 1143 | [最长公共子序列](https://leetcode.cn/problems/longest-common-subsequence/) | 中等 | P1 | 热100 |  |
| 72 | [编辑距离](https://leetcode.cn/problems/edit-distance/) | 中等 | P1 | 热100 |  |
| 213 | [打家劫舍 II](https://leetcode.cn/problems/house-robber-ii/) | 中等 | P1 | 补充 |  |
| 494 | [目标和](https://leetcode.cn/problems/target-sum/) | 中等 | P1 | 补充 |  |
| 96 | [不同的二叉搜索树](https://leetcode.cn/problems/unique-binary-search-trees/) | 中等 | P1 | 补充 |  |
| 120 | [三角形最小路径和](https://leetcode.cn/problems/triangle/) | 中等 | P1 | 补充 |  |
| 343 | [整数拆分](https://leetcode.cn/problems/integer-break/) | 中等 | P1 | 补充 |  |
| 309 | [最佳买卖股票时机含冷冻期](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-with-cooldown/) | 中等 | P1 | 补充 |  |

### 字符串（6）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 状态 |
|---:|---|---|---|---|---|
| 151 | [反转字符串中的单词](https://leetcode.cn/problems/reverse-words-in-a-string/) | 中等 | P1 | 补充 |  |
| 392 | [判断子序列](https://leetcode.cn/problems/is-subsequence/) | 简单 | P0 | 补充 |  |
| 43 | [字符串相乘](https://leetcode.cn/problems/multiply-strings/) | 中等 | P1 | 补充 |  |
| 415 | [字符串相加](https://leetcode.cn/problems/add-strings/) | 简单 | P1 | 补充 |  |
| 165 | [比较版本号](https://leetcode.cn/problems/compare-version-numbers/) | 中等 | P1 | 补充 |  |
| 443 | [压缩字符串](https://leetcode.cn/problems/string-compression/) | 中等 | P1 | 补充 |  |

### 位运算 / 数学（4）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 状态 |
|---:|---|---|---|---|---|
| 136 | [只出现一次的数字](https://leetcode.cn/problems/single-number/) | 简单 | P1 | 热100 |  |
| 338 | [比特位计数](https://leetcode.cn/problems/counting-bits/) | 简单 | P1 | 补充 |  |
| 50 | [Pow(x, n)](https://leetcode.cn/problems/powx-n/) | 中等 | P1 | 补充 |  |
| 172 | [阶乘后的零](https://leetcode.cn/problems/factorial-trailing-zeroes/) | 中等 | P1 | 补充 |  |

### 设计题（6）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 状态 |
|---:|---|---|---|---|---|
| 146 | [LRU 缓存](https://leetcode.cn/problems/lru-cache/) | 中等 | P0 | 热100 |  |
| 155 | [最小栈](https://leetcode.cn/problems/min-stack/) | 中等 | P1 | 热100 |  |
| 208 | [实现 Trie (前缀树)](https://leetcode.cn/problems/implement-trie-prefix-tree/) | 中等 | P0 | 热100 |  |
| 295 | [数据流的中位数](https://leetcode.cn/problems/find-median-from-data-stream/) | 困难 | P1 | 热100 |  |
| 173 | [二叉搜索树迭代器](https://leetcode.cn/problems/binary-search-tree-iterator/) | 中等 | P1 | 补充 |  |
| 211 | [添加与搜索单词 - 数据结构设计](https://leetcode.cn/problems/design-add-and-search-words-data-structure/) | 中等 | P1 | 补充 |  |

### 技巧 / 排序（1）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 状态 |
|---:|---|---|---|---|---|
| 31 | [下一个排列](https://leetcode.cn/problems/next-permutation/) | 中等 | P1 | 热100 |  |

## 三、扩展选刷（55 题）

> 时间充足或目标公司偏爱这些题型时再刷。

### 哈希 / 数组

| 题号 | 题目 | 难度 | 状态 |
|---:|---|---|---|
| 448 | [找到所有数组中消失的数字](https://leetcode.cn/problems/find-all-numbers-disappeared-in-an-array/) | 简单 |  |
| 202 | [快乐数](https://leetcode.cn/problems/happy-number/) | 简单 |  |
| 219 | [存在重复元素 II](https://leetcode.cn/problems/contains-duplicate-ii/) | 简单 |  |
| 205 | [同构字符串](https://leetcode.cn/problems/isomorphic-strings/) | 简单 |  |
| 383 | [赎金信](https://leetcode.cn/problems/ransom-note/) | 简单 |  |
| 242 | [有效的字母异位词](https://leetcode.cn/problems/valid-anagram/) | 简单 |  |
| 387 | [字符串中的第一个唯一字符](https://leetcode.cn/problems/first-unique-character-in-a-string/) | 简单 |  |
| 454 | [四数相加 II](https://leetcode.cn/problems/4sum-ii/) | 中等 |  |

### 双指针 / 滑动窗口

| 题号 | 题目 | 难度 | 状态 |
|---:|---|---|---|
| 80 | [删除有序数组中的重复项 II](https://leetcode.cn/problems/remove-duplicates-from-sorted-array-ii/) | 中等 |  |

### 数组 / 前缀和 / 矩阵

| 题号 | 题目 | 难度 | 状态 |
|---:|---|---|---|
| 228 | [汇总区间](https://leetcode.cn/problems/summary-ranges/) | 简单 |  |
| 36 | [有效的数独](https://leetcode.cn/problems/valid-sudoku/) | 中等 |  |
| 303 | [区域和检索 - 数组不可变](https://leetcode.cn/problems/range-sum-query-immutable/) | 简单 |  |
| 304 | [二维区域和检索 - 矩阵不可变](https://leetcode.cn/problems/range-sum-query-2d-immutable/) | 中等 |  |
| 289 | [生命游戏](https://leetcode.cn/problems/game-of-life/) | 中等 |  |

### 二分查找

| 题号 | 题目 | 难度 | 状态 |
|---:|---|---|---|
| 704 | [二分查找](https://leetcode.cn/problems/binary-search/) | 简单 |  |

### 栈 / 单调栈

| 题号 | 题目 | 难度 | 状态 |
|---:|---|---|---|
| 227 | [基本计算器 II](https://leetcode.cn/problems/basic-calculator-ii/) | 中等 |  |
| 224 | [基本计算器](https://leetcode.cn/problems/basic-calculator/) | 困难 |  |

### 链表

| 题号 | 题目 | 难度 | 状态 |
|---:|---|---|---|
| 61 | [旋转链表](https://leetcode.cn/problems/rotate-list/) | 中等 |  |
| 445 | [两数相加 II](https://leetcode.cn/problems/add-two-numbers-ii/) | 中等 |  |

### 二叉树

| 题号 | 题目 | 难度 | 状态 |
|---:|---|---|---|
| 637 | [二叉树的层平均值](https://leetcode.cn/problems/average-of-levels-in-binary-tree/) | 简单 |  |
| 297 | [二叉树的序列化与反序列化](https://leetcode.cn/problems/serialize-and-deserialize-binary-tree/) | 困难 |  |

### 图论 / 拓扑 / 并查集

| 题号 | 题目 | 难度 | 状态 |
|---:|---|---|---|
| 684 | [冗余连接](https://leetcode.cn/problems/redundant-connection/) | 中等 |  |
| 1319 | [连通网络的操作次数](https://leetcode.cn/problems/number-of-operations-to-make-network-connected/) | 中等 |  |
| 743 | [网络延迟时间](https://leetcode.cn/problems/network-delay-time/) | 中等 |  |

### 回溯

| 题号 | 题目 | 难度 | 状态 |
|---:|---|---|---|
| 37 | [解数独](https://leetcode.cn/problems/sudoku-solver/) | 困难 |  |
| 216 | [组合总和 III](https://leetcode.cn/problems/combination-sum-iii/) | 中等 |  |

### 堆 / TopK

| 题号 | 题目 | 难度 | 状态 |
|---:|---|---|---|
| 373 | [查找和最小的 K 对数字](https://leetcode.cn/problems/find-k-pairs-with-smallest-sums/) | 中等 |  |
| 378 | [有序矩阵中第 K 小的元素](https://leetcode.cn/problems/kth-smallest-element-in-a-sorted-matrix/) | 中等 |  |
| 973 | [最接近原点的 K 个点](https://leetcode.cn/problems/k-closest-points-to-origin/) | 中等 |  |

### 动态规划

| 题号 | 题目 | 难度 | 状态 |
|---:|---|---|---|
| 337 | [打家劫舍 III](https://leetcode.cn/problems/house-robber-iii/) | 中等 |  |
| 474 | [一和零](https://leetcode.cn/problems/ones-and-zeroes/) | 中等 |  |
| 518 | [零钱兑换 II](https://leetcode.cn/problems/coin-change-ii/) | 中等 |  |
| 188 | [买卖股票的最佳时机 IV](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-iv/) | 困难 |  |
| 312 | [戳气球](https://leetcode.cn/problems/burst-balloons/) | 困难 |  |
| 221 | [最大正方形](https://leetcode.cn/problems/maximal-square/) | 中等 |  |
| 123 | [买卖股票的最佳时机 III](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-iii/) | 困难 |  |
| 714 | [买卖股票的最佳时机含手续费](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/) | 中等 |  |
| 10 | [正则表达式匹配](https://leetcode.cn/problems/regular-expression-matching/) | 困难 |  |

### 字符串

| 题号 | 题目 | 难度 | 状态 |
|---:|---|---|---|
| 468 | [验证 IP 地址](https://leetcode.cn/problems/validate-ip-address/) | 中等 |  |
| 12 | [整数转罗马数字](https://leetcode.cn/problems/integer-to-roman/) | 中等 |  |
| 459 | [重复的子字符串](https://leetcode.cn/problems/repeated-substring-pattern/) | 简单 |  |

### 位运算 / 数学

| 题号 | 题目 | 难度 | 状态 |
|---:|---|---|---|
| 137 | [只出现一次的数字 II](https://leetcode.cn/problems/single-number-ii/) | 中等 |  |
| 260 | [只出现一次的数字 III](https://leetcode.cn/problems/single-number-iii/) | 中等 |  |
| 190 | [颠倒二进制位](https://leetcode.cn/problems/reverse-bits/) | 简单 |  |
| 231 | [2 的幂](https://leetcode.cn/problems/power-of-two/) | 简单 |  |

### 设计题

| 题号 | 题目 | 难度 | 状态 |
|---:|---|---|---|
| 460 | [LFU 缓存](https://leetcode.cn/problems/lfu-cache/) | 困难 |  |
| 380 | [O(1) 时间插入、删除和获取随机元素](https://leetcode.cn/problems/insert-delete-getrandom-o1/) | 中等 |  |
| 384 | [打乱数组](https://leetcode.cn/problems/shuffle-an-array/) | 中等 |  |
| 355 | [设计推特](https://leetcode.cn/problems/design-twitter/) | 中等 |  |
| 232 | [用栈实现队列](https://leetcode.cn/problems/implement-queue-using-stacks/) | 简单 |  |
| 225 | [用队列实现栈](https://leetcode.cn/problems/implement-stack-using-queues/) | 简单 |  |
| 706 | [设计哈希映射](https://leetcode.cn/problems/design-hashmap/) | 简单 |  |
| 707 | [设计链表](https://leetcode.cn/problems/design-linked-list/) | 中等 |  |

### 技巧 / 排序

| 题号 | 题目 | 难度 | 状态 |
|---:|---|---|---|
| 912 | [排序数组](https://leetcode.cn/problems/sort-an-array/) | 中等 |  |
| 179 | [最大数](https://leetcode.cn/problems/largest-number/) | 中等 |  |

## 四、4 周参考节奏

| 周 | 内容 | 目标 |
|---|---|---|
| 第 1 周 | 哈希、双指针、滑动窗口、数组/前缀和 | 刷完 P0 的数组/窗口类，形成滑动窗口模板 |
| 第 2 周 | 栈、链表、二叉树、图论基础 | 链表 6 大操作、树 4 种遍历 + BFS/DFS 模板 |
| 第 3 周 | 回溯、二分、堆、贪心 | 每个模式 3-5 题，能口述复杂度和边界 |
| 第 4 周 | 动态规划 + 综合复盘 | DP 状态定义、转移、初始化、遍历顺序四步法 |
| 之后 | 扩展选刷 + 模拟面试 | 每周 2 次 AI 模拟面试，45 分钟限时 |

---

*题单来源：LeetCode 热题 100 + 面试经典 150 高频补充；优先级为面试导向的建议。*
