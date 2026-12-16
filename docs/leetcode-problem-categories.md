# LeetCode 题目分类总结

> 仓库：`LeetCode`（Java）　扫描时间：2026-12-16　扫描范围：`src/main/java`、`src/test/java`

## 一、总览

- 共 **152** 个 `.java` 文件，其中 **131** 个是题解（分布在 10 个包），其余为工具 / 测试 / 机试杂项。
- 现有目录按**数据结构**划分（数组、链表、字符串、树、数学），不是按算法划分。
- 题解里混有 **牛客 / 华为机试**（`other`、`other/two`，共 24 个），并非全部来自 LeetCode。
- 大致可归为 **100 个 LeetCode 题解文件**（去重后 96 道题）**+ 31 个非 LeetCode 练习文件**。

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

## 二、按目录的详细清单

### dp（10）

| 文件 | 题目 | 考点 / 备注 |
|---|---|---|
| [ClimbStairs.java](../src/main/java/dp/ClimbStairs.java) | LC 70 爬楼梯 | DP；与 MyMath/ClimbingStairs 重复 |
| [EatenApples.java](../src/main/java/dp/EatenApples.java) | LC 1705 吃苹果的最大数目 | 贪心 + 堆/优先队列 |
| [FindLongestChain.java](../src/main/java/dp/FindLongestChain.java) | LC 646 最长数对链 | 贪心 / DP |
| [LongestSubsequence.java](../src/main/java/dp/LongestSubsequence.java) | LC 1218 最长定差子序列 | DP + 哈希 |
| [MaximalSquare.java](../src/main/java/dp/MaximalSquare.java) | LC 221 最大正方形 | DP |
| [MaximumLength.java](../src/main/java/dp/MaximumLength.java) | LC 3201 有效子序列的最大长度 I | DP |
| [MaxProfit.java](../src/main/java/dp/MaxProfit.java) | LC 714 买卖股票的最佳时机含手续费 | DP |
| [MaxProfitIII.java](../src/main/java/dp/MaxProfitIII.java) | LC 123 买卖股票的最佳时机 III | DP |
| [MinValidStringsI.java](../src/main/java/dp/MinValidStringsI.java) | LC 3291 形成目标字符串需要的最少字符串数 I | DP + 字符串匹配 |
| [MinValidStringsII.java](../src/main/java/dp/MinValidStringsII.java) | LC 3292 形成目标字符串需要的最少字符串数 II | DP + 字符串匹配 |

### greedy（1）

| 文件 | 题目 | 考点 / 备注 |
|---|---|---|
| [MaximumSaleItems.java](../src/main/java/greedy/MaximumSaleItems.java) | LC 3947 购买最多物品数目 II | 贪心 + 排序 + 调和级数筛 |

### stack（2）

| 文件 | 题目 | 考点 / 备注 |
|---|---|---|
| [BracketMatching.java](../src/main/java/stack/BracketMatching.java) | LC 20 有效的括号 | 栈 / 括号匹配 |
| [GenerateBracket.java](../src/main/java/stack/GenerateBracket.java) | LC 22 括号生成 | 回溯 + 栈 |

### myArray（32）

