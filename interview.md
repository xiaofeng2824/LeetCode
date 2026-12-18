# LeetCode 面试题库（合并版）

> **合并来源**：根目录 `interview.md`（原专题刷题清单）+ `docs/leetcode-interview-problem-set.md`（面试高频题集）+ `docs/leetcode-problem-categories.md`（仓库题解分类索引）。
> **整理日期**：2026-12-18。所有 LeetCode 题的题目名称、难度和链接均按 LeetCode 官方数据（`leetcode.cn`）补全。

## 一、三份文档对比

### 1.1 定位与覆盖

| 文档 | 定位 | LeetCode 题量 | 结构 / 优点 | 不足 |
|---|---|---|---|---|
| 原 `interview.md` | 专题刷题清单 | 132 道（去重后；原表 133 行，LC 5 重复出现） | 13 个专题；每题有要点和 ★/◐/○ 级别；另附冲刺 Top 60 与 4 周计划，适合按专题复习 | 没有题目链接；与面试题单有 47 道题的优先级不一致；缺少设计题/技巧排序等独立专题；LC 5 重复出现 |
| `docs/leetcode-interview-problem-set.md` | 面试高频题集 | 205 道（150 主清单 + 55 扩展） | 16 个专题；有题目链接、难度、P0/P1/P2 优先级、来源、刷法和 4 周节奏 | 没有仓库题解映射；没有每道题的要点 |
| `docs/leetcode-problem-categories.md` | 仓库扫描 / 题解索引 | 96 道 LC（100 个 LC 题解文件，去重后 96）+ 31 个非 LC 练习 | 按 Java 包列出已有题解文件；有文件级索引；标注重复、未完成和命名问题 | 没有优先级；没有 LeetCode 难度和链接；不区分面试优先级 |

### 1.2 重叠与合并结果

| 统计项 | 数值 |
|---|---:|
| 原 interview 与面试题单重叠 | 113 道 |
| 原 interview 独有 | 19 道 |
| 面试题单独有 | 92 道 |
| 合并主清单（去重后） | 224 道 |
| 仓库索引中进入主清单的 LC | 53 道 |
| 仓库索引独有的 LC（只在仓库索引） | 43 道 |
| 三份文档 LC 并集 | 267 道 |
| 合并后优先级 | P0 82 / P1 87 / P2 10 / 扩展 45 |

### 1.3 合并时做过的修正

- **优先级冲突**：两份清单对 **47** 道题的标注不同；本版取较高优先级（P0 > P1 > P2 > 扩展）。合并后 P0 有 82 道，比面试题单原来的 53 道多 29 道（其中 24 道为原稿 ★ 而面试题单未列 P0，5 道为原稿独有 P0）。
- **重复题**：原 interview 中的 LC 5（最长回文子串）在字符串、DP 两节重复出现，合并后只保留一次。
- **合并编号拆分**：原 interview 的 `94/144/145`、`232/225` 组合行已拆成独立题目，并补全题名、难度和链接。
- **难度校正**：原 interview 将 LC 72（编辑距离）标为困难，官方难度为中等；本版难度统一按 LeetCode 官方数据。
- **专题重整**：原 interview 的 13 个专题按面试题单的 16 个专题重新归类，新增「设计题」「技巧 / 排序」；原稿独有的 LC 18（四数之和）归入「双指针 / 滑动窗口」。
- **链接/只保留策略**：267 道 LC 全部按官方 slug 生成链接并统一难度；仓库索引中的 43 道「仓库独有」LC 只在第四节保留。
- **仓库题解**：131 个题解文件全部保留（含 LC 70/7/28/14 的重复文件）；未完成或疑似有误的 3 个文件用 ⚠ 标出，详见 4.6。

## 二、使用说明

### 2.1 优先级定义

- **P0 必刷**：面试最高频，必须能在 25 分钟内独立写对，先刷这些。
- **P1 高频**：常见中等题，覆盖主要模式，P0 刷完接着刷。
- **P2 进阶**：Hard 或低频加分项，冲刺阶段再看。
- **扩展**：时间充足或目标公司偏爱这些题型时再刷。

### 2.2 合并规则

- 原 interview 的 ★/◐/○ 映射为 P0/P1/P2；与面试题单不一致时取较高优先级。
- **难度**统一采用 LeetCode 官方难度；**链接**统一使用 LeetCode 中国站。
- **来源**：`热100` = 热题 100；`补充` = 面试经典 150 / 高频补充；`扩展` = 原面试题单的扩展选刷；`原稿` = 原 `interview.md`。
- **已有题解**：链接到仓库内 Java 文件；⚠ 表示该文件存在未完成或疑似问题。
- **状态**列为空，可按自己的进度填写：未做 / 复习中 / 已掌握。

### 2.3 建议刷法

1. **按分类块刷**，不要按题号刷：同一模式连续做 3-5 题，形成模板。
2. **每天 2-3 题**：1 道新题 + 1 道旧题重做（限时 20 分钟）+ 1 道变体或复盘。
3. **间隔复习**：做完后第 3、7、14 天各重做一次；重做时先口述思路再写代码。
4. 每题先独立思考 20-30 分钟 → 写代码 → 分析复杂度 → 补边界和反例 → 用 AI 当面试官口述讲解；不要看答案背模板。
5. P0 题必须能在 25 分钟内独立写对；每道题记三行：**模式 / 触发条件 / 我为什么没想到**。

### 2.4 建议顺序

1. 哈希 / 计数 → 双指针 / 滑动窗口 → 数组 / 前缀和 / 矩阵
2. 字符串 → 二分查找 → 栈 / 队列 / 单调栈
3. 链表 → 二叉树 / 树 / BST → 图论 / 拓扑 / 并查集 / BFS / DFS
4. 回溯 → 堆 / TopK / 优先队列 → 贪心
5. 动态规划 → 位运算 / 数学
6. 设计题 → 技巧 / 排序

## 三、统一刷题清单（224 题）

> 合并原 `interview.md` 与 `docs/leetcode-interview-problem-set.md` 的全部 LC 题并去重，共 **224 题**；其中 **P0 82、P1 87、P2 10、扩展 45**。题目按专题归类，每道题只出现一次。

### 专题统计

| 专题 | 题数 | P0 | P1 | P2 | 扩展 |
|---|---:|---:|---:|---:|---:|
| 哈希 / 计数 | 12 | 3 | 1 | 0 | 8 |
| 双指针 / 滑动窗口 | 17 | 9 | 6 | 1 | 1 |
| 数组 / 前缀和 / 矩阵 | 16 | 4 | 7 | 0 | 5 |
| 二分查找 | 10 | 5 | 5 | 0 | 0 |
| 栈 / 队列 / 单调栈 | 10 | 3 | 5 | 0 | 2 |
| 链表 | 17 | 10 | 5 | 0 | 2 |
| 二叉树 / 树 / BST | 24 | 12 | 10 | 1 | 1 |
| 图论 / 拓扑 / 并查集 / BFS / DFS | 14 | 5 | 7 | 0 | 2 |
| 回溯 | 14 | 6 | 5 | 2 | 1 |
| 堆 / TopK / 优先队列 | 6 | 2 | 1 | 0 | 3 |
| 贪心 | 10 | 3 | 6 | 1 | 0 |
| 动态规划 | 31 | 11 | 11 | 4 | 5 |
| 字符串 | 14 | 4 | 7 | 0 | 3 |
| 位运算 / 数学 | 12 | 2 | 5 | 1 | 4 |
| 设计题 | 14 | 3 | 5 | 0 | 6 |
| 技巧 / 排序 | 3 | 0 | 1 | 0 | 2 |
| **合计** | **224** | **82** | **87** | **10** | **45** |

> `已有题解` 中的 ⚠ 表示该题解文件存在未完成或疑似问题（详见第四节）。

