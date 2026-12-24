# LeetCode 面试高频题 + 提高篇（合并版）

> **合并来源**：根目录 `interview.md`（原专题刷题清单）+ `docs/leetcode-interview-problem-set.md`（面试高频题集）+ `docs/leetcode-problem-categories.md`（仓库题解分类索引）+ [EndlessCheng/codeforces-go/leetcode/SOLUTIONS.md](https://github.com/EndlessCheng/codeforces-go/blob/master/leetcode/SOLUTIONS.md)（高质量题解精选）。
> **整理日期**：2026-12-22（在 2026-12-18 版本基础上加入 EC 精选）。所有 LeetCode 题的题目名称、难度和链接均按 LeetCode 官方数据（`leetcode.cn`）补全；EC 的 4 道非标准编号沿用原题号。
> **本次新增**：EC 题解精选 152 道（148 道 LC + 4 道非标准编号），其中 18 道已在主清单中，新增 134 道。合并后按优先级分为两部分：**面试高频题 179**（P0/P1/P2）+ **提高篇 179**（扩展；原清单扩展 45 + EC 精选新增 134）。

## 一、四份文档对比

### 1.1 定位与覆盖

| 文档 | 定位 | LeetCode 题量 | 结构 / 优点 | 不足 |
|---|---|---|---|---|
| 原 `interview.md` | 专题刷题清单 | 132 道（去重后；原表 133 行，LC 5 重复出现） | 13 个专题；每题有要点和 ★/◐/○ 级别；另附冲刺 Top 60 与 4 周计划，适合按专题复习 | 没有题目链接；与面试题单有 47 道题的优先级不一致；缺少设计题/技巧排序等独立专题；LC 5 重复出现 |
| `docs/leetcode-interview-problem-set.md` | 面试高频题集 | 205 道（150 主清单 + 55 扩展） | 16 个专题；有题目链接、难度、P0/P1/P2 优先级、来源、刷法和 4 周节奏 | 没有仓库题解映射；没有每道题的要点 |
| `docs/leetcode-problem-categories.md` | 仓库扫描 / 题解索引 | 96 道 LC（100 个 LC 题解文件，去重后 96）+ 31 个非 LC 练习 | 按 Java 包列出已有题解文件；有文件级索引；标注重复、未完成和命名问题 | 没有优先级；没有 LeetCode 难度和链接；不区分面试优先级 |
| `EndlessCheng/codeforces-go/leetcode/SOLUTIONS.md` | 高质量题解精选（非题单） | 148 道 LC（另有 4 道非标准编号） | 题解质量高、带图解/动画；覆盖大量进阶题（DP、贪心、数学、图论等） | 不按面试频率；与加入前主清单仅 18 道重合；“难度”列多数是难度分，不是 LeetCode 难度 |

### 1.2 重叠与合并结果

| 统计项 | 数值 |
|---|---:|
| 原 interview 与面试题单重叠 | 113 道 |
| 原 interview 独有 | 19 道 |
| 面试题单独有 | 92 道 |
| 加入 EC 前主清单（去重后） | 224 道 |
| 仓库索引中进入主清单的 LC | 53 道 |
| 仓库索引独有的 LC（只在仓库索引） | 43 道 |
| 三份文档 LC 并集 | 267 道 |
| EC 题数 | 152 道（148 道 LC + 4 道非标准编号） |
| EC 与加入前主清单重合 | 18 道 |
| EC 新增 | 134 道（130 道 LC + 4 道非标准编号） |
| 四份文档 LC 并集 | 397 道（另有 4 道非标准编号） |
| 合并后总题数 | 358 道（面试高频题 179 + 提高篇 179；354 道 LC + 4 道非标准编号） |
| 拆分口径 | 面试高频题 = P0/P1/P2；提高篇 = 扩展（原清单扩展 45 + EC 精选新增 134） |
| 合并后优先级 | P0 82 / P1 87 / P2 10 / 扩展 179 |

### 1.3 合并时做过的修正

- **优先级冲突**：两份清单对 **47** 道题的标注不同；本版取较高优先级（P0 > P1 > P2 > 扩展）。合并后 P0 有 82 道，比面试题单原来的 53 道多 29 道（其中 24 道为原稿 ★ 而面试题单未列 P0，5 道为原稿独有 P0）。
- **重复题**：原 interview 中的 LC 5（最长回文子串）在字符串、DP 两节重复出现，合并后只保留一次。
- **合并编号拆分**：原 interview 的 `94/144/145`、`232/225` 组合行已拆成独立题目，并补全题名、难度和链接。
- **难度校正**：原 interview 将 LC 72（编辑距离）标为困难，官方难度为中等；本版难度统一按 LeetCode 官方数据。
- **专题重整**：原 interview 的 13 个专题按面试题单的 16 个专题重新归类，新增「设计题」「技巧 / 排序」；原稿独有的 LC 18（四数之和）归入「双指针 / 滑动窗口」。
- **链接/只保留策略**：原三份文档的 267 道 LC 全部按官方 slug 生成链接并统一难度。
- **仓库题解**：131 个题解文件全部保留（含 LC 70/7/28/14 的重复文件）；未完成或疑似有误的 3 个文件用 ⚠ 标出。
- **按优先级拆分（本版）**：P0/P1/P2 → 面试高频题（179 题）；扩展 → 提高篇（179 题：原清单扩展 45 + EC 精选新增 134）。
- **EC精选**：新增 **134** 道（130 道 LC + 4 道非标准编号），来源标 `EC精选`，优先级统一为 `扩展`；不改变原 224 题的优先级。
- **EC 重合题**：18 道已在加入前主清单中的题，在来源列追加 `EC精选`，不重复添加。
- **EC 难度口径**：EC 原表的“难度”列多数是难度分，不用于面试难度；新题统一采用 LeetCode 官方难度，非标准编号按 EC 原表标签。
- **EC 去重与非标准编号**：原表 1261、2386、1262、1976、LCP 24 重复出现，已去重；面试题 17.05、面试题 16.19、LCP 24、剑指 Offer 47 一并纳入，题号保留原格式。

## 二、使用说明

### 2.1 优先级定义

- **P0 必刷**：面试最高频，必须能在 25 分钟内独立写对，先刷这些。
- **P1 高频**：常见中等题，覆盖主要模式，P0 刷完接着刷。
- **P2 进阶**：Hard 或低频加分项，冲刺阶段再看。
- **扩展**：时间充足或目标公司偏爱这些题型时再刷。
- **按级别划分**：P0/P1/P2 → 第三部分「面试高频题」；扩展 → 第四部分「提高篇」。
- **EC精选**：来自 EndlessCheng 的高质量题解精选，不是面试频率排序；新增题统一按 `扩展` 处理，时间充裕时再刷。

### 2.2 合并规则

- 原 interview 的 ★/◐/○ 映射为 P0/P1/P2；与面试题单不一致时取较高优先级。
- **难度**统一采用 LeetCode 官方难度；**链接**统一使用 LeetCode 中国站。
- **来源**：`热100` = 热题 100；`补充` = 面试经典 150 / 高频补充；`扩展` = 原面试题单的扩展选刷；`原稿` = 原 `interview.md`；`EC精选` = EndlessCheng SOLUTIONS.md（新题统一为扩展优先级，难度按 LeetCode 官方）。
- **已有题解**：链接到仓库内 Java 文件；⚠ 表示该文件存在未完成或疑似问题。
- **分类**：面试高频题 = P0/P1/P2；提高篇 = 扩展（原清单扩展 + EC精选）。
- **状态**：可按自己的进度填写：未做 / 复习中 / 已掌握（表中已有的 ✅ 可自行调整）。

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

## 三、面试高频题（179 题）

> P0/P1/P2 共 179 题：P0 82、P1 87、P2 10。按 16 个专题归类，每道题只出现一次。

### 专题统计

| 专题 | 题数 | P0 | P1 | P2 |
|---|---:|---:|---:|---:|
| 哈希 / 计数 | 4 | 3 | 1 | 0 |
| 双指针 / 滑动窗口 | 16 | 9 | 6 | 1 |
| 数组 / 前缀和 / 矩阵 | 11 | 4 | 7 | 0 |
| 二分查找 | 10 | 5 | 5 | 0 |
| 栈 / 队列 / 单调栈 | 8 | 3 | 5 | 0 |
| 链表 | 15 | 10 | 5 | 0 |
| 二叉树 / 树 / BST | 23 | 12 | 10 | 1 |
| 图论 / 拓扑 / 并查集 / BFS / DFS | 12 | 5 | 7 | 0 |
| 回溯 | 13 | 6 | 5 | 2 |
| 堆 / TopK / 优先队列 | 3 | 2 | 1 | 0 |
| 贪心 | 10 | 3 | 6 | 1 |
| 动态规划 | 26 | 11 | 11 | 4 |
| 字符串 | 11 | 4 | 7 | 0 |
| 位运算 / 数学 | 8 | 2 | 5 | 1 |
| 设计题 | 8 | 3 | 5 | 0 |
| 技巧 / 排序 | 1 | 0 | 1 | 0 |
| **合计** | **179** | **82** | **87** | **10** |

### 3.1 哈希 / 计数（4 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 ✅ \| ◐ |
|---:|---|---|---|---|---|---|---|
| 1 | [两数之和](https://leetcode.cn/problems/two-sum/) | 简单 | P0 | 热100 + 原稿 + EC精选 | 哈希表 | [myArray/twoNum.java](src/main/java/myArray/twoNum.java) | ✅ |
| 49 | [字母异位词分组](https://leetcode.cn/problems/group-anagrams/) | 中等 | P0 | 热100 + 原稿 | 哈希 + 排序 | [myArray/GroupAnagrams.java](src/main/java/myArray/GroupAnagrams.java) | ✅ |
| 128 | [最长连续序列](https://leetcode.cn/problems/longest-consecutive-sequence/) | 中等 | P0 | 热100 + 原稿 | 哈希 set，O(n) | [myArray/LongestConsecutive.java](src/main/java/myArray/LongestConsecutive.java) | ✅ |
| 169 | [多数元素](https://leetcode.cn/problems/majority-element/) | 简单 | P1 | 热100 | — | — | ✅ |

### 3.2 双指针 / 滑动窗口（16 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 3 | [无重复字符的最长子串](https://leetcode.cn/problems/longest-substring-without-repeating-characters/) | 中等 | P0 | 热100 + 原稿 | 滑窗 + set/哈希 | [myString/LengthOfLongestSubstring.java](src/main/java/myString/LengthOfLongestSubstring.java) |  |
| 11 | [盛最多水的容器](https://leetcode.cn/problems/container-with-most-water/) | 中等 | P0 | 热100 + 原稿 | 对撞指针 | [myArray/HowMuchWater2.java](src/main/java/myArray/HowMuchWater2.java) | ✅ |
| 15 | [三数之和](https://leetcode.cn/problems/3sum/) | 中等 | P0 | 热100 + 原稿 | 排序 + 双指针 + 去重 | [myArray/SumOfThreeNum.java](src/main/java/myArray/SumOfThreeNum.java) | ✅ |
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

### 3.3 数组 / 前缀和 / 矩阵（11 题）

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

### 3.4 二分查找（10 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 33 | [搜索旋转排序数组](https://leetcode.cn/problems/search-in-rotated-sorted-array/) | 中等 | P0 | 热100 + 原稿 | 分段二分 | [myArray/Search.java](src/main/java/myArray/Search.java) |  |
| 34 | [在排序数组中查找元素的第一个和最后一个位置](https://leetcode.cn/problems/find-first-and-last-position-of-element-in-sorted-array/) | 中等 | P0 | 热100 + 原稿 | 左右边界 | [myArray/SearchRange.java](src/main/java/myArray/SearchRange.java) |  |
| 35 | [搜索插入位置](https://leetcode.cn/problems/search-insert-position/) | 简单 | P0 | 热100 + 原稿 | 边界 | [myArray/SearchInsertPosition.java](src/main/java/myArray/SearchInsertPosition.java) |  |
| 74 | [搜索二维矩阵](https://leetcode.cn/problems/search-a-2d-matrix/) | 中等 | P0 | 热100 + 原稿 | 二分/坐标映射 | [myArray/SearchMatrix.java](src/main/java/myArray/SearchMatrix.java) ⚠ |  |
| 704 | [二分查找](https://leetcode.cn/problems/binary-search/) | 简单 | P0 | 扩展 + 原稿 | 模板 | — |  |
| 4 | [寻找两个正序数组的中位数](https://leetcode.cn/problems/median-of-two-sorted-arrays/) | 困难 | P1 | 热100 + 原稿 + EC精选 | 二分划分 | [myArray/MedianOfTwoSortArray.java](src/main/java/myArray/MedianOfTwoSortArray.java) |  |
| 153 | [寻找旋转排序数组中的最小值](https://leetcode.cn/problems/find-minimum-in-rotated-sorted-array/) | 中等 | P1 | 热100 + 原稿 | 二分 | — |  |
| 278 | [第一个错误的版本](https://leetcode.cn/problems/first-bad-version/) | 简单 | P1 | 补充 | — | — |  |
| 287 | [寻找重复数](https://leetcode.cn/problems/find-the-duplicate-number/) | 中等 | P1 | 热100 | — | — |  |
| 875 | [爱吃香蕉的珂珂](https://leetcode.cn/problems/koko-eating-bananas/) | 中等 | P1 | 补充 | — | — |  |

### 3.5 栈 / 队列 / 单调栈（8 题）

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

### 3.6 链表（15 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 2 | [两数相加](https://leetcode.cn/problems/add-two-numbers/) | 中等 | P0 | 热100 + 原稿 + EC精选 | 进位 | [myList/AddTwoNumber.java](src/main/java/myList/AddTwoNumber.java) |  |
| 19 | [删除链表的倒数第 N 个结点](https://leetcode.cn/problems/remove-nth-node-from-end-of-list/) | 中等 | P0 | 热100 + 原稿 | 快慢指针 | [myList/DeleteLastKNode.java](src/main/java/myList/DeleteLastKNode.java) |  |
| 21 | [合并两个有序链表](https://leetcode.cn/problems/merge-two-sorted-lists/) | 简单 | P0 | 热100 + 原稿 | 归并 | [myList/MergeSortedList.java](src/main/java/myList/MergeSortedList.java) |  |
| 23 | [合并 K 个升序链表](https://leetcode.cn/problems/merge-k-sorted-lists/) | 困难 | P0 | 热100 + 原稿 + EC精选 | 堆/分治 | [myList/MergeKLists.java](src/main/java/myList/MergeKLists.java) |  |
| 141 | [环形链表](https://leetcode.cn/problems/linked-list-cycle/) | 简单 | P0 | 热100 + 原稿 | 快慢指针 | [myList/CycleList.java](src/main/java/myList/CycleList.java) |  |
| 142 | [环形链表 II](https://leetcode.cn/problems/linked-list-cycle-ii/) | 中等 | P0 | 热100 + 原稿 | 数学推导 | — |  |
| 143 | [重排链表](https://leetcode.cn/problems/reorder-list/) | 中等 | P0 | 补充 + 原稿 | 中点+反转+合并 | — |  |
| 160 | [相交链表](https://leetcode.cn/problems/intersection-of-two-linked-lists/) | 简单 | P0 | 热100 + 原稿 + EC精选 | 双指针相遇 | — |  |
| 206 | [反转链表](https://leetcode.cn/problems/reverse-linked-list/) | 简单 | P0 | 热100 + 原稿 | 迭代/递归 | [myList/ReverseList.java](src/main/java/myList/ReverseList.java) |  |
| 234 | [回文链表](https://leetcode.cn/problems/palindrome-linked-list/) | 简单 | P0 | 热100 + 原稿 | 中点 + 反转 | [myList/PalindromeList_05.java](src/main/java/myList/PalindromeList_05.java) |  |
| 24 | [两两交换链表中的节点](https://leetcode.cn/problems/swap-nodes-in-pairs/) | 中等 | P1 | 热100 + 原稿 | 迭代/递归 | — |  |
| 25 | [K 个一组翻转链表](https://leetcode.cn/problems/reverse-nodes-in-k-group/) | 困难 | P1 | 热100 + 原稿 | 分段反转 | — |  |
| 82 | [删除排序链表中的重复元素 II](https://leetcode.cn/problems/remove-duplicates-from-sorted-list-ii/) | 中等 | P1 | 补充 | — | — |  |
| 138 | [随机链表的复制](https://leetcode.cn/problems/copy-list-with-random-pointer/) | 中等 | P1 | 热100 | — | — |  |
| 148 | [排序链表](https://leetcode.cn/problems/sort-list/) | 中等 | P1 | 热100 + 原稿 | 归并排序 | — |  |

### 3.7 二叉树 / 树 / BST（23 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 94 | [二叉树的中序遍历](https://leetcode.cn/problems/binary-tree-inorder-traversal/) | 简单 | P0 | 热100 + 原稿 + EC精选 | 递归/迭代 | — |  |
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
| 105 | [从前序与中序遍历序列构造二叉树](https://leetcode.cn/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) | 中等 | P1 | 热100 + 原稿 + EC精选 | 分治 | — |  |
| 106 | [从中序与后序遍历序列构造二叉树](https://leetcode.cn/problems/construct-binary-tree-from-inorder-and-postorder-traversal/) | 中等 | P1 | 补充 + EC精选 | — | — |  |
| 108 | [将有序数组转换为二叉搜索树](https://leetcode.cn/problems/convert-sorted-array-to-binary-search-tree/) | 简单 | P1 | 热100 + 原稿 | 二分构造 | [MyTree/ConvertSortedArraytoBinarySearchTree.java](src/main/java/MyTree/ConvertSortedArraytoBinarySearchTree.java) |  |
| 110 | [平衡二叉树](https://leetcode.cn/problems/balanced-binary-tree/) | 简单 | P1 | 原稿 | 自底向上 | [MyTree/IsBlance.java](src/main/java/MyTree/IsBlance.java) |  |
| 114 | [二叉树展开为链表](https://leetcode.cn/problems/flatten-binary-tree-to-linked-list/) | 中等 | P1 | 热100 | — | — |  |
| 129 | [求根节点到叶节点数字之和](https://leetcode.cn/problems/sum-root-to-leaf-numbers/) | 中等 | P1 | 补充 | — | — |  |
| 230 | [二叉搜索树中第 K 小的元素](https://leetcode.cn/problems/kth-smallest-element-in-a-bst/) | 中等 | P1 | 热100 | — | — |  |
| 235 | [二叉搜索树的最近公共祖先](https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-search-tree/) | 中等 | P1 | 补充 | — | — |  |
| 437 | [路径总和 III](https://leetcode.cn/problems/path-sum-iii/) | 中等 | P1 | 热100 + 原稿 | 前缀和+DFS | — |  |
| 297 | [二叉树的序列化与反序列化](https://leetcode.cn/problems/serialize-and-deserialize-binary-tree/) | 困难 | P2 | 扩展 + 原稿 | 遍历编码 | — |  |

### 3.8 图论 / 拓扑 / 并查集 / BFS / DFS（12 题）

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

### 3.9 回溯（13 题）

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

### 3.10 堆 / TopK / 优先队列（3 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 215 | [数组中的第 K 个最大元素](https://leetcode.cn/problems/kth-largest-element-in-an-array/) | 中等 | P0 | 热100 + 原稿 | 快排选择 / 堆 | — |  |
| 347 | [前 K 个高频元素](https://leetcode.cn/problems/top-k-frequent-elements/) | 中等 | P0 | 热100 + 原稿 | 桶排序 / 堆 | — |  |
| 703 | [数据流中的第 K 大元素](https://leetcode.cn/problems/kth-largest-element-in-a-stream/) | 简单 | P1 | 原稿 | 小顶堆 | — |  |

### 3.11 贪心（10 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 55 | [跳跃游戏](https://leetcode.cn/problems/jump-game/) | 中等 | P0 | 热100 + 原稿 | 最远可达 | [myArray/CanJump.java](src/main/java/myArray/CanJump.java) |  |
| 121 | [买卖股票的最佳时机](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock/) | 简单 | P0 | 热100 + 原稿 | 贪心/DP | [MyMath/MaxProfit.java](src/main/java/MyMath/MaxProfit.java) |  |
| 122 | [买卖股票的最佳时机 II](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-ii/) | 中等 | P0 | 补充 + 原稿 | 贪心/DP | — |  |
| 45 | [跳跃游戏 II](https://leetcode.cn/problems/jump-game-ii/) | 中等 | P1 | 热100 + 原稿 | 贪心 | — |  |
| 134 | [加油站](https://leetcode.cn/problems/gas-station/) | 中等 | P1 | 补充 + EC精选 | — | — |  |
| 435 | [无重叠区间](https://leetcode.cn/problems/non-overlapping-intervals/) | 中等 | P1 | 原稿 | 贪心 | — |  |
| 452 | [用最少数量的箭引爆气球](https://leetcode.cn/problems/minimum-number-of-arrows-to-burst-balloons/) | 中等 | P1 | 原稿 | 区间贪心 | — |  |
| 455 | [分发饼干](https://leetcode.cn/problems/assign-cookies/) | 简单 | P1 | 补充 | — | — |  |
| 763 | [划分字母区间](https://leetcode.cn/problems/partition-labels/) | 中等 | P1 | 热100 + 原稿 | 贪心+哈希 | — |  |
| 135 | [分发糖果](https://leetcode.cn/problems/candy/) | 困难 | P2 | 补充 + 原稿 | 两遍遍历 | — |  |

### 3.12 动态规划（26 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 5 | [最长回文子串](https://leetcode.cn/problems/longest-palindromic-substring/) | 中等 | P0 | 热100 + 原稿 | DP/中心扩展 | [myString/LongestPalindromeSubstring.java](src/main/java/myString/LongestPalindromeSubstring.java) |  |
| 62 | [不同路径](https://leetcode.cn/problems/unique-paths/) | 中等 | P0 | 热100 + 原稿 | 网格 DP | — |  |
| 64 | [最小路径和](https://leetcode.cn/problems/minimum-path-sum/) | 中等 | P0 | 热100 + 原稿 | 网格 DP | — |  |
| 70 | [爬楼梯](https://leetcode.cn/problems/climbing-stairs/) | 简单 | P0 | 热100 + 原稿 + EC精选 | 入门 | [dp/ClimbStairs.java](src/main/java/dp/ClimbStairs.java)<br>[MyMath/ClimbingStairs.java](src/main/java/MyMath/ClimbingStairs.java) |  |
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

### 3.13 字符串（11 题）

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

### 3.14 位运算 / 数学（8 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 69 | [x 的平方根](https://leetcode.cn/problems/sqrtx/) | 简单 | P0 | 原稿 | 二分/牛顿 | [MyMath/MySqrt.java](src/main/java/MyMath/MySqrt.java) |  |
| 136 | [只出现一次的数字](https://leetcode.cn/problems/single-number/) | 简单 | P0 | 热100 + 原稿 | 异或 | [myArray/SingleNum.java](src/main/java/myArray/SingleNum.java) |  |
| 50 | [Pow(x, n)](https://leetcode.cn/problems/powx-n/) | 中等 | P1 | 补充 + 原稿 + EC精选 | 快速幂 | — |  |
| 172 | [阶乘后的零](https://leetcode.cn/problems/factorial-trailing-zeroes/) | 中等 | P1 | 补充 | — | — |  |
| 191 | [位 1 的个数](https://leetcode.cn/problems/number-of-1-bits/) | 简单 | P1 | 原稿 | 位运算 | [MyMath/Count1.java](src/main/java/MyMath/Count1.java) |  |
| 268 | [丢失的数字](https://leetcode.cn/problems/missing-number/) | 简单 | P1 | 原稿 | 异或/求和 | — |  |
| 338 | [比特位计数](https://leetcode.cn/problems/counting-bits/) | 简单 | P1 | 补充 + 原稿 | DP+位运算 | — |  |
| 166 | [分数到小数](https://leetcode.cn/problems/fraction-to-recurring-decimal/) | 中等 | P2 | 原稿 | 哈希+模拟 | — |  |

### 3.15 设计题（8 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 146 | [LRU 缓存](https://leetcode.cn/problems/lru-cache/) | 中等 | P0 | 热100 + EC精选 | — | — |  |
| 155 | [最小栈](https://leetcode.cn/problems/min-stack/) | 中等 | P0 | 热100 + 原稿 | 辅助栈 | — |  |
| 208 | [实现 Trie (前缀树)](https://leetcode.cn/problems/implement-trie-prefix-tree/) | 中等 | P0 | 热100 | — | — |  |
| 173 | [二叉搜索树迭代器](https://leetcode.cn/problems/binary-search-tree-iterator/) | 中等 | P1 | 补充 | — | — |  |
| 211 | [添加与搜索单词 - 数据结构设计](https://leetcode.cn/problems/design-add-and-search-words-data-structure/) | 中等 | P1 | 补充 | — | — |  |
| 225 | [用队列实现栈](https://leetcode.cn/problems/implement-stack-using-queues/) | 简单 | P1 | 扩展 + 原稿 | 基本结构 | — |  |
| 232 | [用栈实现队列](https://leetcode.cn/problems/implement-queue-using-stacks/) | 简单 | P1 | 扩展 + 原稿 | 基本结构 | — |  |
| 295 | [数据流的中位数](https://leetcode.cn/problems/find-median-from-data-stream/) | 困难 | P1 | 热100 + 原稿 | 双堆 | — |  |

### 3.16 技巧 / 排序（1 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 31 | [下一个排列](https://leetcode.cn/problems/next-permutation/) | 中等 | P1 | 热100 | — | [myArray/NextPermutation.java](src/main/java/myArray/NextPermutation.java) |  |

## 四、提高篇（179 题）

> 扩展题 179 道：原清单扩展 45 + EC 精选新增 134；其中 EC精选 140 道（134 道新增 + 6 道与主清单扩展重合），原清单扩展 39 道。按 16 个专题归类，每道题只出现一次。

### 专题统计

| 专题 | 题数 | 其中 EC精选 |
|---|---:|---:|
| 哈希 / 计数 | 8 | 0 |
| 双指针 / 滑动窗口 | 7 | 6 |
| 数组 / 前缀和 / 矩阵 | 13 | 10 |
| 二分查找 | 6 | 6 |
| 栈 / 队列 / 单调栈 | 10 | 8 |
| 链表 | 2 | 0 |
| 二叉树 / 树 / BST | 7 | 6 |
| 图论 / 拓扑 / 并查集 / BFS / DFS | 12 | 10 |
| 回溯 | 1 | 0 |
| 堆 / TopK / 优先队列 | 7 | 5 |
| 贪心 | 16 | 16 |
| 动态规划 | 49 | 44 |
| 字符串 | 4 | 1 |
| 位运算 / 数学 | 19 | 17 |
| 设计题 | 6 | 1 |
| 技巧 / 排序 | 12 | 10 |
| **合计** | **179** | **140** |

### 4.1 哈希 / 计数（8 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 ✅ \| ◐ |
|---:|---|---|---|---|---|---|---|
| 202 | [快乐数](https://leetcode.cn/problems/happy-number/) | 简单 | 扩展 | 扩展 | — | — | ✅ |
| 205 | [同构字符串](https://leetcode.cn/problems/isomorphic-strings/) | 简单 | 扩展 | 扩展 | — | — | ✅ |
| 219 | [存在重复元素 II](https://leetcode.cn/problems/contains-duplicate-ii/) | 简单 | 扩展 | 扩展 | — | — | ✅ |
| 242 | [有效的字母异位词](https://leetcode.cn/problems/valid-anagram/) | 简单 | 扩展 | 扩展 | — | [myString/String_04.java](src/main/java/myString/String_04.java) | ✅ |
| 383 | [赎金信](https://leetcode.cn/problems/ransom-note/) | 简单 | 扩展 | 扩展 | — | — | ✅ |
| 387 | [字符串中的第一个唯一字符](https://leetcode.cn/problems/first-unique-character-in-a-string/) | 简单 | 扩展 | 扩展 | — | [myString/FirstSingleChar.java](src/main/java/myString/FirstSingleChar.java) | ✅ |
| 448 | [找到所有数组中消失的数字](https://leetcode.cn/problems/find-all-numbers-disappeared-in-an-array/) | 简单 | 扩展 | 扩展 | — | — | ✅ |
| 454 | [四数相加 II](https://leetcode.cn/problems/4sum-ii/) | 中等 | 扩展 | 扩展 | — | [myArray/FourNumAdd.java](src/main/java/myArray/FourNumAdd.java) | ✅ |

### 4.2 双指针 / 滑动窗口（7 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 80 | [删除有序数组中的重复项 II](https://leetcode.cn/problems/remove-duplicates-from-sorted-array-ii/) | 中等 | 扩展 | 扩展 | — | — |  |
| 795 | [区间子数组个数](https://leetcode.cn/problems/number-of-subarrays-with-bounded-maximum/) | 中等 | 扩展 | EC精选 | EC：滑动窗口 | — |  |
| 1234 | [替换子串得到平衡字符串](https://leetcode.cn/problems/replace-the-substring-for-balanced-string/) | 中等 | 扩展 | EC精选 | EC：滑动窗口 | — |  |
| 1574 | [删除最短的子数组使剩余数组有序](https://leetcode.cn/problems/shortest-subarray-to-be-removed-to-make-array-sorted/) | 中等 | 扩展 | EC精选 | EC：滑动窗口 | — |  |
| 1658 | [将 x 减到 0 的最小操作数](https://leetcode.cn/problems/minimum-operations-to-reduce-x-to-zero/) | 中等 | 扩展 | EC精选 | EC：滑动窗口 | — |  |
| 1782 | [统计点对的数目](https://leetcode.cn/problems/count-pairs-of-nodes/) | 困难 | 扩展 | EC精选 | EC：滑动窗口 | — |  |
| 2106 | [摘水果](https://leetcode.cn/problems/maximum-fruits-harvested-after-at-most-k-steps/) | 困难 | 扩展 | EC精选 | EC：滑动窗口 | — |  |

### 4.3 数组 / 前缀和 / 矩阵（13 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 36 | [有效的数独](https://leetcode.cn/problems/valid-sudoku/) | 中等 | 扩展 | 扩展 | — | — |  |
| 228 | [汇总区间](https://leetcode.cn/problems/summary-ranges/) | 简单 | 扩展 | 扩展 | — | — |  |
| 289 | [生命游戏](https://leetcode.cn/problems/game-of-life/) | 中等 | 扩展 | 扩展 | — | — |  |
| 303 | [区域和检索 - 数组不可变](https://leetcode.cn/problems/range-sum-query-immutable/) | 简单 | 扩展 | 扩展 + EC精选 | — | — |  |
| 304 | [二维区域和检索 - 矩阵不可变](https://leetcode.cn/problems/range-sum-query-2d-immutable/) | 中等 | 扩展 | 扩展 + EC精选 | — | — |  |
| 307 | [区域和检索 - 数组可修改](https://leetcode.cn/problems/range-sum-query-mutable/) | 中等 | 扩展 | EC精选 | EC：树状数组 | — |  |
| 1031 | [两个无重叠子数组的最大和](https://leetcode.cn/problems/maximum-sum-of-two-non-overlapping-subarrays/) | 中等 | 扩展 | EC精选 | EC：前缀和 | — |  |
| 1094 | [拼车](https://leetcode.cn/problems/car-pooling/) | 中等 | 扩展 | EC精选 | EC：差分数组 | — |  |
| 1177 | [构建回文串检测](https://leetcode.cn/problems/can-make-palindrome-from-substring/) | 中等 | 扩展 | EC精选 | EC：前缀和 | — |  |
| 1590 | [使数组和能被 P 整除](https://leetcode.cn/problems/make-sum-divisible-by-p/) | 中等 | 扩展 | EC精选 | EC：前缀和与哈希表 | — |  |
| 2132 | [用邮票贴满网格图](https://leetcode.cn/problems/stamping-the-grid/) | 困难 | 扩展 | EC精选 | EC：差分数组 | — |  |
| 2251 | [花期内花的数目](https://leetcode.cn/problems/number-of-flowers-in-full-bloom/) | 困难 | 扩展 | EC精选 | EC：差分数组 | — |  |
| 面试题 17.05 | [字母与数字](https://leetcode.cn/problems/find-longest-subarray-lcci/) | 中等 | 扩展 | EC精选 | EC：前缀和与哈希表 | — |  |

### 4.4 二分查找（6 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 275 | [H 指数 II](https://leetcode.cn/problems/h-index-ii/) | 中等 | 扩展 | EC精选 | EC：二分 | — |  |
| 878 | [第 N 个神奇数字](https://leetcode.cn/problems/nth-magical-number/) | 困难 | 扩展 | EC精选 | EC：二分 | — |  |
| 1901 | [寻找峰值 II](https://leetcode.cn/problems/find-a-peak-element-ii/) | 中等 | 扩展 | EC精选 | EC：二分 | — |  |
| 2386 | [找出数组的第 K 大和](https://leetcode.cn/problems/find-the-k-sum-of-an-array/) | 困难 | 扩展 | EC精选 | EC：二分 | — |  |
| 2517 | [礼盒的最大甜蜜度](https://leetcode.cn/problems/maximum-tastiness-of-candy-basket/) | 中等 | 扩展 | EC精选 | EC：二分 | — |  |
| 2594 | [修车的最少时间](https://leetcode.cn/problems/minimum-time-to-repair-cars/) | 中等 | 扩展 | EC精选 | EC：二分 | — |  |

### 4.5 栈 / 队列 / 单调栈（10 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 224 | [基本计算器](https://leetcode.cn/problems/basic-calculator/) | 困难 | 扩展 | 扩展 | — | — |  |
| 227 | [基本计算器 II](https://leetcode.cn/problems/basic-calculator-ii/) | 中等 | 扩展 | 扩展 | — | — |  |
| 316 | [去除重复字母](https://leetcode.cn/problems/remove-duplicate-letters/) | 中等 | 扩展 | EC精选 | EC：单调栈 | — |  |
| 862 | [和至少为 K 的最短子数组](https://leetcode.cn/problems/shortest-subarray-with-sum-at-least-k/) | 困难 | 扩展 | EC精选 | EC：单调队列 | — |  |
| 907 | [子数组的最小值之和](https://leetcode.cn/problems/sum-of-subarray-minimums/) | 中等 | 扩展 | EC精选 | EC：单调栈 | — |  |
| 1019 | [链表中的下一个更大节点](https://leetcode.cn/problems/next-greater-node-in-linked-list/) | 中等 | 扩展 | EC精选 | EC：单调栈 | — |  |
| 1124 | [表现良好的最长时间段](https://leetcode.cn/problems/longest-well-performing-interval/) | 中等 | 扩展 | EC精选 | EC：单调栈 | — |  |
| 1944 | [队列中可以看到的人数](https://leetcode.cn/problems/number-of-visible-people-in-a-queue/) | 困难 | 扩展 | EC精选 | EC：单调栈 | — |  |
| 2116 | [判断一个括号字符串是否有效](https://leetcode.cn/problems/check-if-a-parentheses-string-can-be-valid/) | 中等 | 扩展 | EC精选 | EC：合法括号字符串 | — |  |
| 2454 | [下一个更大元素 IV](https://leetcode.cn/problems/next-greater-element-iv/) | 困难 | 扩展 | EC精选 | EC：单调栈 | — |  |

### 4.6 链表（2 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 61 | [旋转链表](https://leetcode.cn/problems/rotate-list/) | 中等 | 扩展 | 扩展 | — | — |  |
| 445 | [两数相加 II](https://leetcode.cn/problems/add-two-numbers-ii/) | 中等 | 扩展 | 扩展 | — | — |  |

### 4.7 二叉树 / 树 / BST（7 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 637 | [二叉树的层平均值](https://leetcode.cn/problems/average-of-levels-in-binary-tree/) | 简单 | 扩展 | 扩展 | — | — |  |
| 889 | [根据前序和后序遍历构造二叉树](https://leetcode.cn/problems/construct-binary-tree-from-preorder-and-postorder-traversal/) | 中等 | 扩展 | EC精选 | EC：二叉树 | — |  |
| 1261 | [在受污染的二叉树中查找元素](https://leetcode.cn/problems/find-elements-in-a-contaminated-binary-tree/) | 中等 | 扩展 | EC精选 | EC：二叉树 | — |  |
| 1376 | [通知所有员工所需的时间](https://leetcode.cn/problems/time-needed-to-inform-all-employees/) | 中等 | 扩展 | EC精选 | EC：树 | — |  |
| 1377 | [T 秒后青蛙的位置](https://leetcode.cn/problems/frog-position-after-t-seconds/) | 困难 | 扩展 | EC精选 | EC：树 | — |  |
| 1483 | [树节点的第 K 个祖先](https://leetcode.cn/problems/kth-ancestor-of-a-tree-node/) | 困难 | 扩展 | EC精选 | EC：LCA | — |  |
| 2003 | [每棵子树内缺失的最小基因值](https://leetcode.cn/problems/smallest-missing-genetic-value-in-each-subtree/) | 困难 | 扩展 | EC精选 | EC：树 | — |  |

### 4.8 图论 / 拓扑 / 并查集 / BFS / DFS（12 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 684 | [冗余连接](https://leetcode.cn/problems/redundant-connection/) | 中等 | 扩展 | 扩展 | — | — |  |
| 1319 | [连通网络的操作次数](https://leetcode.cn/problems/number-of-operations-to-make-network-connected/) | 中等 | 扩展 | 扩展 | — | — |  |
| 882 | [细分图中的可到达节点](https://leetcode.cn/problems/reachable-nodes-in-subdivided-graph/) | 困难 | 扩展 | EC精选 | EC：最短路 | — |  |
| 924 | [尽量减少恶意软件的传播](https://leetcode.cn/problems/minimize-malware-spread/) | 困难 | 扩展 | EC精选 | EC：图 DFS | — |  |
| 928 | [尽量减少恶意软件的传播 II](https://leetcode.cn/problems/minimize-malware-spread-ii/) | 困难 | 扩展 | EC精选 | EC：图 DFS | — |  |
| 1210 | [穿过迷宫的最少移动次数](https://leetcode.cn/problems/minimum-moves-to-reach-target-with-rotations/) | 困难 | 扩展 | EC精选 | EC：最短路 | — |  |
| 1254 | [统计封闭岛屿的数目](https://leetcode.cn/problems/number-of-closed-islands/) | 中等 | 扩展 | EC精选 | EC：网格图 | — |  |
| 1334 | [阈值距离内邻居最少的城市](https://leetcode.cn/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/) | 中等 | 扩展 | EC精选 | EC：最短路 | — |  |
| 1824 | [最少侧跳次数](https://leetcode.cn/problems/minimum-sideway-jumps/) | 中等 | 扩展 | EC精选 | EC：最短路 | — |  |
| 2127 | [参加会议的最多员工数](https://leetcode.cn/problems/maximum-employees-to-be-invited-to-a-meeting/) | 困难 | 扩展 | EC精选 | EC：基环树 | — |  |
| 2258 | [逃离火灾](https://leetcode.cn/problems/escape-the-spreading-fire/) | 困难 | 扩展 | EC精选 | EC：网格图 | — |  |
| 面试题 16.19 | [水域大小](https://leetcode.cn/problems/pond-sizes-lcci/) | 中等 | 扩展 | EC精选 | EC：网格图 | — |  |

### 4.9 回溯（1 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 216 | [组合总和 III](https://leetcode.cn/problems/combination-sum-iii/) | 中等 | 扩展 | 扩展 | — | — |  |

### 4.10 堆 / TopK / 优先队列（7 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 373 | [查找和最小的 K 对数字](https://leetcode.cn/problems/find-k-pairs-with-smallest-sums/) | 中等 | 扩展 | 扩展 + EC精选 | — | — |  |
| 378 | [有序矩阵中第 K 小的元素](https://leetcode.cn/problems/kth-smallest-element-in-a-sorted-matrix/) | 中等 | 扩展 | 扩展 | — | — |  |
| 973 | [最接近原点的 K 个点](https://leetcode.cn/problems/k-closest-points-to-origin/) | 中等 | 扩展 | 扩展 | — | — |  |
| 857 | [雇佣 K 名工人的最低成本](https://leetcode.cn/problems/minimum-cost-to-hire-k-workers/) | 困难 | 扩展 | EC精选 | EC：优先队列（堆） | — |  |
| 1439 | [有序矩阵中的第 k 个最小数组和](https://leetcode.cn/problems/find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows/) | 困难 | 扩展 | EC精选 | EC：优先队列（堆） | — |  |
| 2558 | [从数量最多的堆取走礼物](https://leetcode.cn/problems/take-gifts-from-the-richest-pile/) | 简单 | 扩展 | EC精选 | EC：优先队列（堆） | — |  |
| LCP 24 | [数字游戏](https://leetcode.cn/problems/5TxKeK/) | 困难 | 扩展 | EC精选 | EC：优先队列（堆） | — |  |

### 4.11 贪心（16 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 630 | [课程表 III](https://leetcode.cn/problems/course-schedule-iii/) | 困难 | 扩展 | EC精选 | EC：贪心 | — |  |
| 870 | [优势洗牌](https://leetcode.cn/problems/advantage-shuffle/) | 中等 | 扩展 | EC精选 | EC：贪心 | — |  |
| 1040 | [移动石子直到连续 II](https://leetcode.cn/problems/moving-stones-until-consecutive-ii/) | 中等 | 扩展 | EC精选 | EC：贪心 | — |  |
| 1144 | [递减元素使数组呈锯齿状](https://leetcode.cn/problems/decrease-elements-to-make-array-zigzag/) | 中等 | 扩展 | EC精选 | EC：贪心 | — |  |
| 1145 | [二叉树着色游戏](https://leetcode.cn/problems/binary-tree-coloring-game/) | 中等 | 扩展 | EC精选 | EC：贪心 | — |  |
| 1147 | [段式回文](https://leetcode.cn/problems/longest-chunked-palindrome-decomposition/) | 困难 | 扩展 | EC精选 | EC：贪心 | — |  |
| 1247 | [交换字符使得字符串相同](https://leetcode.cn/problems/minimum-swaps-to-make-strings-equal/) | 中等 | 扩展 | EC精选 | EC：贪心 | — |  |
| 1326 | [灌溉花园的最少水龙头数目](https://leetcode.cn/problems/minimum-number-of-taps-to-open-to-water-a-garden/) | 困难 | 扩展 | EC精选 | EC：贪心 | — |  |
| 1402 | [做菜顺序](https://leetcode.cn/problems/reducing-dishes/) | 困难 | 扩展 | EC精选 | EC：贪心 | — |  |
| 1616 | [分割两个字符串得到回文串](https://leetcode.cn/problems/split-two-strings-to-make-palindrome/) | 中等 | 扩展 | EC精选 | EC：贪心 | — |  |
| 1686 | [石子游戏 VI](https://leetcode.cn/problems/stone-game-vi/) | 中等 | 扩展 | EC精选 | EC：贪心 | — |  |
| 1703 | [得到连续 K 个 1 的最少相邻交换次数](https://leetcode.cn/problems/minimum-adjacent-swaps-for-k-consecutive-ones/) | 困难 | 扩展 | EC精选 | EC：贪心 | — |  |
| 1775 | [通过最少操作次数使数组的和相等](https://leetcode.cn/problems/equal-sum-arrays-with-minimum-number-of-operations/) | 中等 | 扩展 | EC精选 | EC：贪心 | — |  |
| 1798 | [你能构造出连续值的最大数目](https://leetcode.cn/problems/maximum-number-of-consecutive-values-you-can-make/) | 中等 | 扩展 | EC精选 | EC：贪心 | — |  |
| 1900 | [最佳运动员的比拼回合](https://leetcode.cn/problems/the-earliest-and-latest-rounds-where-players-compete/) | 困难 | 扩展 | EC精选 | EC：贪心 | — |  |
| 2136 | [全部开花的最早一天](https://leetcode.cn/problems/earliest-possible-day-of-full-bloom/) | 困难 | 扩展 | EC精选 | EC：贪心 | — |  |

### 4.12 动态规划（49 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 188 | [买卖股票的最佳时机 IV](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-iv/) | 困难 | 扩展 | 扩展 | — | — |  |
| 221 | [最大正方形](https://leetcode.cn/problems/maximal-square/) | 中等 | 扩展 | 扩展 | — | [dp/MaximalSquare.java](src/main/java/dp/MaximalSquare.java) |  |
| 337 | [打家劫舍 III](https://leetcode.cn/problems/house-robber-iii/) | 中等 | 扩展 | 扩展 | — | — |  |
| 474 | [一和零](https://leetcode.cn/problems/ones-and-zeroes/) | 中等 | 扩展 | 扩展 | — | — |  |
| 714 | [买卖股票的最佳时机含手续费](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/) | 中等 | 扩展 | 扩展 | — | [dp/MaxProfit.java](src/main/java/dp/MaxProfit.java) |  |
| 741 | [摘樱桃](https://leetcode.cn/problems/cherry-pickup/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 746 | [使用最小花费爬楼梯](https://leetcode.cn/problems/min-cost-climbing-stairs/) | 简单 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 790 | [多米诺和托米诺平铺](https://leetcode.cn/problems/domino-and-tromino-tiling/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 801 | [使序列递增的最小交换次数](https://leetcode.cn/problems/minimum-swaps-to-make-sequences-increasing/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 823 | [带因子的二叉树](https://leetcode.cn/problems/binary-trees-with-factors/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 834 | [树中距离之和](https://leetcode.cn/problems/sum-of-distances-in-tree/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 918 | [环形子数组的最大和](https://leetcode.cn/problems/maximum-sum-circular-subarray/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 931 | [下降路径最小和](https://leetcode.cn/problems/minimum-falling-path-sum/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 940 | [不同的子序列 II](https://leetcode.cn/problems/distinct-subsequences-ii/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1000 | [合并石头的最低成本](https://leetcode.cn/problems/minimum-cost-to-merge-stones/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1043 | [分隔数组以得到最大和](https://leetcode.cn/problems/partition-array-for-maximum-sum/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1079 | [活字印刷](https://leetcode.cn/problems/letter-tile-possibilities/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1092 | [最短公共超序列](https://leetcode.cn/problems/shortest-common-supersequence/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1105 | [填充书架](https://leetcode.cn/problems/filling-bookcase-shelves/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1125 | [最小的必要团队](https://leetcode.cn/problems/smallest-sufficient-team/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1140 | [石子游戏 II](https://leetcode.cn/problems/stone-game-ii/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1155 | [掷骰子等于目标和的方法数](https://leetcode.cn/problems/number-of-dice-rolls-with-target-sum/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1186 | [删除一次得到子数组最大和](https://leetcode.cn/problems/maximum-subarray-sum-with-one-deletion/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1187 | [使数组严格递增](https://leetcode.cn/problems/make-array-strictly-increasing/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1223 | [掷骰子模拟](https://leetcode.cn/problems/dice-roll-simulation/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1227 | [飞机座位分配概率](https://leetcode.cn/problems/airplane-seat-assignment-probability/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1235 | [规划兼职工作](https://leetcode.cn/problems/maximum-profit-in-job-scheduling/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1262 | [可被三整除的最大和](https://leetcode.cn/problems/greatest-sum-divisible-by-three/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1335 | [工作计划的最低难度](https://leetcode.cn/problems/minimum-difficulty-of-a-job-schedule/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1349 | [参加考试的最大学生数](https://leetcode.cn/problems/maximum-students-taking-exam/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1444 | [切披萨的方案数](https://leetcode.cn/problems/number-of-ways-of-cutting-a-pizza/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1463 | [摘樱桃 II](https://leetcode.cn/problems/cherry-pickup-ii/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1494 | [并行课程 II](https://leetcode.cn/problems/parallel-courses-ii/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1595 | [连通两组点的最小成本](https://leetcode.cn/problems/minimum-cost-to-connect-two-groups-of-points/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1617 | [统计子树中城市之间最大距离](https://leetcode.cn/problems/count-subtrees-with-max-distance-between-cities/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1690 | [石子游戏 VII](https://leetcode.cn/problems/stone-game-vii/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1691 | [堆叠长方体的最大高度](https://leetcode.cn/problems/maximum-height-by-stacking-cuboids/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1696 | [跳跃游戏 VI](https://leetcode.cn/problems/jump-game-vi/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1815 | [得到新鲜甜甜圈的最多组数](https://leetcode.cn/problems/maximum-number-of-groups-getting-fresh-donuts/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1883 | [准时抵达会议现场的最小跳过休息次数](https://leetcode.cn/problems/minimum-skips-to-arrive-at-meeting-on-time/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1976 | [到达目的地的方案数](https://leetcode.cn/problems/number-of-ways-to-arrive-at-destination/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 1997 | [访问完所有房间的第一天](https://leetcode.cn/problems/first-day-where-you-have-been-in-all-the-rooms/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 2008 | [出租车的最大盈利](https://leetcode.cn/problems/maximum-earnings-from-taxi/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 2304 | [网格中的最小路径代价](https://leetcode.cn/problems/minimum-path-cost-in-a-grid/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 2312 | [卖木头块](https://leetcode.cn/problems/selling-pieces-of-wood/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 2809 | [使数组和小于等于 x 的最少时间](https://leetcode.cn/problems/minimum-time-to-make-array-sum-at-most-x/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 2902 | [和带限制的子多重集合的数目](https://leetcode.cn/problems/count-of-sub-multisets-with-bounded-sum/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 3225 | [网格图操作后的最大分数](https://leetcode.cn/problems/maximum-score-from-grid-operations/) | 困难 | 扩展 | EC精选 | EC：动态规划 | — |  |
| 剑指 Offer 47 | [礼物的最大价值](https://leetcode.cn/problems/li-wu-de-zui-da-jie-zhi-lcof/) | 中等 | 扩展 | EC精选 | EC：动态规划 | — |  |

### 4.13 字符串（4 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 12 | [整数转罗马数字](https://leetcode.cn/problems/integer-to-roman/) | 中等 | 扩展 | 扩展 | — | — |  |
| 459 | [重复的子字符串](https://leetcode.cn/problems/repeated-substring-pattern/) | 简单 | 扩展 | 扩展 | — | — |  |
| 468 | [验证 IP 地址](https://leetcode.cn/problems/validate-ip-address/) | 中等 | 扩展 | 扩展 | — | — |  |
| 1653 | [使字符串平衡的最少删除次数](https://leetcode.cn/problems/minimum-deletions-to-make-string-balanced/) | 中等 | 扩展 | EC精选 | EC：前后缀分解 | — |  |

### 4.14 位运算 / 数学（19 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 137 | [只出现一次的数字 II](https://leetcode.cn/problems/single-number-ii/) | 中等 | 扩展 | 扩展 + EC精选 | — | — |  |
| 190 | [颠倒二进制位](https://leetcode.cn/problems/reverse-bits/) | 简单 | 扩展 | 扩展 | — | — |  |
| 231 | [2 的幂](https://leetcode.cn/problems/power-of-two/) | 简单 | 扩展 | 扩展 | — | — |  |
| 260 | [只出现一次的数字 III](https://leetcode.cn/problems/single-number-iii/) | 中等 | 扩展 | 扩展 + EC精选 | — | — |  |
| 421 | [数组中两个数的最大异或值](https://leetcode.cn/problems/maximum-xor-of-two-numbers-in-an-array/) | 中等 | 扩展 | EC精选 | EC：位运算 | — |  |
| 754 | [到达终点数字](https://leetcode.cn/problems/reach-a-number/) | 中等 | 扩展 | EC精选 | EC：数学 | — |  |
| 771 | [宝石与石头](https://leetcode.cn/problems/jewels-and-stones/) | 简单 | 扩展 | EC精选 | EC：位运算 | — |  |
| 1015 | [可被 K 整除的最小整数](https://leetcode.cn/problems/smallest-integer-divisible-by-k/) | 中等 | 扩展 | EC精选 | EC：数学 | — |  |
| 1016 | [子串能表示从 1 到 N 数字的二进制串](https://leetcode.cn/problems/binary-string-with-substrings-representing-1-to-n/) | 中等 | 扩展 | EC精选 | EC：数学 | — |  |
| 1330 | [翻转子数组得到最大的数组值](https://leetcode.cn/problems/reverse-subarray-to-maximize-array-value/) | 困难 | 扩展 | EC精选 | EC：数学 | — |  |
| 1457 | [二叉树中的伪回文路径](https://leetcode.cn/problems/pseudo-palindromic-paths-in-a-binary-tree/) | 中等 | 扩展 | EC精选 | EC：位运算 | — |  |
| 1735 | [生成乘积数组的方案数](https://leetcode.cn/problems/count-ways-to-make-array-with-product/) | 困难 | 扩展 | EC精选 | EC：数学 | — |  |
| 1739 | [放置盒子](https://leetcode.cn/problems/building-boxes/) | 困难 | 扩展 | EC精选 | EC：数学 | — |  |
| 1819 | [序列中不同最大公约数的数目](https://leetcode.cn/problems/number-of-different-subsequences-gcds/) | 困难 | 扩展 | EC精选 | EC：数学 | — |  |
| 1884 | [鸡蛋掉落-两枚鸡蛋](https://leetcode.cn/problems/egg-drop-with-2-eggs-and-n-floors/) | 中等 | 扩展 | EC精选 | EC：数学 | — |  |
| 1954 | [收集足够苹果的最小花园周长](https://leetcode.cn/problems/minimum-garden-perimeter-to-collect-enough-apples/) | 中等 | 扩展 | EC精选 | EC：数学 | — |  |
| 3102 | [最小化曼哈顿距离](https://leetcode.cn/problems/minimize-manhattan-distances/) | 困难 | 扩展 | EC精选 | EC：数学 | — |  |
| 3139 | [使数组中所有元素相等的最小开销](https://leetcode.cn/problems/minimum-cost-to-equalize-array/) | 困难 | 扩展 | EC精选 | EC：数学 | — |  |
| 3235 | [判断矩形的两个角落是否可达](https://leetcode.cn/problems/check-if-the-rectangle-corner-is-reachable/) | 困难 | 扩展 | EC精选 | EC：数学 | — |  |

### 4.15 设计题（6 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 355 | [设计推特](https://leetcode.cn/problems/design-twitter/) | 中等 | 扩展 | 扩展 | — | — |  |
| 380 | [O(1) 时间插入、删除和获取随机元素](https://leetcode.cn/problems/insert-delete-getrandom-o1/) | 中等 | 扩展 | 扩展 | — | — |  |
| 384 | [打乱数组](https://leetcode.cn/problems/shuffle-an-array/) | 中等 | 扩展 | 扩展 | — | — |  |
| 460 | [LFU 缓存](https://leetcode.cn/problems/lfu-cache/) | 困难 | 扩展 | 扩展 + EC精选 | — | — |  |
| 706 | [设计哈希映射](https://leetcode.cn/problems/design-hashmap/) | 简单 | 扩展 | 扩展 | — | — |  |
| 707 | [设计链表](https://leetcode.cn/problems/design-linked-list/) | 中等 | 扩展 | 扩展 | — | — |  |

### 4.16 技巧 / 排序（12 题）

| 题号 | 题目 | 难度 | 优先级 | 来源 | 要点 | 已有题解 | 状态 |
|---:|---|---|---|---|---|---|---|
| 179 | [最大数](https://leetcode.cn/problems/largest-number/) | 中等 | 扩展 | 扩展 | — | — |  |
| 912 | [排序数组](https://leetcode.cn/problems/sort-an-array/) | 中等 | 扩展 | 扩展 | — | — |  |
| 481 | [神奇字符串](https://leetcode.cn/problems/magical-string/) | 中等 | 扩展 | EC精选 | EC：脑筋急转弯 | — |  |
| 782 | [变为棋盘](https://leetcode.cn/problems/transform-to-chessboard/) | 困难 | 扩展 | EC精选 | EC：思维题 | — |  |
| 891 | [子序列宽度之和](https://leetcode.cn/problems/sum-of-subsequence-widths/) | 困难 | 扩展 | EC精选 | EC：贡献法 | — |  |
| 895 | [最大频率栈](https://leetcode.cn/problems/maximum-frequency-stack/) | 困难 | 扩展 | EC精选 | EC：脑筋急转弯 | — |  |
| 979 | [在二叉树中分配硬币](https://leetcode.cn/problems/distribute-coins-in-binary-tree/) | 中等 | 扩展 | EC精选 | EC：贡献法 | — |  |
| 1605 | [给定行和列的和求可行矩阵](https://leetcode.cn/problems/find-valid-matrix-given-row-and-column-sums/) | 中等 | 扩展 | EC精选 | EC：构造 | — |  |
| 1638 | [统计只差一个字符的子串数目](https://leetcode.cn/problems/count-substrings-that-differ-by-one-character/) | 中等 | 扩展 | EC精选 | EC：技巧性枚举 | — |  |
| 1657 | [确定两个字符串是否接近](https://leetcode.cn/problems/determine-if-two-strings-are-close/) | 中等 | 扩展 | EC精选 | EC：思维题 | — |  |
| 1803 | [统计异或值在范围内的数对有多少](https://leetcode.cn/problems/count-pairs-with-xor-in-a-range/) | 困难 | 扩展 | EC精选 | EC：思维题 | — |  |
| 2477 | [到达首都的最少油耗](https://leetcode.cn/problems/minimum-fuel-cost-to-report-to-the-capital/) | 中等 | 扩展 | EC精选 | EC：贡献法 | — |  |

## 五、冲刺必刷 Top 60（原 interview.md 推荐）

> EC 新增的 134 道题均为 `扩展` 优先级，不进入 Top 60。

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

> EC 新增的 134 道题均为 `扩展`，不占 4 周主线；时间充裕时再刷。

| 周 | 内容 | 目标 |
|---|---|---|
| 第 1 周 | 哈希 / 计数、双指针、滑动窗口、数组 / 前缀和、字符串 | 刷完这些专题的 P0，形成滑动窗口 / 双指针模板 |
| 第 2 周 | 二分查找、栈 / 单调栈、链表、二叉树、图论基础 | 链表 6 大操作、树 4 种遍历 + BFS/DFS/拓扑模板 |
| 第 3 周 | 回溯、堆、贪心、设计题、技巧 / 排序 | 每个模式 3-5 题，能口述复杂度和边界；手写 LRU/Trie |
| 第 4 周 | 动态规划 + 综合复盘 | DP 四步法（状态 / 转移 / 初始化 / 遍历顺序），每天 1 题限时模拟 |
| 之后 | 扩展选刷 + 模拟面试 | 每周 2 次 AI 模拟面试，45 分钟限时 |