| 文件 | 题目 | 考点 / 备注 |
|---|---|---|
| [CanJump.java](../src/main/java/myArray/CanJump.java) | LC 55 跳跃游戏 | 贪心 |
| [ClosestRoom.java](../src/main/java/myArray/ClosestRoom.java) | LC 1847 最近的房间 | 排序 + 二分（离线查询） |
| [CombinationSum.java](../src/main/java/myArray/CombinationSum.java) | LC 39 组合总和 | 回溯 |
| [Feibo.java](../src/main/java/myArray/Feibo.java) | 非 LC：斐波那契数列 | 递归 / DP 入门 |
| [FindPeakElement.java](../src/main/java/myArray/FindPeakElement.java) | LC 162 寻找峰值 | 二分查找 |
| [FourNumAdd.java](../src/main/java/myArray/FourNumAdd.java) | LC 454 四数相加 II | 哈希表 |
| [GroupAnagrams.java](../src/main/java/myArray/GroupAnagrams.java) | LC 49 字母异位词分组 | 哈希 / 排序 |
| [HowMuchWater.java](../src/main/java/myArray/HowMuchWater.java) | LC 42 接雨水 | 双指针 / 单调栈 |
| [HowMuchWater2.java](../src/main/java/myArray/HowMuchWater2.java) | LC 11 盛最多水的容器 | 双指针 |
| [LongestConsecutive.java](../src/main/java/myArray/LongestConsecutive.java) | LC 128 最长连续序列 | 哈希表 |
| [MaxSubArray.java](../src/main/java/myArray/MaxSubArray.java) | LC 53 最大子数组和 | DP / 前缀和 |
| [MedianOfTwoSortArray.java](../src/main/java/myArray/MedianOfTwoSortArray.java) | LC 4 寻找两个正序数组的中位数 | 二分查找 |
| [MergeArray.java](../src/main/java/myArray/MergeArray.java) | LC 88 合并两个有序数组 | 双指针 |
| [MergeRange.java](../src/main/java/myArray/MergeRange.java) | LC 56 合并区间 | 排序 + 贪心 |
| [MinAnagramLength.java](../src/main/java/myArray/MinAnagramLength.java) | LC 3138 同位字符串连接的最小长度 | 枚举 + 哈希 |
| [MinimumCost.java](../src/main/java/myArray/MinimumCost.java) | LC 3219 切蛋糕的最小总开销 II（LC 3218/3219） | 贪心 + 排序 |
| [MinSetSize.java](../src/main/java/myArray/MinSetSize.java) | LC 1338 缩减数组大小 | 哈希 + 排序 + 贪心 |
| [NextPermutation.java](../src/main/java/myArray/NextPermutation.java) | LC 31 下一个排列 | 模拟 / 构造 |
| [NumberOfPowerfulInt.java](../src/main/java/myArray/NumberOfPowerfulInt.java) | LC 2999 统计强大整数的数目 | 数位 DP / 组合计数 |
| [OccurrencesOfElement.java](../src/main/java/myArray/OccurrencesOfElement.java) | LC 3159 查询元素出现次数 | 哈希 / 模拟 |
| [Permute.java](../src/main/java/myArray/Permute.java) | LC 46 全排列 | 回溯 |
| [PlusOne.java](../src/main/java/myArray/PlusOne.java) | LC 66 加一 | 模拟 |
| [ProductOfNumbers.java](../src/main/java/myArray/ProductOfNumbers.java) | LC 1352 最后 K 个数字的乘积 | 前缀积（实现疑似有误） |
| [RevomeElement.java](../src/main/java/myArray/RevomeElement.java) | LC 27 移除元素 | 双指针 |
| [Search.java](../src/main/java/myArray/Search.java) | LC 33 搜索旋转排序数组 | 二分查找 |
| [SearchInsertPosition.java](../src/main/java/myArray/SearchInsertPosition.java) | LC 35 搜索插入位置 | 二分查找 |
| [SearchMatrix.java](../src/main/java/myArray/SearchMatrix.java) | LC 74 搜索二维矩阵 | 二分查找（searchMatrix 未实现） |
| [SearchRange.java](../src/main/java/myArray/SearchRange.java) | LC 34 在排序数组中查找元素的第一个和最后一个位置 | 二分查找 |
| [SingleNum.java](../src/main/java/myArray/SingleNum.java) | LC 136 只出现一次的数字 | 位运算 / 异或 |
| [StableMountains.java](../src/main/java/myArray/StableMountains.java) | LC 3285 找到稳定山的下标 | 模拟 |
| [SumOfThreeNum.java](../src/main/java/myArray/SumOfThreeNum.java) | LC 15 三数之和 | 排序 + 双指针 |
| [twoNum.java](../src/main/java/myArray/twoNum.java) | LC 1 两数之和 | 哈希表 |

### myList（12）