### 3.1 哈希 / 计数（12 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 ✅ \| ◐ |
|---:|---|---|---|---|---|---|---|
| 1 | [两数之和](https://leetcode.cn/problems/two-sum/) | 简单 | P0 | 热100 + 原稿 | 哈希表 | [myArray/twoNum.java](src/main/java/myArray/twoNum.java) | ✅ |
| 49 | [字母异位词分组](https://leetcode.cn/problems/group-anagrams/) | 中等 | P0 | 热100 + 原稿 | 哈希 + 排序 | [myArray/GroupAnagrams.java](src/main/java/myArray/GroupAnagrams.java) | ✅ |
| 128 | [最长连续序列](https://leetcode.cn/problems/longest-consecutive-sequence/) | 中等 | P0 | 热100 + 原稿 | 哈希 set，O(n) | [myArray/LongestConsecutive.java](src/main/java/myArray/LongestConsecutive.java) | ✅ |
| 169 | [多数元素](https://leetcode.cn/problems/majority-element/) | 简单 | P1 | 热100 | — | — | ✅ |
| 202 | [快乐数](https://leetcode.cn/problems/happy-number/) | 简单 | 扩展 | 扩展 | — | — | ✅ |
| 205 | [同构字符串](https://leetcode.cn/problems/isomorphic-strings/) | 简单 | 扩展 | 扩展 | — | — | ✅ |
| 219 | [存在重复元素 II](https://leetcode.cn/problems/contains-duplicate-ii/) | 简单 | 扩展 | 扩展 | — | — |  |
| 242 | [有效的字母异位词](https://leetcode.cn/problems/valid-anagram/) | 简单 | 扩展 | 扩展 | — | [myString/String_04.java](src/main/java/myString/String_04.java) |  |
| 383 | [赎金信](https://leetcode.cn/problems/ransom-note/) | 简单 | 扩展 | 扩展 | — | — |  |
| 387 | [字符串中的第一个唯一字符](https://leetcode.cn/problems/first-unique-character-in-a-string/) | 简单 | 扩展 | 扩展 | — | [myString/FirstSingleChar.java](src/main/java/myString/FirstSingleChar.java) |  |
| 448 | [找到所有数组中消失的数字](https://leetcode.cn/problems/find-all-numbers-disappeared-in-an-array/) | 简单 | 扩展 | 扩展 | — | — |  |
| 454 | [四数相加 II](https://leetcode.cn/problems/4sum-ii/) | 中等 | 扩展 | 扩展 | — | [myArray/FourNumAdd.java](src/main/java/myArray/FourNumAdd.java) |  |

### 3.2 双指针 / 滑动窗口（17 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 3 | [无重复字符的最长子串](https://leetcode.cn/problems/longest-substring-without-repeating-characters/) | 中等 | P0 | 热100 + 原稿 | 滑窗 + set/哈希 | [myString/LengthOfLongestSubstring.java](src/main/java/myString/LengthOfLongestSubstring.java) |  |
| 11 | [盛最多水的容器](https://leetcode.cn/problems/container-with-most-water/) | 中等 | P0 | 热100 + 原稿 | 对撞指针 | [myArray/HowMuchWater2.java](src/main/java/myArray/HowMuchWater2.java) |  |
| 15 | [三数之和](https://leetcode.cn/problems/3sum/) | 中等 | P0 | 热100 + 原稿 | 排序 + 双指针 + 去重 | [myArray/SumOfThreeNum.java](src/main/java/myArray/SumOfThreeNum.java) |  |
| 26 | [删除有序数组中的重复项](https://leetcode.cn/problems/remove-duplicates-from-sorted-array/) | 简单 | P0 | 补充 | — | — |  |
| 42 | [接雨水](https://leetcode.cn/problems/trapping-rain-water/) | 困难 | P0 | 热100 + 原稿 | 双指针 / 单调栈 | [myArray/HowMuchWater.java](src/main/java/myArray/HowMuchWater.java) |  |
| 76 | [最小覆盖子串](https://leetcode.cn/problems/minimum-window-substring/) | 困难 | P0 | 热100 + 原稿 | 变长滑窗 | — |  |
| 209 | [长度最小的子数组](https://leetcode.cn/problems/minimum-size-subarray-sum/) | 中等 | P0 | 补充 + 原稿 | 滑窗 | — |  |
| 283 | [移动零](https://leetcode.cn/problems/move-zeroes/) | 简单 | P0 | 热100 + 原稿 | 双指针 | — |  |
| 438 | [找到字符串中所有字母异位词](https://leetcode.cn/problems/find-all-anagrams-in-a-string/) | 中等 | P0 | 热100 + 原稿 | 定长滑窗 | — |  |
| 75 | [颜色分类](https://leetcode.cn/problems/sort-colors/) | 中等 | P1 | 热100 | — | — |  |
| 167 | [两数之和 II - 输入有序数组](https://leetcode.cn/problems/two-sum-ii-input-array-is-sorted/) | 中等 | P1 | 补充 | — | — |  |
| 239 | [滑动窗口最大值](https://leetcode.cn/problems/sliding-window-maximum/) | 困难 | P1 | 热100 + 原稿 | 单调队列 | — |  |
| 567 | [字符串的排列](https://leetcode.cn/problems/permutation-in-string/) | 中等 | P1 | 补充 | — | — |  |
| 680 | [验证回文串 II](https://leetcode.cn/problems/valid-palindrome-ii/) | 简单 | P1 | 补充 | — | — |  |
| 977 | [有序数组的平方](https://leetcode.cn/problems/squares-of-a-sorted-array/) | 简单 | P1 | 补充 | — | — |  |
| 18 | [四数之和](https://leetcode.cn/problems/4sum/) | 中等 | P2 | 原稿 | 三数之和扩展 | — |  |
| 80 | [删除有序数组中的重复项 II](https://leetcode.cn/problems/remove-duplicates-from-sorted-array-ii/) | 中等 | 扩展 | 扩展 | — | — |  |

### 3.3 数组 / 前缀和 / 矩阵（16 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 53 | [最大子数组和](https://leetcode.cn/problems/maximum-subarray/) | 中等 | P0 | 热100 + 原稿 | 一维 DP / 前缀 | [myArray/MaxSubArray.java](src/main/java/myArray/MaxSubArray.java) |  |
| 56 | [合并区间](https://leetcode.cn/problems/merge-intervals/) | 中等 | P0 | 热100 + 原稿 | 排序 | [myArray/MergeRange.java](src/main/java/myArray/MergeRange.java) |  |
| 238 | [除自身以外数组的乘积](https://leetcode.cn/problems/product-of-array-except-self/) | 中等 | P0 | 热100 + 原稿 | 前后缀积 | — |  |
| 560 | [和为 K 的子数组](https://leetcode.cn/problems/subarray-sum-equals-k/) | 中等 | P0 | 热100 + 原稿 | 前缀和 + 哈希 | — |  |
| 41 | [缺失的第一个正数](https://leetcode.cn/problems/first-missing-positive/) | 困难 | P1 | 热100 + 原稿 | 原地哈希/置换 | — |  |
| 48 | [旋转图像](https://leetcode.cn/problems/rotate-image/) | 中等 | P1 | 热100 | — | — |  |
| 54 | [螺旋矩阵](https://leetcode.cn/problems/spiral-matrix/) | 中等 | P1 | 热100 | — | — |  |
| 57 | [插入区间](https://leetcode.cn/problems/insert-interval/) | 中等 | P1 | 补充 | — | — |  |
| 73 | [矩阵置零](https://leetcode.cn/problems/set-matrix-zeroes/) | 中等 | P1 | 热100 | — | — |  |
| 189 | [轮转数组](https://leetcode.cn/problems/rotate-array/) | 中等 | P1 | 热100 | — | — |  |
| 240 | [搜索二维矩阵 II](https://leetcode.cn/problems/search-a-2d-matrix-ii/) | 中等 | P1 | 热100 + 原稿 | 从右上角 | — |  |
| 36 | [有效的数独](https://leetcode.cn/problems/valid-sudoku/) | 中等 | 扩展 | 扩展 | — | — |  |
| 228 | [汇总区间](https://leetcode.cn/problems/summary-ranges/) | 简单 | 扩展 | 扩展 | — | — |  |
| 289 | [生命游戏](https://leetcode.cn/problems/game-of-life/) | 中等 | 扩展 | 扩展 | — | — |  |
| 303 | [区域和检索 - 数组不可变](https://leetcode.cn/problems/range-sum-query-immutable/) | 简单 | 扩展 | 扩展 | — | — |  |
| 304 | [二维区域和检索 - 矩阵不可变](https://leetcode.cn/problems/range-sum-query-2d-immutable/) | 中等 | 扩展 | 扩展 | — | — |  |

### 3.4 二分查找（10 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 33 | [搜索旋转排序数组](https://leetcode.cn/problems/search-in-rotated-sorted-array/) | 中等 | P0 | 热100 + 原稿 | 分段二分 | [myArray/Search.java](src/main/java/myArray/Search.java) |  |
| 34 | [在排序数组中查找元素的第一个和最后一个位置](https://leetcode.cn/problems/find-first-and-last-position-of-element-in-sorted-array/) | 中等 | P0 | 热100 + 原稿 | 左右边界 | [myArray/SearchRange.java](src/main/java/myArray/SearchRange.java) |  |
| 35 | [搜索插入位置](https://leetcode.cn/problems/search-insert-position/) | 简单 | P0 | 热100 + 原稿 | 边界 | [myArray/SearchInsertPosition.java](src/main/java/myArray/SearchInsertPosition.java) |  |
| 74 | [搜索二维矩阵](https://leetcode.cn/problems/search-a-2d-matrix/) | 中等 | P0 | 热100 + 原稿 | 二分/坐标映射 | [myArray/SearchMatrix.java](src/main/java/myArray/SearchMatrix.java) ⚠ |  |
| 704 | [二分查找](https://leetcode.cn/problems/binary-search/) | 简单 | P0 | 扩展 + 原稿 | 模板 | — |  |
| 4 | [寻找两个正序数组的中位数](https://leetcode.cn/problems/median-of-two-sorted-arrays/) | 困难 | P1 | 热100 + 原稿 | 二分划分 | [myArray/MedianOfTwoSortArray.java](src/main/java/myArray/MedianOfTwoSortArray.java) |  |
| 153 | [寻找旋转排序数组中的最小值](https://leetcode.cn/problems/find-minimum-in-rotated-sorted-array/) | 中等 | P1 | 热100 + 原稿 | 二分 | — |  |
| 278 | [第一个错误的版本](https://leetcode.cn/problems/first-bad-version/) | 简单 | P1 | 补充 | — | — |  |
| 287 | [寻找重复数](https://leetcode.cn/problems/find-the-duplicate-number/) | 中等 | P1 | 热100 | — | — |  |
| 875 | [爱吃香蕉的珂珂](https://leetcode.cn/problems/koko-eating-bananas/) | 中等 | P1 | 补充 | — | — |  |

### 3.5 栈 / 队列 / 单调栈（10 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 20 | [有效的括号](https://leetcode.cn/problems/valid-parentheses/) | 简单 | P0 | 热100 + 原稿 | 栈 | [stack/BracketMatching.java](src/main/java/stack/BracketMatching.java) |  |
| 394 | [字符串解码](https://leetcode.cn/problems/decode-string/) | 中等 | P0 | 热100 + 原稿 | 栈 | — |  |
| 739 | [每日温度](https://leetcode.cn/problems/daily-temperatures/) | 中等 | P0 | 热100 + 原稿 | 单调栈 | — |  |
| 71 | [简化路径](https://leetcode.cn/problems/simplify-path/) | 中等 | P1 | 补充 | — | — |  |
| 84 | [柱状图中最大的矩形](https://leetcode.cn/problems/largest-rectangle-in-histogram/) | 困难 | P1 | 热100 + 原稿 | 单调栈 | — |  |
| 150 | [逆波兰表达式求值](https://leetcode.cn/problems/evaluate-reverse-polish-notation/) | 中等 | P1 | 补充 + 原稿 | 栈 | — |  |
| 496 | [下一个更大元素 I](https://leetcode.cn/problems/next-greater-element-i/) | 简单 | P1 | 补充 | — | — |  |
| 503 | [下一个更大元素 II](https://leetcode.cn/problems/next-greater-element-ii/) | 中等 | P1 | 补充 | — | — |  |
| 224 | [基本计算器](https://leetcode.cn/problems/basic-calculator/) | 困难 | 扩展 | 扩展 | — | — |  |
| 227 | [基本计算器 II](https://leetcode.cn/problems/basic-calculator-ii/) | 中等 | 扩展 | 扩展 | — | — |  |

### 3.6 链表（17 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 2 | [两数相加](https://leetcode.cn/problems/add-two-numbers/) | 中等 | P0 | 热100 + 原稿 | 进位 | [myList/AddTwoNumber.java](src/main/java/myList/AddTwoNumber.java) |  |
| 19 | [删除链表的倒数第 N 个结点](https://leetcode.cn/problems/remove-nth-node-from-end-of-list/) | 中等 | P0 | 热100 + 原稿 | 快慢指针 | [myList/DeleteLastKNode.java](src/main/java/myList/DeleteLastKNode.java) |  |
| 21 | [合并两个有序链表](https://leetcode.cn/problems/merge-two-sorted-lists/) | 简单 | P0 | 热100 + 原稿 | 归并 | [myList/MergeSortedList.java](src/main/java/myList/MergeSortedList.java) |  |
| 23 | [合并 K 个升序链表](https://leetcode.cn/problems/merge-k-sorted-lists/) | 困难 | P0 | 热100 + 原稿 | 堆/分治 | [myList/MergeKLists.java](src/main/java/myList/MergeKLists.java) |  |
| 141 | [环形链表](https://leetcode.cn/problems/linked-list-cycle/) | 简单 | P0 | 热100 + 原稿 | 快慢指针 | [myList/CycleList.java](src/main/java/myList/CycleList.java) |  |
| 142 | [环形链表 II](https://leetcode.cn/problems/linked-list-cycle-ii/) | 中等 | P0 | 热100 + 原稿 | 数学推导 | — |  |
| 143 | [重排链表](https://leetcode.cn/problems/reorder-list/) | 中等 | P0 | 补充 + 原稿 | 中点+反转+合并 | — |  |
| 160 | [相交链表](https://leetcode.cn/problems/intersection-of-two-linked-lists/) | 简单 | P0 | 热100 + 原稿 | 双指针相遇 | — |  |
| 206 | [反转链表](https://leetcode.cn/problems/reverse-linked-list/) | 简单 | P0 | 热100 + 原稿 | 迭代/递归 | [myList/ReverseList.java](src/main/java/myList/ReverseList.java) |  |
| 234 | [回文链表](https://leetcode.cn/problems/palindrome-linked-list/) | 简单 | P0 | 热100 + 原稿 | 中点 + 反转 | [myList/PalindromeList_05.java](src/main/java/myList/PalindromeList_05.java) |  |
| 24 | [两两交换链表中的节点](https://leetcode.cn/problems/swap-nodes-in-pairs/) | 中等 | P1 | 热100 + 原稿 | 迭代/递归 | — |  |
| 25 | [K 个一组翻转链表](https://leetcode.cn/problems/reverse-nodes-in-k-group/) | 困难 | P1 | 热100 + 原稿 | 分段反转 | — |  |
| 82 | [删除排序链表中的重复元素 II](https://leetcode.cn/problems/remove-duplicates-from-sorted-list-ii/) | 中等 | P1 | 补充 | — | — |  |
| 138 | [随机链表的复制](https://leetcode.cn/problems/copy-list-with-random-pointer/) | 中等 | P1 | 热100 | — | — |  |
| 148 | [排序链表](https://leetcode.cn/problems/sort-list/) | 中等 | P1 | 热100 + 原稿 | 归并排序 | — |  |
| 61 | [旋转链表](https://leetcode.cn/problems/rotate-list/) | 中等 | 扩展 | 扩展 | — | — |  |
| 445 | [两数相加 II](https://leetcode.cn/problems/add-two-numbers-ii/) | 中等 | 扩展 | 扩展 | — | — |  |

### 3.7 二叉树 / 树 / BST（24 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 94 | [二叉树的中序遍历](https://leetcode.cn/problems/binary-tree-inorder-traversal/) | 简单 | P0 | 热100 + 原稿 | 递归/迭代 | — |  |
| 98 | [验证二叉搜索树](https://leetcode.cn/problems/validate-binary-search-tree/) | 中等 | P0 | 热100 + 原稿 | 中序/区间 | [MyTree/validationBinarySearchTree.java](src/main/java/MyTree/validationBinarySearchTree.java) |  |
| 101 | [对称二叉树](https://leetcode.cn/problems/symmetric-tree/) | 简单 | P0 | 热100 + 原稿 | 递归/迭代 | [MyTree/SymmetricTree.java](src/main/java/MyTree/SymmetricTree.java) |  |
| 102 | [二叉树的层序遍历](https://leetcode.cn/problems/binary-tree-level-order-traversal/) | 中等 | P0 | 热100 + 原稿 | BFS | — |  |
| 104 | [二叉树的最大深度](https://leetcode.cn/problems/maximum-depth-of-binary-tree/) | 简单 | P0 | 热100 + 原稿 | 递归 | [MyTree/DepthOfTree.java](src/main/java/MyTree/DepthOfTree.java) |  |
| 124 | [二叉树中的最大路径和](https://leetcode.cn/problems/binary-tree-maximum-path-sum/) | 困难 | P0 | 热100 + 原稿 | 后序全局最优 | — |  |
| 144 | [二叉树的前序遍历](https://leetcode.cn/problems/binary-tree-preorder-traversal/) | 简单 | P0 | 原稿 | 递归/迭代 | — |  |
| 145 | [二叉树的后序遍历](https://leetcode.cn/problems/binary-tree-postorder-traversal/) | 简单 | P0 | 原稿 | 递归/迭代 | — |  |
| 199 | [二叉树的右视图](https://leetcode.cn/problems/binary-tree-right-side-view/) | 中等 | P0 | 热100 + 原稿 | BFS/DFS | — |  |
| 226 | [翻转二叉树](https://leetcode.cn/problems/invert-binary-tree/) | 简单 | P0 | 热100 + 原稿 | 递归 | — |  |
| 236 | [二叉树的最近公共祖先](https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree/) | 中等 | P0 | 热100 + 原稿 | 后序 | — |  |
| 543 | [二叉树的直径](https://leetcode.cn/problems/diameter-of-binary-tree/) | 简单 | P0 | 热100 + 原稿 | 后序 | [MyTree/DiameterOfBinarytree.java](src/main/java/MyTree/DiameterOfBinarytree.java) |  |
| 103 | [二叉树的锯齿形层序遍历](https://leetcode.cn/problems/binary-tree-zigzag-level-order-traversal/) | 中等 | P1 | 补充 | — | — |  |
| 105 | [从前序与中序遍历序列构造二叉树](https://leetcode.cn/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) | 中等 | P1 | 热100 + 原稿 | 分治 | — |  |
| 106 | [从中序与后序遍历序列构造二叉树](https://leetcode.cn/problems/construct-binary-tree-from-inorder-and-postorder-traversal/) | 中等 | P1 | 补充 | — | — |  |
| 108 | [将有序数组转换为二叉搜索树](https://leetcode.cn/problems/convert-sorted-array-to-binary-search-tree/) | 简单 | P1 | 热100 + 原稿 | 二分构造 | [MyTree/ConvertSortedArraytoBinarySearchTree.java](src/main/java/MyTree/ConvertSortedArraytoBinarySearchTree.java) |  |
| 110 | [平衡二叉树](https://leetcode.cn/problems/balanced-binary-tree/) | 简单 | P1 | 原稿 | 自底向上 | [MyTree/IsBlance.java](src/main/java/MyTree/IsBlance.java) |  |
| 114 | [二叉树展开为链表](https://leetcode.cn/problems/flatten-binary-tree-to-linked-list/) | 中等 | P1 | 热100 | — | — |  |
| 129 | [求根节点到叶节点数字之和](https://leetcode.cn/problems/sum-root-to-leaf-numbers/) | 中等 | P1 | 补充 | — | — |  |
| 230 | [二叉搜索树中第 K 小的元素](https://leetcode.cn/problems/kth-smallest-element-in-a-bst/) | 中等 | P1 | 热100 | — | — |  |
| 235 | [二叉搜索树的最近公共祖先](https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-search-tree/) | 中等 | P1 | 补充 | — | — |  |
| 437 | [路径总和 III](https://leetcode.cn/problems/path-sum-iii/) | 中等 | P1 | 热100 + 原稿 | 前缀和+DFS | — |  |
| 297 | [二叉树的序列化与反序列化](https://leetcode.cn/problems/serialize-and-deserialize-binary-tree/) | 困难 | P2 | 扩展 + 原稿 | 遍历编码 | — |  |
| 637 | [二叉树的层平均值](https://leetcode.cn/problems/average-of-levels-in-binary-tree/) | 简单 | 扩展 | 扩展 | — | — |  |

### 3.8 图论 / 拓扑 / 并查集 / BFS / DFS（14 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 200 | [岛屿数量](https://leetcode.cn/problems/number-of-islands/) | 中等 | P0 | 热100 + 原稿 | BFS/DFS 染色 | — |  |
| 207 | [课程表](https://leetcode.cn/problems/course-schedule/) | 中等 | P0 | 热100 + 原稿 | 拓扑排序 | — |  |
| 210 | [课程表 II](https://leetcode.cn/problems/course-schedule-ii/) | 中等 | P0 | 补充 + 原稿 | 拓扑排序 | — |  |
| 695 | [岛屿的最大面积](https://leetcode.cn/problems/max-area-of-island/) | 中等 | P0 | 补充 + 原稿 | DFS | — |  |
| 994 | [腐烂的橘子](https://leetcode.cn/problems/rotting-oranges/) | 中等 | P0 | 热100 + 原稿 | 多源 BFS | — |  |
| 127 | [单词接龙](https://leetcode.cn/problems/word-ladder/) | 困难 | P1 | 原稿 | BFS | — |  |
| 130 | [被围绕的区域](https://leetcode.cn/problems/surrounded-regions/) | 中等 | P1 | 补充 + 原稿 | 边界 DFS | — |  |
| 133 | [克隆图](https://leetcode.cn/problems/clone-graph/) | 中等 | P1 | 补充 | — | — |  |
| 417 | [太平洋大西洋水流问题](https://leetcode.cn/problems/pacific-atlantic-water-flow/) | 中等 | P1 | 原稿 | 逆流 BFS/DFS | — |  |
| 547 | [省份数量](https://leetcode.cn/problems/number-of-provinces/) | 中等 | P1 | 补充 | — | — |  |
| 743 | [网络延迟时间](https://leetcode.cn/problems/network-delay-time/) | 中等 | P1 | 扩展 + 原稿 | Dijkstra | — |  |
| 785 | [判断二分图](https://leetcode.cn/problems/is-graph-bipartite/) | 中等 | P1 | 补充 | — | — |  |
| 684 | [冗余连接](https://leetcode.cn/problems/redundant-connection/) | 中等 | 扩展 | 扩展 | — | — |  |
| 1319 | [连通网络的操作次数](https://leetcode.cn/problems/number-of-operations-to-make-network-connected/) | 中等 | 扩展 | 扩展 | — | — |  |

### 3.9 回溯（14 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 17 | [电话号码的字母组合](https://leetcode.cn/problems/letter-combinations-of-a-phone-number/) | 中等 | P0 | 热100 + 原稿 | 组合 | [myString/PhoneNumCombination.java](src/main/java/myString/PhoneNumCombination.java) |  |
| 22 | [括号生成](https://leetcode.cn/problems/generate-parentheses/) | 中等 | P0 | 热100 + 原稿 | 剪枝 | [stack/GenerateBracket.java](src/main/java/stack/GenerateBracket.java) |  |
| 39 | [组合总和](https://leetcode.cn/problems/combination-sum/) | 中等 | P0 | 热100 + 原稿 | 可重复 | [myArray/CombinationSum.java](src/main/java/myArray/CombinationSum.java) |  |
| 46 | [全排列](https://leetcode.cn/problems/permutations/) | 中等 | P0 | 热100 + 原稿 | 排列 | [myArray/Permute.java](src/main/java/myArray/Permute.java) |  |
| 78 | [子集](https://leetcode.cn/problems/subsets/) | 中等 | P0 | 热100 + 原稿 | 选/不选 | — |  |
| 79 | [单词搜索](https://leetcode.cn/problems/word-search/) | 中等 | P0 | 热100 + 原稿 | 网格回溯 | — |  |
| 40 | [组合总和 II](https://leetcode.cn/problems/combination-sum-ii/) | 中等 | P1 | 补充 + 原稿 | 去重 | — |  |
| 47 | [全排列 II](https://leetcode.cn/problems/permutations-ii/) | 中等 | P1 | 补充 + 原稿 | 去重 | — |  |
| 77 | [组合](https://leetcode.cn/problems/combinations/) | 中等 | P1 | 补充 | — | — |  |
| 90 | [子集 II](https://leetcode.cn/problems/subsets-ii/) | 中等 | P1 | 补充 + 原稿 | 去重 | — |  |
| 131 | [分割回文串](https://leetcode.cn/problems/palindrome-partitioning/) | 中等 | P1 | 热100 + 原稿 | 切割 | — |  |
| 37 | [解数独](https://leetcode.cn/problems/sudoku-solver/) | 困难 | P2 | 扩展 + 原稿 | 回溯 | — |  |
| 51 | [N 皇后](https://leetcode.cn/problems/n-queens/) | 困难 | P2 | 热100 + 原稿 | 回溯 + 校验 | — |  |
| 216 | [组合总和 III](https://leetcode.cn/problems/combination-sum-iii/) | 中等 | 扩展 | 扩展 | — | — |  |

### 3.10 堆 / TopK / 优先队列（6 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 215 | [数组中的第 K 个最大元素](https://leetcode.cn/problems/kth-largest-element-in-an-array/) | 中等 | P0 | 热100 + 原稿 | 快排选择 / 堆 | — |  |
| 347 | [前 K 个高频元素](https://leetcode.cn/problems/top-k-frequent-elements/) | 中等 | P0 | 热100 + 原稿 | 桶排序 / 堆 | — |  |
| 703 | [数据流中的第 K 大元素](https://leetcode.cn/problems/kth-largest-element-in-a-stream/) | 简单 | P1 | 原稿 | 小顶堆 | — |  |
| 373 | [查找和最小的 K 对数字](https://leetcode.cn/problems/find-k-pairs-with-smallest-sums/) | 中等 | 扩展 | 扩展 | — | — |  |
| 378 | [有序矩阵中第 K 小的元素](https://leetcode.cn/problems/kth-smallest-element-in-a-sorted-matrix/) | 中等 | 扩展 | 扩展 | — | — |  |
| 973 | [最接近原点的 K 个点](https://leetcode.cn/problems/k-closest-points-to-origin/) | 中等 | 扩展 | 扩展 | — | — |  |

### 3.11 贪心（10 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 55 | [跳跃游戏](https://leetcode.cn/problems/jump-game/) | 中等 | P0 | 热100 + 原稿 | 最远可达 | [myArray/CanJump.java](src/main/java/myArray/CanJump.java) |  |
| 121 | [买卖股票的最佳时机](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock/) | 简单 | P0 | 热100 + 原稿 | 贪心/DP | [MyMath/MaxProfit.java](src/main/java/MyMath/MaxProfit.java) |  |
| 122 | [买卖股票的最佳时机 II](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-ii/) | 中等 | P0 | 补充 + 原稿 | 贪心/DP | — |  |
| 45 | [跳跃游戏 II](https://leetcode.cn/problems/jump-game-ii/) | 中等 | P1 | 热100 + 原稿 | 贪心 | — |  |
| 134 | [加油站](https://leetcode.cn/problems/gas-station/) | 中等 | P1 | 补充 | — | — |  |
| 435 | [无重叠区间](https://leetcode.cn/problems/non-overlapping-intervals/) | 中等 | P1 | 原稿 | 贪心 | — |  |
| 452 | [用最少数量的箭引爆气球](https://leetcode.cn/problems/minimum-number-of-arrows-to-burst-balloons/) | 中等 | P1 | 原稿 | 区间贪心 | — |  |
| 455 | [分发饼干](https://leetcode.cn/problems/assign-cookies/) | 简单 | P1 | 补充 | — | — |  |
| 763 | [划分字母区间](https://leetcode.cn/problems/partition-labels/) | 中等 | P1 | 热100 + 原稿 | 贪心+哈希 | — |  |
| 135 | [分发糖果](https://leetcode.cn/problems/candy/) | 困难 | P2 | 补充 + 原稿 | 两遍遍历 | — |  |

### 3.12 动态规划（31 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 5 | [最长回文子串](https://leetcode.cn/problems/longest-palindromic-substring/) | 中等 | P0 | 热100 + 原稿 | DP/中心扩展 | [myString/LongestPalindromeSubstring.java](src/main/java/myString/LongestPalindromeSubstring.java) |  |
| 62 | [不同路径](https://leetcode.cn/problems/unique-paths/) | 中等 | P0 | 热100 + 原稿 | 网格 DP | — |  |
| 64 | [最小路径和](https://leetcode.cn/problems/minimum-path-sum/) | 中等 | P0 | 热100 + 原稿 | 网格 DP | — |  |
| 70 | [爬楼梯](https://leetcode.cn/problems/climbing-stairs/) | 简单 | P0 | 热100 + 原稿 | 入门 | [dp/ClimbStairs.java](src/main/java/dp/ClimbStairs.java)<br>[MyMath/ClimbingStairs.java](src/main/java/MyMath/ClimbingStairs.java) |  |
| 72 | [编辑距离](https://leetcode.cn/problems/edit-distance/) | 中等 | P0 | 热100 + 原稿 | 二维 DP | — |  |
| 139 | [单词拆分](https://leetcode.cn/problems/word-break/) | 中等 | P0 | 热100 + 原稿 | DP+set | — |  |
| 152 | [乘积最大子数组](https://leetcode.cn/problems/maximum-product-subarray/) | 中等 | P0 | 热100 + 原稿 | 正负维护 | — |  |
| 198 | [打家劫舍](https://leetcode.cn/problems/house-robber/) | 中等 | P0 | 热100 + 原稿 | 一维 DP | — |  |
| 300 | [最长递增子序列](https://leetcode.cn/problems/longest-increasing-subsequence/) | 中等 | P0 | 热100 + 原稿 | DP/二分 | — |  |
| 322 | [零钱兑换](https://leetcode.cn/problems/coin-change/) | 中等 | P0 | 热100 + 原稿 | 完全背包 | — |  |
| 1143 | [最长公共子序列](https://leetcode.cn/problems/longest-common-subsequence/) | 中等 | P0 | 热100 + 原稿 | 二维 DP | — |  |
| 32 | [最长有效括号](https://leetcode.cn/problems/longest-valid-parentheses/) | 困难 | P1 | 热100 | — | [myString/LongestValidParentheses.java](src/main/java/myString/LongestValidParentheses.java) |  |
| 63 | [不同路径 II](https://leetcode.cn/problems/unique-paths-ii/) | 中等 | P1 | 原稿 | 障碍 | — |  |
| 96 | [不同的二叉搜索树](https://leetcode.cn/problems/unique-binary-search-trees/) | 中等 | P1 | 补充 + 原稿 | 卡特兰 | — |  |
| 120 | [三角形最小路径和](https://leetcode.cn/problems/triangle/) | 中等 | P1 | 补充 | — | — |  |
| 213 | [打家劫舍 II](https://leetcode.cn/problems/house-robber-ii/) | 中等 | P1 | 补充 + 原稿 | 环形 | — |  |
| 279 | [完全平方数](https://leetcode.cn/problems/perfect-squares/) | 中等 | P1 | 热100 + 原稿 | 完全背包 | — |  |
| 309 | [最佳买卖股票时机含冷冻期](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-with-cooldown/) | 中等 | P1 | 补充 + 原稿 | 状态机 | — |  |
| 343 | [整数拆分](https://leetcode.cn/problems/integer-break/) | 中等 | P1 | 补充 | — | — |  |
| 416 | [分割等和子集](https://leetcode.cn/problems/partition-equal-subset-sum/) | 中等 | P1 | 热100 + 原稿 | 01 背包 | — |  |
| 494 | [目标和](https://leetcode.cn/problems/target-sum/) | 中等 | P1 | 补充 | — | — |  |
| 518 | [零钱兑换 II](https://leetcode.cn/problems/coin-change-ii/) | 中等 | P1 | 扩展 + 原稿 | 完全背包计数 | — |  |
| 10 | [正则表达式匹配](https://leetcode.cn/problems/regular-expression-matching/) | 困难 | P2 | 扩展 + 原稿 | 二维 DP | [myString/RegexMatch.java](src/main/java/myString/RegexMatch.java) |  |
| 118 | [杨辉三角](https://leetcode.cn/problems/pascals-triangle/) | 简单 | P2 | 热100 | — | [MyMath/YangHuiTriangle.java](src/main/java/MyMath/YangHuiTriangle.java) |  |
| 123 | [买卖股票的最佳时机 III](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-iii/) | 困难 | P2 | 扩展 + 原稿 | 状态 DP | [dp/MaxProfitIII.java](src/main/java/dp/MaxProfitIII.java) |  |
| 312 | [戳气球](https://leetcode.cn/problems/burst-balloons/) | 困难 | P2 | 扩展 + 原稿 | 区间 DP | — |  |
| 188 | [买卖股票的最佳时机 IV](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-iv/) | 困难 | 扩展 | 扩展 | — | — |  |
| 221 | [最大正方形](https://leetcode.cn/problems/maximal-square/) | 中等 | 扩展 | 扩展 | — | [dp/MaximalSquare.java](src/main/java/dp/MaximalSquare.java) |  |
| 337 | [打家劫舍 III](https://leetcode.cn/problems/house-robber-iii/) | 中等 | 扩展 | 扩展 | — | — |  |
| 474 | [一和零](https://leetcode.cn/problems/ones-and-zeroes/) | 中等 | 扩展 | 扩展 | — | — |  |
| 714 | [买卖股票的最佳时机含手续费](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/) | 中等 | 扩展 | 扩展 | — | [dp/MaxProfit.java](src/main/java/dp/MaxProfit.java) |  |

### 3.13 字符串（14 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 14 | [最长公共前缀](https://leetcode.cn/problems/longest-common-prefix/) | 简单 | P0 | 原稿 | 逐位比较 | [myString/LongestCommonPrefix.java](src/main/java/myString/LongestCommonPrefix.java)<br>[myString/LongestCommonSubstring.java](src/main/java/myString/LongestCommonSubstring.java) |  |
| 344 | [反转字符串](https://leetcode.cn/problems/reverse-string/) | 简单 | P0 | 原稿 | 双指针 | [myString/ReverseString.java](src/main/java/myString/ReverseString.java) |  |
| 392 | [判断子序列](https://leetcode.cn/problems/is-subsequence/) | 简单 | P0 | 补充 | — | — |  |
| 415 | [字符串相加](https://leetcode.cn/problems/add-strings/) | 简单 | P0 | 补充 + 原稿 | 进位模拟 | — |  |
| 8 | [字符串转换整数 (atoi)](https://leetcode.cn/problems/string-to-integer-atoi/) | 中等 | P1 | 原稿 | 边界/溢出 | [myString/StringToInt.java](src/main/java/myString/StringToInt.java) |  |
| 28 | [找出字符串中第一个匹配项的下标](https://leetcode.cn/problems/find-the-index-of-the-first-occurrence-in-a-string/) | 简单 | P1 | 原稿 | KMP / 朴素 | [myString/IndexOfSubString.java](src/main/java/myString/IndexOfSubString.java)<br>[myString/SubString.java](src/main/java/myString/SubString.java) |  |
| 43 | [字符串相乘](https://leetcode.cn/problems/multiply-strings/) | 中等 | P1 | 补充 + 原稿 | 大数乘法 | — |  |
| 151 | [反转字符串中的单词](https://leetcode.cn/problems/reverse-words-in-a-string/) | 中等 | P1 | 补充 | — | — |  |
| 165 | [比较版本号](https://leetcode.cn/problems/compare-version-numbers/) | 中等 | P1 | 补充 | — | — |  |
| 443 | [压缩字符串](https://leetcode.cn/problems/string-compression/) | 中等 | P1 | 补充 | — | — |  |
| 647 | [回文子串](https://leetcode.cn/problems/palindromic-substrings/) | 中等 | P1 | 原稿 | 中心扩展 | — |  |
| 12 | [整数转罗马数字](https://leetcode.cn/problems/integer-to-roman/) | 中等 | 扩展 | 扩展 | — | — |  |
| 459 | [重复的子字符串](https://leetcode.cn/problems/repeated-substring-pattern/) | 简单 | 扩展 | 扩展 | — | — |  |
| 468 | [验证 IP 地址](https://leetcode.cn/problems/validate-ip-address/) | 中等 | 扩展 | 扩展 | — | — |  |

### 3.14 位运算 / 数学（12 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 69 | [x 的平方根](https://leetcode.cn/problems/sqrtx/) | 简单 | P0 | 原稿 | 二分/牛顿 | [MyMath/MySqrt.java](src/main/java/MyMath/MySqrt.java) |  |
| 136 | [只出现一次的数字](https://leetcode.cn/problems/single-number/) | 简单 | P0 | 热100 + 原稿 | 异或 | [myArray/SingleNum.java](src/main/java/myArray/SingleNum.java) |  |
| 50 | [Pow(x, n)](https://leetcode.cn/problems/powx-n/) | 中等 | P1 | 补充 + 原稿 | 快速幂 | — |  |
| 172 | [阶乘后的零](https://leetcode.cn/problems/factorial-trailing-zeroes/) | 中等 | P1 | 补充 | — | — |  |
| 191 | [位 1 的个数](https://leetcode.cn/problems/number-of-1-bits/) | 简单 | P1 | 原稿 | 位运算 | [MyMath/Count1.java](src/main/java/MyMath/Count1.java) |  |
| 268 | [丢失的数字](https://leetcode.cn/problems/missing-number/) | 简单 | P1 | 原稿 | 异或/求和 | — |  |
| 338 | [比特位计数](https://leetcode.cn/problems/counting-bits/) | 简单 | P1 | 补充 + 原稿 | DP+位运算 | — |  |
| 166 | [分数到小数](https://leetcode.cn/problems/fraction-to-recurring-decimal/) | 中等 | P2 | 原稿 | 哈希+模拟 | — |  |
| 137 | [只出现一次的数字 II](https://leetcode.cn/problems/single-number-ii/) | 中等 | 扩展 | 扩展 | — | — |  |
| 190 | [颠倒二进制位](https://leetcode.cn/problems/reverse-bits/) | 简单 | 扩展 | 扩展 | — | — |  |
| 231 | [2 的幂](https://leetcode.cn/problems/power-of-two/) | 简单 | 扩展 | 扩展 | — | — |  |
| 260 | [只出现一次的数字 III](https://leetcode.cn/problems/single-number-iii/) | 中等 | 扩展 | 扩展 | — | — |  |

### 3.15 设计题（14 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 146 | [LRU 缓存](https://leetcode.cn/problems/lru-cache/) | 中等 | P0 | 热100 | — | — |  |
| 155 | [最小栈](https://leetcode.cn/problems/min-stack/) | 中等 | P0 | 热100 + 原稿 | 辅助栈 | — |  |
| 208 | [实现 Trie (前缀树)](https://leetcode.cn/problems/implement-trie-prefix-tree/) | 中等 | P0 | 热100 | — | — |  |
| 173 | [二叉搜索树迭代器](https://leetcode.cn/problems/binary-search-tree-iterator/) | 中等 | P1 | 补充 | — | — |  |
| 211 | [添加与搜索单词 - 数据结构设计](https://leetcode.cn/problems/design-add-and-search-words-data-structure/) | 中等 | P1 | 补充 | — | — |  |
| 225 | [用队列实现栈](https://leetcode.cn/problems/implement-stack-using-queues/) | 简单 | P1 | 扩展 + 原稿 | 基本结构 | — |  |
| 232 | [用栈实现队列](https://leetcode.cn/problems/implement-queue-using-stacks/) | 简单 | P1 | 扩展 + 原稿 | 基本结构 | — |  |
| 295 | [数据流的中位数](https://leetcode.cn/problems/find-median-from-data-stream/) | 困难 | P1 | 热100 + 原稿 | 双堆 | — |  |
| 355 | [设计推特](https://leetcode.cn/problems/design-twitter/) | 中等 | 扩展 | 扩展 | — | — |  |
| 380 | [O(1) 时间插入、删除和获取随机元素](https://leetcode.cn/problems/insert-delete-getrandom-o1/) | 中等 | 扩展 | 扩展 | — | — |  |
| 384 | [打乱数组](https://leetcode.cn/problems/shuffle-an-array/) | 中等 | 扩展 | 扩展 | — | — |  |
| 460 | [LFU 缓存](https://leetcode.cn/problems/lfu-cache/) | 困难 | 扩展 | 扩展 | — | — |  |
| 706 | [设计哈希映射](https://leetcode.cn/problems/design-hashmap/) | 简单 | 扩展 | 扩展 | — | — |  |
| 707 | [设计链表](https://leetcode.cn/problems/design-linked-list/) | 中等 | 扩展 | 扩展 | — | — |  |

### 3.16 技巧 / 排序（3 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 31 | [下一个排列](https://leetcode.cn/problems/next-permutation/) | 中等 | P1 | 热100 | — | [myArray/NextPermutation.java](src/main/java/myArray/NextPermutation.java) |  |
| 179 | [最大数](https://leetcode.cn/problems/largest-number/) | 中等 | 扩展 | 扩展 | — | — |  |
| 912 | [排序数组](https://leetcode.cn/problems/sort-an-array/) | 中等 | 扩展 | 扩展 | — | — |  |

## 四、仓库已有题解索引

> 来自 `docs/leetcode-problem-categories.md`：共 **152** 个 `.java` 文件，其中 **131** 个题解文件（96 道不重复 LeetCode 题 + 31 个非 LeetCode 练习），其余为工具 / 测试 / 机试杂项。以下逐行补齐了 LeetCode 难度、链接和题名；文件链接指向仓库内对应 Java 文件。

### 4.1 包总览

| 包 | 题解数 | 定位 |
|---|---:|---|
| `dp` | 10 | 动态规划 (dp) |
| `greedy` | 1 | 贪心 (greedy) |
| `stack` | 2 | 栈 (stack) |
| `myArray` | 32 | 数组 (myArray) |
| `myList` | 12 | 链表 (myList) |
| `MyMath` | 14 | 数学 / 位运算 (MyMath) |
| `myString` | 25 | 字符串 (myString) |
| `MyTree` | 11 | 树 (MyTree) |
| `other` | 9 | 其他 / 牛客机试 (other) |
| `other/two` | 15 | 其他 / 牛客机试 (other/two) |
| **合计** | **131** | |

### 4.2 按 Java 包查看（LeetCode 题）

> 以下各包标题括号内为该包中的 **LeetCode 题解文件数**；包总览中的数量包含非 LeetCode 练习（见 4.3）。

#### dp（10）

| 文件 | 题号 | 题目 | 难度 | 在主清单 | 考点 / 备注 |
|---|---:|---|---|---|---|
| [dp/ClimbStairs.java](src/main/java/dp/ClimbStairs.java) | 70 | [爬楼梯](https://leetcode.cn/problems/climbing-stairs/) | 简单 | ✓ | DP；与 MyMath/ClimbingStairs 重复 |
| [dp/EatenApples.java](src/main/java/dp/EatenApples.java) | 1705 | [吃苹果的最大数目](https://leetcode.cn/problems/maximum-number-of-eaten-apples/) | 中等 | — | 贪心 + 堆/优先队列 |
| [dp/FindLongestChain.java](src/main/java/dp/FindLongestChain.java) | 646 | [最长数对链](https://leetcode.cn/problems/maximum-length-of-pair-chain/) | 中等 | — | 贪心 / DP |
| [dp/LongestSubsequence.java](src/main/java/dp/LongestSubsequence.java) | 1218 | [最长定差子序列](https://leetcode.cn/problems/longest-arithmetic-subsequence-of-given-difference/) | 中等 | — | DP + 哈希 |
| [dp/MaximalSquare.java](src/main/java/dp/MaximalSquare.java) | 221 | [最大正方形](https://leetcode.cn/problems/maximal-square/) | 中等 | ✓ | DP |
| [dp/MaximumLength.java](src/main/java/dp/MaximumLength.java) | 3201 | [有效子序列的最大长度 I](https://leetcode.cn/problems/find-the-maximum-length-of-valid-subsequence-i/) | 中等 | — | DP |
| [dp/MaxProfit.java](src/main/java/dp/MaxProfit.java) | 714 | [买卖股票的最佳时机含手续费](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/) | 中等 | ✓ | DP |
| [dp/MaxProfitIII.java](src/main/java/dp/MaxProfitIII.java) | 123 | [买卖股票的最佳时机 III](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-iii/) | 困难 | ✓ | DP |
| [dp/MinValidStringsI.java](src/main/java/dp/MinValidStringsI.java) | 3291 | [形成目标字符串需要的最少字符串数 I](https://leetcode.cn/problems/minimum-number-of-valid-strings-to-form-target-i/) | 中等 | — | DP + 字符串匹配 |
| [dp/MinValidStringsII.java](src/main/java/dp/MinValidStringsII.java) | 3292 | [形成目标字符串需要的最少字符串数 II](https://leetcode.cn/problems/minimum-number-of-valid-strings-to-form-target-ii/) | 困难 | — | DP + 字符串匹配 |

#### greedy（1）

| 文件 | 题号 | 题目 | 难度 | 在主清单 | 考点 / 备注 |
|---|---:|---|---|---|---|
| [greedy/MaximumSaleItems.java](src/main/java/greedy/MaximumSaleItems.java) | 3947 | [购买最多物品数目 II](https://leetcode.cn/problems/maximum-number-of-items-from-sale-ii/) | 中等 | — | 贪心 + 排序 + 调和级数筛 |

#### stack（2）

| 文件 | 题号 | 题目 | 难度 | 在主清单 | 考点 / 备注 |
|---|---:|---|---|---|---|
| [stack/BracketMatching.java](src/main/java/stack/BracketMatching.java) | 20 | [有效的括号](https://leetcode.cn/problems/valid-parentheses/) | 简单 | ✓ | 栈 / 括号匹配 |
| [stack/GenerateBracket.java](src/main/java/stack/GenerateBracket.java) | 22 | [括号生成](https://leetcode.cn/problems/generate-parentheses/) | 中等 | ✓ | 回溯 + 栈 |

#### myArray（31）

| 文件 | 题号 | 题目 | 难度 | 在主清单 | 考点 / 备注 |
|---|---:|---|---|---|---|
| [myArray/CanJump.java](src/main/java/myArray/CanJump.java) | 55 | [跳跃游戏](https://leetcode.cn/problems/jump-game/) | 中等 | ✓ | 贪心 |
| [myArray/ClosestRoom.java](src/main/java/myArray/ClosestRoom.java) | 1847 | [最近的房间](https://leetcode.cn/problems/closest-room/) | 困难 | — | 排序 + 二分（离线查询） |
| [myArray/CombinationSum.java](src/main/java/myArray/CombinationSum.java) | 39 | [组合总和](https://leetcode.cn/problems/combination-sum/) | 中等 | ✓ | 回溯 |
| [myArray/FindPeakElement.java](src/main/java/myArray/FindPeakElement.java) | 162 | [寻找峰值](https://leetcode.cn/problems/find-peak-element/) | 中等 | — | 二分查找 |
| [myArray/FourNumAdd.java](src/main/java/myArray/FourNumAdd.java) | 454 | [四数相加 II](https://leetcode.cn/problems/4sum-ii/) | 中等 | ✓ | 哈希表 |
| [myArray/GroupAnagrams.java](src/main/java/myArray/GroupAnagrams.java) | 49 | [字母异位词分组](https://leetcode.cn/problems/group-anagrams/) | 中等 | ✓ | 哈希 / 排序 |
| [myArray/HowMuchWater.java](src/main/java/myArray/HowMuchWater.java) | 42 | [接雨水](https://leetcode.cn/problems/trapping-rain-water/) | 困难 | ✓ | 双指针 / 单调栈 |
| [myArray/HowMuchWater2.java](src/main/java/myArray/HowMuchWater2.java) | 11 | [盛最多水的容器](https://leetcode.cn/problems/container-with-most-water/) | 中等 | ✓ | 双指针 |
| [myArray/LongestConsecutive.java](src/main/java/myArray/LongestConsecutive.java) | 128 | [最长连续序列](https://leetcode.cn/problems/longest-consecutive-sequence/) | 中等 | ✓ | 哈希表 |
| [myArray/MaxSubArray.java](src/main/java/myArray/MaxSubArray.java) | 53 | [最大子数组和](https://leetcode.cn/problems/maximum-subarray/) | 中等 | ✓ | DP / 前缀和 |
| [myArray/MedianOfTwoSortArray.java](src/main/java/myArray/MedianOfTwoSortArray.java) | 4 | [寻找两个正序数组的中位数](https://leetcode.cn/problems/median-of-two-sorted-arrays/) | 困难 | ✓ | 二分查找 |
| [myArray/MergeArray.java](src/main/java/myArray/MergeArray.java) | 88 | [合并两个有序数组](https://leetcode.cn/problems/merge-sorted-array/) | 简单 | — | 双指针 |
| [myArray/MergeRange.java](src/main/java/myArray/MergeRange.java) | 56 | [合并区间](https://leetcode.cn/problems/merge-intervals/) | 中等 | ✓ | 排序 + 贪心 |
| [myArray/MinAnagramLength.java](src/main/java/myArray/MinAnagramLength.java) | 3138 | [同位字符串连接的最小长度](https://leetcode.cn/problems/minimum-length-of-anagram-concatenation/) | 中等 | — | 枚举 + 哈希 |
| [myArray/MinimumCost.java](src/main/java/myArray/MinimumCost.java) | 3219 | [切蛋糕的最小总开销 II](https://leetcode.cn/problems/minimum-cost-for-cutting-cake-ii/) | 困难 | — | 贪心 + 排序；对应 LC 3218/3219 |
| [myArray/MinSetSize.java](src/main/java/myArray/MinSetSize.java) | 1338 | [缩减数组大小](https://leetcode.cn/problems/reduce-array-size-to-the-half/) | 中等 | — | 哈希 + 排序 + 贪心 |
| [myArray/NextPermutation.java](src/main/java/myArray/NextPermutation.java) | 31 | [下一个排列](https://leetcode.cn/problems/next-permutation/) | 中等 | ✓ | 模拟 / 构造 |
| [myArray/NumberOfPowerfulInt.java](src/main/java/myArray/NumberOfPowerfulInt.java) | 2999 | [统计强大整数的数目](https://leetcode.cn/problems/count-the-number-of-powerful-integers/) | 困难 | — | 数位 DP / 组合计数 |
| [myArray/OccurrencesOfElement.java](src/main/java/myArray/OccurrencesOfElement.java) | 3159 | [查询元素出现次数](https://leetcode.cn/problems/find-occurrences-of-an-element-in-an-array/) | 中等 | — | 哈希 / 模拟 |
| [myArray/Permute.java](src/main/java/myArray/Permute.java) | 46 | [全排列](https://leetcode.cn/problems/permutations/) | 中等 | ✓ | 回溯 |
| [myArray/PlusOne.java](src/main/java/myArray/PlusOne.java) | 66 | [加一](https://leetcode.cn/problems/plus-one/) | 简单 | — | 模拟 |
| [myArray/ProductOfNumbers.java](src/main/java/myArray/ProductOfNumbers.java) | 1352 | [最后 K 个数字的乘积](https://leetcode.cn/problems/product-of-the-last-k-numbers/) | 中等 | — | 前缀积（实现疑似有误） ⚠ |
| [myArray/RevomeElement.java](src/main/java/myArray/RevomeElement.java) | 27 | [移除元素](https://leetcode.cn/problems/remove-element/) | 简单 | — | 双指针 |
| [myArray/Search.java](src/main/java/myArray/Search.java) | 33 | [搜索旋转排序数组](https://leetcode.cn/problems/search-in-rotated-sorted-array/) | 中等 | ✓ | 二分查找 |
| [myArray/SearchInsertPosition.java](src/main/java/myArray/SearchInsertPosition.java) | 35 | [搜索插入位置](https://leetcode.cn/problems/search-insert-position/) | 简单 | ✓ | 二分查找 |
| [myArray/SearchMatrix.java](src/main/java/myArray/SearchMatrix.java) | 74 | [搜索二维矩阵](https://leetcode.cn/problems/search-a-2d-matrix/) | 中等 | ✓ | 二分查找（searchMatrix 未实现） ⚠ |
| [myArray/SearchRange.java](src/main/java/myArray/SearchRange.java) | 34 | [在排序数组中查找元素的第一个和最后一个位置](https://leetcode.cn/problems/find-first-and-last-position-of-element-in-sorted-array/) | 中等 | ✓ | 二分查找 |
| [myArray/SingleNum.java](src/main/java/myArray/SingleNum.java) | 136 | [只出现一次的数字](https://leetcode.cn/problems/single-number/) | 简单 | ✓ | 位运算 / 异或 |
| [myArray/StableMountains.java](src/main/java/myArray/StableMountains.java) | 3285 | [找到稳定山的下标](https://leetcode.cn/problems/find-indices-of-stable-mountains/) | 简单 | — | 模拟 |
| [myArray/SumOfThreeNum.java](src/main/java/myArray/SumOfThreeNum.java) | 15 | [三数之和](https://leetcode.cn/problems/3sum/) | 中等 | ✓ | 排序 + 双指针 |
| [myArray/twoNum.java](src/main/java/myArray/twoNum.java) | 1 | [两数之和](https://leetcode.cn/problems/two-sum/) | 简单 | ✓ | 哈希表 |

#### myList（10）

| 文件 | 题号 | 题目 | 难度 | 在主清单 | 考点 / 备注 |
|---|---:|---|---|---|---|
| [myList/AddTwoNumber.java](src/main/java/myList/AddTwoNumber.java) | 2 | [两数相加](https://leetcode.cn/problems/add-two-numbers/) | 中等 | ✓ | 链表 |
| [myList/CycleList.java](src/main/java/myList/CycleList.java) | 141 | [环形链表](https://leetcode.cn/problems/linked-list-cycle/) | 简单 | ✓ | 快慢指针 |
| [myList/DeleteDuplicate.java](src/main/java/myList/DeleteDuplicate.java) | 83 | [删除排序链表中的重复元素](https://leetcode.cn/problems/remove-duplicates-from-sorted-list/) | 简单 | — | 链表 |
| [myList/DeleteLastKNode.java](src/main/java/myList/DeleteLastKNode.java) | 19 | [删除链表的倒数第 N 个结点](https://leetcode.cn/problems/remove-nth-node-from-end-of-list/) | 中等 | ✓ | 双指针 |
| [myList/DivisionList.java](src/main/java/myList/DivisionList.java) | 86 | [分隔链表](https://leetcode.cn/problems/partition-list/) | 中等 | — | 链表 / 双指针 |
| [myList/MergeKLists.java](src/main/java/myList/MergeKLists.java) | 23 | [合并 K 个升序链表](https://leetcode.cn/problems/merge-k-sorted-lists/) | 困难 | ✓ | 分治 / 优先队列 |
| [myList/MergeSortedList.java](src/main/java/myList/MergeSortedList.java) | 21 | [合并两个有序链表](https://leetcode.cn/problems/merge-two-sorted-lists/) | 简单 | ✓ | 链表 / 递归 |
| [myList/PalindromeList_05.java](src/main/java/myList/PalindromeList_05.java) | 234 | [回文链表](https://leetcode.cn/problems/palindrome-linked-list/) | 简单 | ✓ | 链表 + 快慢指针 / 反转 |
| [myList/ReverseList.java](src/main/java/myList/ReverseList.java) | 206 | [反转链表](https://leetcode.cn/problems/reverse-linked-list/) | 简单 | ✓ | 链表 |
| [myList/ReversePartList.java](src/main/java/myList/ReversePartList.java) | 92 | [反转链表 II](https://leetcode.cn/problems/reverse-linked-list-ii/) | 中等 | — | 链表 |

#### MyMath（11）

| 文件 | 题号 | 题目 | 难度 | 在主清单 | 考点 / 备注 |
|---|---:|---|---|---|---|
| [MyMath/ClimbingStairs.java](src/main/java/MyMath/ClimbingStairs.java) | 70 | [爬楼梯](https://leetcode.cn/problems/climbing-stairs/) | 简单 | ✓ | 递归 / DP；与 dp/ClimbStairs 重复 |
| [MyMath/Count1.java](src/main/java/MyMath/Count1.java) | 191 | [位 1 的个数](https://leetcode.cn/problems/number-of-1-bits/) | 简单 | ✓ | 位运算 |
| [MyMath/CountGoodNumbers.java](src/main/java/MyMath/CountGoodNumbers.java) | 1922 | [统计好数字的数目](https://leetcode.cn/problems/count-good-numbers/) | 中等 | — | 快速幂 / 数学 |
| [MyMath/GetRow.java](src/main/java/MyMath/GetRow.java) | 119 | [杨辉三角 II](https://leetcode.cn/problems/pascals-triangle-ii/) | 简单 | — | 数学 / 模拟 |
| [MyMath/IsPalindrome.java](src/main/java/MyMath/IsPalindrome.java) | 9 | [回文数](https://leetcode.cn/problems/palindrome-number/) | 简单 | — | 数学 / 字符串 |
| [MyMath/MaxProfit.java](src/main/java/MyMath/MaxProfit.java) | 121 | [买卖股票的最佳时机](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock/) | 简单 | ✓ | 贪心 / 一次遍历 |
| [MyMath/MySqrt.java](src/main/java/MyMath/MySqrt.java) | 69 | [x 的平方根](https://leetcode.cn/problems/sqrtx/) | 简单 | ✓ | 二分 / 牛顿迭代 |
| [MyMath/ReverseInterge.java](src/main/java/MyMath/ReverseInterge.java) | 7 | [整数反转](https://leetcode.cn/problems/reverse-integer/) | 中等 | — | 数学；与 myString/ReverseInt 重复 |
| [MyMath/RomanNumber.java](src/main/java/MyMath/RomanNumber.java) | 13 | [罗马数字转整数](https://leetcode.cn/problems/roman-to-integer/) | 简单 | — | 哈希 / 模拟 |
| [MyMath/SumOfTwoNum.java](src/main/java/MyMath/SumOfTwoNum.java) | 371 | [两整数之和](https://leetcode.cn/problems/sum-of-two-integers/) | 中等 | — | 位运算 |
| [MyMath/YangHuiTriangle.java](src/main/java/MyMath/YangHuiTriangle.java) | 118 | [杨辉三角](https://leetcode.cn/problems/pascals-triangle/) | 简单 | ✓ | 数学 / 模拟 |

#### myString（24）

| 文件 | 题号 | 题目 | 难度 | 在主清单 | 考点 / 备注 |
|---|---:|---|---|---|---|
| [myString/ABeforeB.java](src/main/java/myString/ABeforeB.java) | 2124 | [检查是否所有 A 都出现在所有 B 之前](https://leetcode.cn/problems/check-if-all-as-appears-before-all-bs/) | 简单 | — | 模拟 |
| [myString/AddBinary.java](src/main/java/myString/AddBinary.java) | 67 | [二进制求和](https://leetcode.cn/problems/add-binary/) | 中等 | — | 模拟 / 字符串 |
| [myString/countAndSay.java](src/main/java/myString/countAndSay.java) | 38 | [外观数列](https://leetcode.cn/problems/count-and-say/) | 中等 | — | 模拟 / 字符串 |
| [myString/FirstSingleChar.java](src/main/java/myString/FirstSingleChar.java) | 387 | [字符串中的第一个唯一字符](https://leetcode.cn/problems/first-unique-character-in-a-string/) | 简单 | ✓ | 哈希 / 数组计数 |
| [myString/IndexOfSubString.java](src/main/java/myString/IndexOfSubString.java) | 28 | [找出字符串中第一个匹配项的下标](https://leetcode.cn/problems/find-the-index-of-the-first-occurrence-in-a-string/) | 简单 | ✓ | 字符串匹配（与 SubString 重复） |
| [myString/IsSubstringPresent.java](src/main/java/myString/IsSubstringPresent.java) | 3083 | [字符串及其反转中是否存在同一子字符串](https://leetcode.cn/problems/existence-of-a-substring-in-a-string-and-its-reverse/) | 简单 | — | 字符串 / 哈希 |
| [myString/LengthOfLastWord.java](src/main/java/myString/LengthOfLastWord.java) | 58 | [最后一个单词的长度](https://leetcode.cn/problems/length-of-last-word/) | 简单 | — | 字符串 |
| [myString/LengthOfLongestSubstring.java](src/main/java/myString/LengthOfLongestSubstring.java) | 3 | [无重复字符的最长子串](https://leetcode.cn/problems/longest-substring-without-repeating-characters/) | 中等 | ✓ | 滑动窗口 / 哈希 |
| [myString/LongestCommonPrefix.java](src/main/java/myString/LongestCommonPrefix.java) | 14 | [最长公共前缀](https://leetcode.cn/problems/longest-common-prefix/) | 简单 | ✓ | 纵向扫描 |
| [myString/LongestCommonSubstring.java](src/main/java/myString/LongestCommonSubstring.java) | 14 | [最长公共前缀](https://leetcode.cn/problems/longest-common-prefix/) | 简单 | ✓ | 与 LongestCommonPrefix 重复；文件名有误导 |
| [myString/LongestPalindromeSubstring.java](src/main/java/myString/LongestPalindromeSubstring.java) | 5 | [最长回文子串](https://leetcode.cn/problems/longest-palindromic-substring/) | 中等 | ✓ | 中心扩展 / DP |
| [myString/LongestValidParentheses.java](src/main/java/myString/LongestValidParentheses.java) | 32 | [最长有效括号](https://leetcode.cn/problems/longest-valid-parentheses/) | 困难 | ✓ | 栈 / DP |
| [myString/PalindromeString.java](src/main/java/myString/PalindromeString.java) | 125 | [验证回文串](https://leetcode.cn/problems/valid-palindrome/) | 简单 | — | 双指针 |
| [myString/PhoneNumCombination.java](src/main/java/myString/PhoneNumCombination.java) | 17 | [电话号码的字母组合](https://leetcode.cn/problems/letter-combinations-of-a-phone-number/) | 中等 | ✓ | 回溯 |
| [myString/RegexMatch.java](src/main/java/myString/RegexMatch.java) | 10 | [正则表达式匹配](https://leetcode.cn/problems/regular-expression-matching/) | 困难 | ✓ | DP |
| [myString/ReplaceDigits.java](src/main/java/myString/ReplaceDigits.java) | 1844 | [将所有数字用字符替换](https://leetcode.cn/problems/replace-all-digits-with-characters/) | 简单 | — | 模拟 / 字符串 |
| [myString/RestoreIpAddresses.java](src/main/java/myString/RestoreIpAddresses.java) | 93 | [复原 IP 地址](https://leetcode.cn/problems/restore-ip-addresses/) | 中等 | — | 回溯（空实现，仅 main） ⚠ |
| [myString/ReverseInt.java](src/main/java/myString/ReverseInt.java) | 7 | [整数反转](https://leetcode.cn/problems/reverse-integer/) | 中等 | — | 数学；与 MyMath/ReverseInterge 重复 |
| [myString/ReverseString.java](src/main/java/myString/ReverseString.java) | 344 | [反转字符串](https://leetcode.cn/problems/reverse-string/) | 简单 | ✓ | 双指针 |
| [myString/SmallestStringWithSwaps.java](src/main/java/myString/SmallestStringWithSwaps.java) | 1202 | [交换字符串中的元素](https://leetcode.cn/problems/smallest-string-with-swaps/) | 中等 | — | 并查集 + 排序 |
| [myString/String_04.java](src/main/java/myString/String_04.java) | 242 | [有效的字母异位词](https://leetcode.cn/problems/valid-anagram/) | 简单 | ✓ | 哈希 / 计数 |
| [myString/StringToInt.java](src/main/java/myString/StringToInt.java) | 8 | [字符串转换整数 (atoi)](https://leetcode.cn/problems/string-to-integer-atoi/) | 中等 | ✓ | 字符串 / 模拟 |
| [myString/SubString.java](src/main/java/myString/SubString.java) | 28 | [找出字符串中第一个匹配项的下标](https://leetcode.cn/problems/find-the-index-of-the-first-occurrence-in-a-string/) | 简单 | ✓ | 字符串匹配（与 IndexOfSubString 重复） |
| [myString/ZConvert.java](src/main/java/myString/ZConvert.java) | 6 | [Z 字形变换](https://leetcode.cn/problems/zigzag-conversion/) | 中等 | — | 模拟 / 字符串 |

#### MyTree（11）

| 文件 | 题号 | 题目 | 难度 | 在主清单 | 考点 / 备注 |
|---|---:|---|---|---|---|
| [MyTree/ConvertSortedArraytoBinarySearchTree.java](src/main/java/MyTree/ConvertSortedArraytoBinarySearchTree.java) | 108 | [将有序数组转换为二叉搜索树](https://leetcode.cn/problems/convert-sorted-array-to-binary-search-tree/) | 简单 | ✓ | 递归 / BST |
| [MyTree/DepthOfTree.java](src/main/java/MyTree/DepthOfTree.java) | 104 | [二叉树的最大深度](https://leetcode.cn/problems/maximum-depth-of-binary-tree/) | 简单 | ✓ | DFS / 递归 |
| [MyTree/DiameterOfBinarytree.java](src/main/java/MyTree/DiameterOfBinarytree.java) | 543 | [二叉树的直径](https://leetcode.cn/problems/diameter-of-binary-tree/) | 简单 | ✓ | DFS / 后序遍历 |
| [MyTree/IsBlance.java](src/main/java/MyTree/IsBlance.java) | 110 | [平衡二叉树](https://leetcode.cn/problems/balanced-binary-tree/) | 简单 | ✓ | DFS / 递归 |
| [MyTree/IsSameTree.java](src/main/java/MyTree/IsSameTree.java) | 100 | [相同的树](https://leetcode.cn/problems/same-tree/) | 简单 | — | DFS / 递归 |
| [MyTree/IsSubPath.java](src/main/java/MyTree/IsSubPath.java) | 1367 | [二叉树中的链表](https://leetcode.cn/problems/linked-list-in-binary-tree/) | 中等 | — | DFS / 双指针 |
| [MyTree/LevelOrderTravers.java](src/main/java/MyTree/LevelOrderTravers.java) | 107 | [二叉树的层序遍历 II](https://leetcode.cn/problems/binary-tree-level-order-traversal-ii/) | 中等 | — | BFS / 队列 |
| [MyTree/MinDepth.java](src/main/java/MyTree/MinDepth.java) | 111 | [二叉树的最小深度](https://leetcode.cn/problems/minimum-depth-of-binary-tree/) | 简单 | — | DFS / BFS |
| [MyTree/PathSum.java](src/main/java/MyTree/PathSum.java) | 112 | [路径总和](https://leetcode.cn/problems/path-sum/) | 简单 | — | DFS |
| [MyTree/SymmetricTree.java](src/main/java/MyTree/SymmetricTree.java) | 101 | [对称二叉树](https://leetcode.cn/problems/symmetric-tree/) | 简单 | ✓ | DFS / BFS |
| [MyTree/validationBinarySearchTree.java](src/main/java/MyTree/validationBinarySearchTree.java) | 98 | [验证二叉搜索树](https://leetcode.cn/problems/validate-binary-search-tree/) | 中等 | ✓ | 中序遍历 / 递归区间 |

### 4.3 非 LeetCode 练习（31 项）

> 这些题目来自牛客 / 华为机试及练习，并非 LeetCode 题目，因此没有 LeetCode 题号、难度和链接；保留文件链接、题目名称和考点。

| 文件 | 题目 | 考点 / 备注 |
|---|---|---|
| [myArray/Feibo.java](src/main/java/myArray/Feibo.java) | 非 LC：斐波那契数列 | 递归 / DP 入门 |
| [myList/PrintCommonNode.java](src/main/java/myList/PrintCommonNode.java) | 非 LC：打印两个有序链表的公共部分 | 链表（程序员代码面试指南） |
| [myList/RemoveMidNode.java](src/main/java/myList/RemoveMidNode.java) | 非 LC：删除链表中间节点 / a/b 处节点 | 快慢指针 |
| [MyMath/GetMax.java](src/main/java/MyMath/GetMax.java) | 非 LC：不用比较运算符求两数最大值 | 位运算 |
| [MyMath/MathOperation.java](src/main/java/MyMath/MathOperation.java) | 非 LC：位运算实现加减乘除 | 位运算（剑指 Offer 65 思路） |
| [MyMath/PerfectNumberCounter.java](src/main/java/MyMath/PerfectNumberCounter.java) | 非 LC：完数计数 | 数学 / 枚举 |
| [myString/StringToDouble.java](src/main/java/myString/StringToDouble.java) | 非 LC：手写 String 转 double | 字符串解析 / 工具 |
| [other/Approximation.java](src/main/java/other/Approximation.java) | 牛客/华为机试：近似值 | 模拟 / 数学 |
| [other/CoordinateMove.java](src/main/java/other/CoordinateMove.java) | 牛客/华为机试：坐标移动 (HJ17) | 字符串 / 模拟 |
| [other/CountCharacter.java](src/main/java/other/CountCharacter.java) | 牛客/华为机试：统计字符 | 字符串 / 计数 |
| [other/LastWordLength.java](src/main/java/other/LastWordLength.java) | 牛客/华为机试：最后一个单词的长度 (HJ1) | 字符串 |
| [other/MergeTableRecord.java](src/main/java/other/MergeTableRecord.java) | 牛客/华为机试：合并表记录 (HJ8) | 哈希 / TreeMap |
| [other/NumConversion.java](src/main/java/other/NumConversion.java) | 牛客/华为机试：进制转换 (HJ5) | 进制 / 数学 |
| [other/PrimeNumber.java](src/main/java/other/PrimeNumber.java) | 牛客/华为机试：质数因子 (HJ6) | 数学 / 枚举 |
| [other/RandomNum.java](src/main/java/other/RandomNum.java) | 牛客/华为机试：明明的随机数 (HJ3) | 去重 + 排序 |
| [other/SplitPrintString.java](src/main/java/other/SplitPrintString.java) | 牛客/华为机试：字符串分隔 (HJ4) | 字符串 / 模拟 |
| [other/two/CalculateTreeNode.java](src/main/java/other/two/CalculateTreeNode.java) | 牛客/公司题：二叉树还原与计算 | 树 / 递归 |
| [other/two/CopyFile.java](src/main/java/other/two/CopyFile.java) | 牛客/公司题：文件拷贝（按 512 块） | 背包 DP |
| [other/two/CrossRiver.java](src/main/java/other/two/CrossRiver.java) | 牛客/公司题：狼羊过河 | DFS / 搜索 |
| [other/two/HorseJump.java](src/main/java/other/two/HorseJump.java) | 牛客/公司题：马跳棋盘 | 搜索 / DP |
| [other/two/JumpGrid.java](src/main/java/other/two/JumpGrid.java) | 牛客/公司题：跳格子最大得分 | DP + 单调队列 |
| [other/two/LetterCombination.java](src/main/java/other/two/LetterCombination.java) | 牛客/公司题：字母组合（带禁用字符） | 回溯 / DFS |
| [other/two/LongestSubString.java](src/main/java/other/two/LongestSubString.java) | 牛客/公司题：最多含两个指定字符的最长子串 | 滑动窗口 |
| [other/two/LongestWaveSignal.java](src/main/java/other/two/LongestWaveSignal.java) | 牛客/公司题：最长波浪信号 | 字符串 / 模拟 |
| [other/two/MaximumSocialDistance.java](src/main/java/other/two/MaximumSocialDistance.java) | 牛客/公司题：最大社交距离 | 模拟 / 贪心 |
| [other/two/RobotMoveArea.java](src/main/java/other/two/RobotMoveArea.java) | 牛客/公司题：机器人移动区域 | DFS / 网格搜索 |
| [other/two/SimpleString.java](src/main/java/other/two/SimpleString.java) | 牛客/公司题：字符串化简 | 并查集 / 字符串 |
| [other/two/SpreedTime.java](src/main/java/other/two/SpreedTime.java) | 牛客/公司题：感染时间 | BFS / 网格搜索 |
| [other/two/StackLeftNumber.java](src/main/java/other/two/StackLeftNumber.java) | 牛客/公司题：栈合并（相邻和） | 栈 |
| [other/two/StudentSquare.java](src/main/java/other/two/StudentSquare.java) | 牛客/公司题：学生方阵 | DFS / 网格搜索 |
| [other/two/TreeQuery.java](src/main/java/other/two/TreeQuery.java) | 牛客/公司题：树查询 | BFS / 哈希 |

### 4.4 仓库题解按算法题型横向归类（文件视图）

> 此表为原分类文档中的文件视图，文件名为原表写法；完整的题目名称、难度、LeetCode 链接与文件对应关系见 4.2。

| 题型 | 文件 |
|---|---|
| 双指针 / 滑动窗口 | HowMuchWater2、HowMuchWater、MergeArray、RevomeElement、SumOfThreeNum、PalindromeString、ReverseString、LengthOfLongestSubstring、LongestSubString、CycleList、RemoveMidNode |
| 二分查找 | FindPeakElement、MedianOfTwoSortArray、Search、SearchInsertPosition、SearchMatrix、SearchRange、ClosestRoom、MySqrt |
| 哈希表 / 计数 | twoNum、GroupAnagrams、FourNumAdd、LongestConsecutive、FirstSingleChar、String_04、MinSetSize、OccurrencesOfElement |
| 回溯 / DFS | CombinationSum、Permute、PhoneNumCombination、GenerateBracket、RestoreIpAddresses、LetterCombination、IsSubPath、PathSum、SymmetricTree、IsSameTree |
| 树 / 二叉树 | MyTree 整个包（11 个）：深度、直径、平衡、对称、路径和、BST 验证、层序遍历、有序数组转 BST、子路径等 |
| 链表 | myList 整个包（12 个）：两数相加、环、反转、合并、回文、删除、分隔等 |
| 栈 / 队列 | BracketMatching、GenerateBracket、LongestValidParentheses、StackLeftNumber |
| 动态规划 | dp 包（10 个）+ MaxSubArray、LongestValidParentheses、RegexMatch、Feibo、NumberOfPowerfulInt、CopyFile、JumpGrid |
| 贪心 | CanJump、MergeRange、MinSetSize、MinimumCost、MaximumSaleItems、FindLongestChain、EatenApples、MaximumSocialDistance |
| 优先队列 / 堆 | EatenApples、MergeKLists |
| 位运算 / 数学 | SingleNum、Count1、SumOfTwoNum、MathOperation、GetMax、CountGoodNumbers、IsPalindrome、ReverseInterge、RomanNumber、MySqrt、PerfectNumberCounter |
| 并查集 | SmallestStringWithSwaps、SimpleString |
| BFS / 网格搜索 | LevelOrderTravers、SpreedTime、RobotMoveArea、StudentSquare、TreeQuery |
| 字符串匹配 / 解析 | IndexOfSubString、SubString、RegexMatch、MinValidStringsI/II、StringToInt、StringToDouble、ZConvert |
| 模拟 / 构造 | NextPermutation、PlusOne、ABeforeB、ReplaceDigits、StableMountains、CoordinateMove、LongestWaveSignal、Approximation、RandomNum |

### 4.5 非题解文件

- `src/main/java/Main.java`：牛客风格输入模板（明明的随机数）。
- `src/main/java/test/`（8 个）：多线程打印（PrintNumbers / PrintOddEven / PrintZeroOddEven）、JDBC（MysqlDataSourceTest）、JSON（JSONTest）、测试数据提供（CommonFunctionProvider）等。
- `src/main/java/utils/`（5 个）：`ListNode`、`DoubleNode`、`TreeNode`、`ArrayUtils`（字符串转数组）、`EncryptUtil`（基本被注释掉）。
- `src/test/java/MyTest/`（7 个）：数组 / 链表 / 字符串 / 树 / 数学的手工测试入口。

### 4.6 仓库观察与建议

1. **重复题**：LC 70 在 `dp/ClimbStairs` 与 `MyMath/ClimbingStairs` 各有一份；LC 7 在 `myString/ReverseInt` 与 `MyMath/ReverseInterge` 各有一份；LC 28 在 `IndexOfSubString` 与 `SubString` 各有一份；LC 14 在 `LongestCommonPrefix` 与 `LongestCommonSubstring`（实现其实是公共前缀）重复。
2. **命名与分类不统一**：`myArray` 里混有回溯（CombinationSum、Permute）、DP（MaxSubArray、NumberOfPowerfulInt）、位运算（SingleNum）；`myString` 里混有回溯（PhoneNumCombination）、并查集（SmallestStringWithSwaps）、DP（RegexMatch、LongestValidParentheses）。
3. **未完成 / 疑似有误**：`SearchMatrix.searchMatrix` 为空实现（LC 74）；`RestoreIpAddresses` 只有 main（LC 93）；`ProductOfNumbers.getProduct` 返回的是前 k 个数的乘积前缀，与“最后 k 个数的乘积”不符（LC 1352）。
4. **建议**：本版 `interview.md` 已提供总索引；如需更好检索，可继续统一目录和命名（如 `LC019_RemoveNthNodeFromEnd`），并修复上述未完成 / 疑似问题。

## 五、冲刺必刷 Top 60（原 interview.md 推荐）

- 数组/哈希：1、49、128、560、238、15
- 双指针/滑窗：11、42、3、209、76、438
- 字符串：344、415、5
- 二分：704、35、34、33
- 栈/单调栈：20、155、394、739
- 链表：206、21、141、142、160、234、19、2、23、25
- 树：94/102/104、226、101、98、199、236、543、124
- 回溯：17、22、46、78、39、79
- DP：70、53、121、198、322、300、1143、72、5、62、64、139、416
- 图：200、994、207、210
- 堆：215、347
- 贪心：55、56
- 位运算/数学：136、69

## 六、4 周参考节奏

| 周 | 内容 | 目标 |
|---|---|---|
| 第 1 周 | 哈希 / 计数、双指针、滑动窗口、数组 / 前缀和、字符串 | 刷完这些专题的 P0，形成滑动窗口 / 双指针模板 |
| 第 2 周 | 二分查找、栈 / 单调栈、链表、二叉树、图论基础 | 链表 6 大操作、树 4 种遍历 + BFS/DFS/拓扑模板 |
| 第 3 周 | 回溯、堆、贪心、设计题、技巧 / 排序 | 每个模式 3-5 题，能口述复杂度和边界；手写 LRU/Trie |
| 第 4 周 | 动态规划 + 综合复盘 | DP 四步法（状态 / 转移 / 初始化 / 遍历顺序），每天 1 题限时模拟 |
| 之后 | 扩展选刷 + 模拟面试 | 每周 2 次 AI 模拟面试，45 分钟限时 |

## 七、数据来源与校验

- LeetCode 题目元数据（题号、英文名、slug、难度）来自 `https://leetcode.cn/api/problems/all/`，2026-12-18 获取。
- 校验结果：三份文档合计 **267** 道不重复 LC 全部命中官方数据；合并主清单 **224** 道均有题目名称、官方难度和 LeetCode 链接；主清单无重复题号；仓库索引 **100** 个 LC 题解文件和 **31** 个非 LC 练习均已列出。
- 覆盖情况：合并主清单中有 **53** 道题存在仓库 Java 题解；仓库索引中有 **43** 道 LC 不在主清单内。
- 原始文件 `docs/leetcode-interview-problem-set.md`、`docs/leetcode-problem-categories.md` 保留不变；本文件是它们的合并版本。