| 文件 | 题目 | 考点 / 备注 |
|---|---|---|
| [AddTwoNumber.java](../src/main/java/myList/AddTwoNumber.java) | LC 2 两数相加 | 链表 |
| [CycleList.java](../src/main/java/myList/CycleList.java) | LC 141 环形链表 | 快慢指针 |
| [DeleteDuplicate.java](../src/main/java/myList/DeleteDuplicate.java) | LC 83 删除排序链表中的重复元素 | 链表 |
| [DeleteLastKNode.java](../src/main/java/myList/DeleteLastKNode.java) | LC 19 删除链表的倒数第 N 个结点 | 双指针 |
| [DivisionList.java](../src/main/java/myList/DivisionList.java) | LC 86 分隔链表 | 链表 / 双指针 |
| [MergeKLists.java](../src/main/java/myList/MergeKLists.java) | LC 23 合并 K 个升序链表 | 分治 / 优先队列 |
| [MergeSortedList.java](../src/main/java/myList/MergeSortedList.java) | LC 21 合并两个有序链表 | 链表 / 递归 |
| [PalindromeList_05.java](../src/main/java/myList/PalindromeList_05.java) | LC 234 回文链表 | 链表 + 快慢指针 / 反转 |
| [PrintCommonNode.java](../src/main/java/myList/PrintCommonNode.java) | 非 LC：打印两个有序链表的公共部分 | 链表（程序员代码面试指南） |
| [RemoveMidNode.java](../src/main/java/myList/RemoveMidNode.java) | 非 LC：删除链表中间节点 / a/b 处节点 | 快慢指针 |
| [ReverseList.java](../src/main/java/myList/ReverseList.java) | LC 206 反转链表 | 链表 |
| [ReversePartList.java](../src/main/java/myList/ReversePartList.java) | LC 92 反转链表 II | 链表 |

### MyMath（14）

| 文件 | 题目 | 考点 / 备注 |
|---|---|---|
| [ClimbingStairs.java](../src/main/java/MyMath/ClimbingStairs.java) | LC 70 爬楼梯 | 递归 / DP；与 dp/ClimbStairs 重复 |
| [Count1.java](../src/main/java/MyMath/Count1.java) | LC 191 位 1 的个数 | 位运算 |
| [CountGoodNumbers.java](../src/main/java/MyMath/CountGoodNumbers.java) | LC 1922 统计好数字的数目 | 快速幂 / 数学 |
| [GetMax.java](../src/main/java/MyMath/GetMax.java) | 非 LC：不用比较运算符求两数最大值 | 位运算 |
| [GetRow.java](../src/main/java/MyMath/GetRow.java) | LC 119 杨辉三角 II | 数学 / 模拟 |
| [IsPalindrome.java](../src/main/java/MyMath/IsPalindrome.java) | LC 9 回文数 | 数学 / 字符串 |
| [MathOperation.java](../src/main/java/MyMath/MathOperation.java) | 非 LC：位运算实现加减乘除 | 位运算（剑指 Offer 65 思路） |
| [MaxProfit.java](../src/main/java/MyMath/MaxProfit.java) | LC 121 买卖股票的最佳时机 | 贪心 / 一次遍历 |
| [MySqrt.java](../src/main/java/MyMath/MySqrt.java) | LC 69 x 的平方根 | 二分 / 牛顿迭代 |
| [PerfectNumberCounter.java](../src/main/java/MyMath/PerfectNumberCounter.java) | 非 LC：完数计数 | 数学 / 枚举 |
| [ReverseInterge.java](../src/main/java/MyMath/ReverseInterge.java) | LC 7 整数反转 | 数学；与 myString/ReverseInt 重复 |
| [RomanNumber.java](../src/main/java/MyMath/RomanNumber.java) | LC 13 罗马数字转整数 | 哈希 / 模拟 |
| [SumOfTwoNum.java](../src/main/java/MyMath/SumOfTwoNum.java) | LC 371 两整数之和 | 位运算 |
| [YangHuiTriangle.java](../src/main/java/MyMath/YangHuiTriangle.java) | LC 118 杨辉三角 | 数学 / 模拟 |

### myString（25）

| 文件 | 题目 | 考点 / 备注 |
|---|---|---|
| [ABeforeB.java](../src/main/java/myString/ABeforeB.java) | LC 2124 检查是否所有 A 都出现在所有 B 之前 | 模拟 |
| [AddBinary.java](../src/main/java/myString/AddBinary.java) | LC 67 二进制求和 | 模拟 / 字符串 |
| [countAndSay.java](../src/main/java/myString/countAndSay.java) | LC 38 外观数列 | 模拟 / 字符串 |
| [FirstSingleChar.java](../src/main/java/myString/FirstSingleChar.java) | LC 387 字符串中的第一个唯一字符 | 哈希 / 数组计数 |
| [IndexOfSubString.java](../src/main/java/myString/IndexOfSubString.java) | LC 28 找出字符串中第一个匹配项的下标 | 字符串匹配（与 SubString 重复） |
| [IsSubstringPresent.java](../src/main/java/myString/IsSubstringPresent.java) | LC 3083 字符串及其反转中是否存在同一子字符串 | 字符串 / 哈希 |
| [LengthOfLastWord.java](../src/main/java/myString/LengthOfLastWord.java) | LC 58 最后一个单词的长度 | 字符串 |
| [LengthOfLongestSubstring.java](../src/main/java/myString/LengthOfLongestSubstring.java) | LC 3 无重复字符的最长子串 | 滑动窗口 / 哈希 |
| [LongestCommonPrefix.java](../src/main/java/myString/LongestCommonPrefix.java) | LC 14 最长公共前缀 | 纵向扫描 |
| [LongestCommonSubstring.java](../src/main/java/myString/LongestCommonSubstring.java) | LC 14 最长公共前缀（实际实现是公共前缀） | 与 LongestCommonPrefix 重复；文件名有误导 |
| [LongestPalindromeSubstring.java](../src/main/java/myString/LongestPalindromeSubstring.java) | LC 5 最长回文子串 | 中心扩展 / DP |
| [LongestValidParentheses.java](../src/main/java/myString/LongestValidParentheses.java) | LC 32 最长有效括号 | 栈 / DP |
| [PalindromeString.java](../src/main/java/myString/PalindromeString.java) | LC 125 验证回文串 | 双指针 |
| [PhoneNumCombination.java](../src/main/java/myString/PhoneNumCombination.java) | LC 17 电话号码的字母组合 | 回溯 |
| [RegexMatch.java](../src/main/java/myString/RegexMatch.java) | LC 10 正则表达式匹配 | DP |
| [ReplaceDigits.java](../src/main/java/myString/ReplaceDigits.java) | LC 1844 将所有数字用字符替换 | 模拟 / 字符串 |
| [RestoreIpAddresses.java](../src/main/java/myString/RestoreIpAddresses.java) | LC 93 复原 IP 地址 | 回溯（空实现，仅 main） |
| [ReverseInt.java](../src/main/java/myString/ReverseInt.java) | LC 7 整数反转 | 数学；与 MyMath/ReverseInterge 重复 |
| [ReverseString.java](../src/main/java/myString/ReverseString.java) | LC 344 反转字符串 | 双指针 |
| [SmallestStringWithSwaps.java](../src/main/java/myString/SmallestStringWithSwaps.java) | LC 1202 交换字符串中的元素 | 并查集 + 排序 |
| [String_04.java](../src/main/java/myString/String_04.java) | LC 242 有效的字母异位词 | 哈希 / 计数 |
| [StringToDouble.java](../src/main/java/myString/StringToDouble.java) | 非 LC：手写 String 转 double | 字符串解析 / 工具 |
| [StringToInt.java](../src/main/java/myString/StringToInt.java) | LC 8 字符串转换整数 (atoi) | 字符串 / 模拟 |
| [SubString.java](../src/main/java/myString/SubString.java) | LC 28 实现 strStr() | 字符串匹配（与 IndexOfSubString 重复） |
| [ZConvert.java](../src/main/java/myString/ZConvert.java) | LC 6 Z 字形变换 | 模拟 / 字符串 |

### MyTree（11）

| 文件 | 题目 | 考点 / 备注 |
|---|---|---|
| [ConvertSortedArraytoBinarySearchTree.java](../src/main/java/MyTree/ConvertSortedArraytoBinarySearchTree.java) | LC 108 将有序数组转换为二叉搜索树 | 递归 / BST |
| [DepthOfTree.java](../src/main/java/MyTree/DepthOfTree.java) | LC 104 二叉树的最大深度 | DFS / 递归 |
| [DiameterOfBinarytree.java](../src/main/java/MyTree/DiameterOfBinarytree.java) | LC 543 二叉树的直径 | DFS / 后序遍历 |
| [IsBlance.java](../src/main/java/MyTree/IsBlance.java) | LC 110 平衡二叉树 | DFS / 递归 |
| [IsSameTree.java](../src/main/java/MyTree/IsSameTree.java) | LC 100 相同的树 | DFS / 递归 |
| [IsSubPath.java](../src/main/java/MyTree/IsSubPath.java) | LC 1367 二叉树中的链表 | DFS / 双指针 |
| [LevelOrderTravers.java](../src/main/java/MyTree/LevelOrderTravers.java) | LC 107 二叉树的层序遍历 II | BFS / 队列 |
| [MinDepth.java](../src/main/java/MyTree/MinDepth.java) | LC 111 二叉树的最小深度 | DFS / BFS |
| [PathSum.java](../src/main/java/MyTree/PathSum.java) | LC 112 路径总和 | DFS |
| [SymmetricTree.java](../src/main/java/MyTree/SymmetricTree.java) | LC 101 对称二叉树 | DFS / BFS |
| [validationBinarySearchTree.java](../src/main/java/MyTree/validationBinarySearchTree.java) | LC 98 验证二叉搜索树 | 中序遍历 / 递归区间 |

### other（9）

| 文件 | 题目 | 考点 / 备注 |
|---|---|---|
| [Approximation.java](../src/main/java/other/Approximation.java) | 牛客/华为机试：近似值 | 模拟 / 数学 |
| [CoordinateMove.java](../src/main/java/other/CoordinateMove.java) | 牛客/华为机试：坐标移动 (HJ17) | 字符串 / 模拟 |
| [CountCharacter.java](../src/main/java/other/CountCharacter.java) | 牛客/华为机试：统计字符 | 字符串 / 计数 |
| [LastWordLength.java](../src/main/java/other/LastWordLength.java) | 牛客/华为机试：最后一个单词的长度 (HJ1) | 字符串 |
| [MergeTableRecord.java](../src/main/java/other/MergeTableRecord.java) | 牛客/华为机试：合并表记录 (HJ8) | 哈希 / TreeMap |
| [NumConversion.java](../src/main/java/other/NumConversion.java) | 牛客/华为机试：进制转换 (HJ5) | 进制 / 数学 |
| [PrimeNumber.java](../src/main/java/other/PrimeNumber.java) | 牛客/华为机试：质数因子 (HJ6) | 数学 / 枚举 |
| [RandomNum.java](../src/main/java/other/RandomNum.java) | 牛客/华为机试：明明的随机数 (HJ3) | 去重 + 排序 |
| [SplitPrintString.java](../src/main/java/other/SplitPrintString.java) | 牛客/华为机试：字符串分隔 (HJ4) | 字符串 / 模拟 |

### other/two（15）

| 文件 | 题目 | 考点 / 备注 |
|---|---|---|
| [CalculateTreeNode.java](../src/main/java/other/two/CalculateTreeNode.java) | 牛客/公司题：二叉树还原与计算 | 树 / 递归 |
| [CopyFile.java](../src/main/java/other/two/CopyFile.java) | 牛客/公司题：文件拷贝（按 512 块） | 背包 DP |
| [CrossRiver.java](../src/main/java/other/two/CrossRiver.java) | 牛客/公司题：狼羊过河 | DFS / 搜索 |
| [HorseJump.java](../src/main/java/other/two/HorseJump.java) | 牛客/公司题：马跳棋盘 | 搜索 / DP |
| [JumpGrid.java](../src/main/java/other/two/JumpGrid.java) | 牛客/公司题：跳格子最大得分 | DP + 单调队列 |
| [LetterCombination.java](../src/main/java/other/two/LetterCombination.java) | 牛客/公司题：字母组合（带禁用字符） | 回溯 / DFS |
| [LongestSubString.java](../src/main/java/other/two/LongestSubString.java) | 牛客/公司题：最多含两个指定字符的最长子串 | 滑动窗口 |
| [LongestWaveSignal.java](../src/main/java/other/two/LongestWaveSignal.java) | 牛客/公司题：最长波浪信号 | 字符串 / 模拟 |
| [MaximumSocialDistance.java](../src/main/java/other/two/MaximumSocialDistance.java) | 牛客/公司题：最大社交距离 | 模拟 / 贪心 |
| [RobotMoveArea.java](../src/main/java/other/two/RobotMoveArea.java) | 牛客/公司题：机器人移动区域 | DFS / 网格搜索 |
| [SimpleString.java](../src/main/java/other/two/SimpleString.java) | 牛客/公司题：字符串化简 | 并查集 / 字符串 |
| [SpreedTime.java](../src/main/java/other/two/SpreedTime.java) | 牛客/公司题：感染时间 | BFS / 网格搜索 |
| [StackLeftNumber.java](../src/main/java/other/two/StackLeftNumber.java) | 牛客/公司题：栈合并（相邻和） | 栈 |
| [StudentSquare.java](../src/main/java/other/two/StudentSquare.java) | 牛客/公司题：学生方阵 | DFS / 网格搜索 |
| [TreeQuery.java](../src/main/java/other/two/TreeQuery.java) | 牛客/公司题：树查询 | BFS / 哈希 |

## 三、按算法题型的横向归类

同一道题可能同时属于多个题型，这里按**主要考点**归类，方便按专题刷题。

| 题型 | 题目（文件） |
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

## 四、非题解文件

- `src/main/java/Main.java`：牛客风格输入模板（明明的随机数）。
- `src/main/java/test/`（8 个）：多线程打印（PrintNumbers / PrintOddEven / PrintZeroOddEven）、JDBC（MysqlDataSourceTest）、JSON（JSONTest）、测试数据提供（CommonFunctionProvider）等。
- `src/main/java/utils/`（5 个）：`ListNode`、`DoubleNode`、`TreeNode`、`ArrayUtils`（字符串转数组）、`EncryptUtil`（基本被注释掉）。
- `src/test/java/MyTest/`（7 个）：数组 / 链表 / 字符串 / 树 / 数学的手工测试入口。

## 五、观察与建议

1. **重复题**：LC 70 在 `dp/ClimbStairs` 与 `MyMath/ClimbingStairs` 各有一份；LC 7 在 `myString/ReverseInt` 与 `MyMath/ReverseInterge` 各有一份；LC 28 在 `IndexOfSubString` 与 `SubString` 各有一份；LC 14 在 `LongestCommonPrefix` 与 `LongestCommonSubstring`（实现其实是公共前缀）重复。
2. **命名与分类不统一**：`myArray` 里混有回溯（CombinationSum、Permute）、DP（MaxSubArray、NumberOfPowerfulInt）、位运算（SingleNum）；`myString` 里混有回溯（PhoneNumCombination）、并查集（SmallestStringWithSwaps）、DP（RegexMatch、LongestValidParentheses）。
3. **未完成 / 疑似有误**：`SearchMatrix.searchMatrix` 为空实现；`RestoreIpAddresses` 只有 main；`ProductOfNumbers.getProduct` 返回的是前 k 个数的乘积前缀，和“最后 k 个数的乘积”不符。
4. **建议**：如果想让仓库更好检索，可以增加 `README.md` 索引，或按算法专题（dp / greedy / binary-search / backtracking / tree / linked-list …）再建一层目录，并统一文件命名（如 `LC019_RemoveNthNodeFromEnd`）。

---

*由仓库内容自动扫描 + 人工整理生成。*
