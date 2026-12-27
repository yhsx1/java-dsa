# LeetCode Hot 100 完整训练与复习记录

# LeetCode Hot 100 完整训练与复习记录

官方入口：https://leetcode.cn/studyplan/top-100-liked/ 。题名、编号、难度与分类参照公开题单 https://pcs2.roj.ac.cn/problem-sets/leetcode-hot-100 ，若官方调整以官方为准。

目标：60天内争取100道实际AC，80道为弹性保底。当前新计划已确认AC 4/100（未核实历史平台记录，不表示历史从未刷题）。

状态：TODO（未练习）、ATTEMPTED（尝试未通过）、待提交、AC（真实平台通过）；独立程度：独立/提示/参考；复习：待定/需要/已复现/无需。状态与复习分开；同题不重复计数。

复杂度记录实际提交解法及已验收优化解法，源码留在Java文件。若优化解法的平台结果尚未独立核实，则在复习记录中明确说明。

下列按题单分类展示，不强制按表顺序练习。跨专题题在前置知识满足后安排。AC即题目完成标记，不另建重复清单；不设每周强制题量。

## 分轮训练机制

| 轮次 | 训练目标 | 完成要求 |
|---|---|---|
| 第一轮 | 知识覆盖 | 掌握核心算法思想，完成一种正确且复杂度合理的解法，获得真实平台AC |
| 第二轮 | 巩固优化 | 重点复现错题、提示完成题、参考完成题及典型题，按需实现更优解法 |
| 第三轮 | 求职强化 | 强化薄弱题型、经典算法及求职高价值题目 |

第一轮不强制实现多种解法或全部最优解。若当前解法存在严重效率问题、违反题目强制约束或未掌握目标核心算法思想，则进行必要优化。

第二轮及第三轮不强制重新完成全部100道题。复习及进阶任务不影响已获得的AC状态，不重复统计同一道题。

## 题型进度

| 分类 | 题数 | 已确认AC |
|---|---:|---:|
| 哈希 | 3 | 0 |
| 双指针 | 4 | 0 |
| 滑动窗口 | 2 | 0 |
| 子串 | 3 | 0 |
| 普通数组 | 5 | 1 |
| 矩阵 | 4 | 3 |
| 链表 | 14 | 0 |
| 二叉树 | 15 | 0 |
| 图论 | 4 | 0 |
| 回溯 | 8 | 0 |
| 二分查找 | 6 | 0 |
| 栈 | 5 | 0 |
| 堆 | 3 | 0 |
| 贪心算法 | 4 | 0 |
| 动态规划 | 10 | 0 |
| 多维动态规划 | 5 | 0 |
| 技巧 | 5 | 0 |
| 合计 | 100 | 4 |

## 独立程度统计

| 类型 | 已确认AC |
|---|---:|
| 独立完成 | 0 |
| 提示完成 | 4 |
| 参考完成 | 0 |
| 合计 | 4 |

当前四道题均为 L1 方向提示后独立编写核心算法，未参考完整答案。

## 哈希（A04）

| 题号 | 题目 | 难度 | 提交状态 | 独立程度 | 时间/空间复杂度 | 复习 |
|---:|---|---|---|---|---|---|
| 1 | [两数之和](https://leetcode.cn/problems/two-sum/) | 简单 | TODO | — | — | 待定 |
| 49 | [字母异位词分组](https://leetcode.cn/problems/group-anagrams/) | 中等 | TODO | — | — | 待定 |
| 128 | [最长连续序列](https://leetcode.cn/problems/longest-consecutive-sequence/) | 中等 | TODO | — | — | 待定 |

## 双指针（A05）

| 题号 | 题目 | 难度 | 提交状态 | 独立程度 | 时间/空间复杂度 | 复习 |
|---:|---|---|---|---|---|---|
| 283 | [移动零](https://leetcode.cn/problems/move-zeroes/) | 简单 | TODO | — | — | 待定 |
| 11 | [盛最多水的容器](https://leetcode.cn/problems/container-with-most-water/) | 中等 | TODO | — | — | 待定 |
| 15 | [三数之和](https://leetcode.cn/problems/3sum/) | 中等 | TODO | — | — | 待定 |
| 42 | [接雨水](https://leetcode.cn/problems/trapping-rain-water/) | 困难 | TODO | — | — | 待定 |

## 滑动窗口（A06）

| 题号 | 题目 | 难度 | 提交状态 | 独立程度 | 时间/空间复杂度 | 复习 |
|---:|---|---|---|---|---|---|
| 3 | [无重复字符的最长子串](https://leetcode.cn/problems/longest-substring-without-repeating-characters/) | 中等 | TODO | — | — | 待定 |
| 438 | [找到字符串中所有字母异位词](https://leetcode.cn/problems/find-all-anagrams-in-a-string/) | 中等 | TODO | — | — | 待定 |

## 子串（A06）

| 题号 | 题目 | 难度 | 提交状态 | 独立程度 | 时间/空间复杂度 | 复习 |
|---:|---|---|---|---|---|---|
| 560 | [和为K的子数组](https://leetcode.cn/problems/subarray-sum-equals-k/) | 中等 | TODO | — | — | 待定 |
| 239 | [滑动窗口最大值](https://leetcode.cn/problems/sliding-window-maximum/) | 困难 | TODO | — | — | 待定 |
| 76 | [最小覆盖子串](https://leetcode.cn/problems/minimum-window-substring/) | 困难 | TODO | — | — | 待定 |

## 普通数组（A02）

| 题号 | 题目 | 难度 | 提交状态 | 独立程度 | 时间/空间复杂度 | 复习 |
|---:|---|---|---|---|---|---|
| 53 | [最大子数组和](https://leetcode.cn/problems/maximum-subarray/) | 中等 | TODO | — | — | 待定 |
| 56 | [合并区间](https://leetcode.cn/problems/merge-intervals/) | 中等 | TODO | — | — | 待定 |
| 189 | [轮转数组](https://leetcode.cn/problems/rotate-array/) | 中等 | AC | 提示（L1） | O(n)/O(n) | 需要 |
| 238 | [除了自身以外数组的乘积](https://leetcode.cn/problems/product-of-array-except-self/) | 中等 | TODO | — | — | 待定 |
| 41 | [缺失的第一个正数](https://leetcode.cn/problems/first-missing-positive/) | 困难 | TODO | — | — | 待定 |

## 矩阵（A02）

| 题号 | 题目 | 难度 | 提交状态 | 独立程度 | 时间/空间复杂度 | 复习 |
|---:|---|---|---|---|---|---|
| 73 | [矩阵置零](https://leetcode.cn/problems/set-matrix-zeroes/) | 中等 | AC | 提示（L1） | O(mn)/O(m+n) | 需要 |
| 54 | [螺旋矩阵](https://leetcode.cn/problems/spiral-matrix/) | 中等 | AC | 提示（L1） | O(mn)/O(1)，按常规口径不计输出 | 需要 |
| 48 | [旋转图像](https://leetcode.cn/problems/rotate-image/) | 中等 | AC | 提示（L1） | O(n²)/O(1)，最终验收解法 | 需要 |
| 240 | [搜索二维矩阵 II](https://leetcode.cn/problems/search-a-2d-matrix-ii/) | 中等 | TODO | — | — | 待定 |

## 链表（A07）

| 题号 | 题目 | 难度 | 提交状态 | 独立程度 | 时间/空间复杂度 | 复习 |
|---:|---|---|---|---|---|---|
| 160 | [相交链表](https://leetcode.cn/problems/intersection-of-two-linked-lists/) | 简单 | TODO | — | — | 待定 |
| 206 | [反转链表](https://leetcode.cn/problems/reverse-linked-list/) | 简单 | TODO | — | — | 待定 |
| 234 | [回文链表](https://leetcode.cn/problems/palindrome-linked-list/) | 简单 | TODO | — | — | 待定 |
| 141 | [环形链表](https://leetcode.cn/problems/linked-list-cycle/) | 简单 | TODO | — | — | 待定 |
| 142 | [环形链表 II](https://leetcode.cn/problems/linked-list-cycle-ii/) | 中等 | TODO | — | — | 待定 |
| 21 | [合并两个有序链表](https://leetcode.cn/problems/merge-two-sorted-lists/) | 简单 | TODO | — | — | 待定 |
| 2 | [两数相加](https://leetcode.cn/problems/add-two-numbers/) | 中等 | TODO | — | — | 待定 |
| 19 | [删除链表的倒数第N个结点](https://leetcode.cn/problems/remove-nth-node-from-end-of-list/) | 中等 | TODO | — | — | 待定 |
| 24 | [两两交换链表中的节点](https://leetcode.cn/problems/swap-nodes-in-pairs/) | 中等 | TODO | — | — | 待定 |
| 25 | [K个一组翻转链表](https://leetcode.cn/problems/reverse-nodes-in-k-group/) | 困难 | TODO | — | — | 待定 |
| 138 | [随机链表的复制](https://leetcode.cn/problems/copy-list-with-random-pointer/) | 中等 | TODO | — | — | 待定 |
| 148 | [排序链表](https://leetcode.cn/problems/sort-list/) | 中等 | TODO | — | — | 待定 |
| 23 | [合并K个升序链表](https://leetcode.cn/problems/merge-k-sorted-lists/) | 困难 | TODO | — | — | 待定 |
| 146 | [LRU缓存](https://leetcode.cn/problems/lru-cache/) | 中等 | TODO | — | — | 待定 |

## 二叉树（A11）

| 题号 | 题目 | 难度 | 提交状态 | 独立程度 | 时间/空间复杂度 | 复习 |
|---:|---|---|---|---|---|---|
| 94 | [二叉树的中序遍历](https://leetcode.cn/problems/binary-tree-inorder-traversal/) | 简单 | TODO | — | — | 待定 |
| 104 | [二叉树的最大深度](https://leetcode.cn/problems/maximum-depth-of-binary-tree/) | 简单 | TODO | — | — | 待定 |
| 226 | [翻转二叉树](https://leetcode.cn/problems/invert-binary-tree/) | 简单 | TODO | — | — | 待定 |
| 101 | [对称二叉树](https://leetcode.cn/problems/symmetric-tree/) | 简单 | TODO | — | — | 待定 |
| 543 | [二叉树的直径](https://leetcode.cn/problems/diameter-of-binary-tree/) | 简单 | TODO | — | — | 待定 |
| 102 | [二叉树的层序遍历](https://leetcode.cn/problems/binary-tree-level-order-traversal/) | 中等 | TODO | — | — | 待定 |
| 108 | [将有序数组转换为二叉搜索树](https://leetcode.cn/problems/convert-sorted-array-to-binary-search-tree/) | 简单 | TODO | — | — | 待定 |
| 98 | [验证二叉搜索树](https://leetcode.cn/problems/validate-binary-search-tree/) | 中等 | TODO | — | — | 待定 |
| 230 | [二叉搜索树中第K小的元素](https://leetcode.cn/problems/kth-smallest-element-in-a-bst/) | 中等 | TODO | — | — | 待定 |
| 199 | [二叉树的右视图](https://leetcode.cn/problems/binary-tree-right-side-view/) | 中等 | TODO | — | — | 待定 |
| 114 | [二叉树展开为链表](https://leetcode.cn/problems/flatten-binary-tree-to-linked-list/) | 中等 | TODO | — | — | 待定 |
| 105 | [从前序与中序遍历序列构造二叉树](https://leetcode.cn/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) | 中等 | TODO | — | — | 待定 |
| 437 | [路径总和 III](https://leetcode.cn/problems/path-sum-iii/) | 中等 | TODO | — | — | 待定 |
| 236 | [二叉树的最近公共祖先](https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree/) | 中等 | TODO | — | — | 待定 |
| 124 | [二叉树中的最大路径和](https://leetcode.cn/problems/binary-tree-maximum-path-sum/) | 困难 | TODO | — | — | 待定 |

## 图论（A16/A17）

| 题号 | 题目 | 难度 | 提交状态 | 独立程度 | 时间/空间复杂度 | 复习 |
|---:|---|---|---|---|---|---|
| 200 | [岛屿数量](https://leetcode.cn/problems/number-of-islands/) | 中等 | TODO | — | — | 待定 |
| 994 | [腐烂的橘子](https://leetcode.cn/problems/rotting-oranges/) | 中等 | TODO | — | — | 待定 |
| 207 | [课程表](https://leetcode.cn/problems/course-schedule/) | 中等 | TODO | — | — | 待定 |
| 208 | [实现Trie（前缀树）](https://leetcode.cn/problems/implement-trie-prefix-tree/) | 中等 | TODO | — | — | 待定 |

## 回溯（A13）

| 题号 | 题目 | 难度 | 提交状态 | 独立程度 | 时间/空间复杂度 | 复习 |
|---:|---|---|---|---|---|---|
| 46 | [全排列](https://leetcode.cn/problems/permutations/) | 中等 | TODO | — | — | 待定 |
| 78 | [子集](https://leetcode.cn/problems/subsets/) | 中等 | TODO | — | — | 待定 |
| 17 | [电话号码的字母组合](https://leetcode.cn/problems/letter-combinations-of-a-phone-number/) | 中等 | TODO | — | — | 待定 |
| 39 | [组合总和](https://leetcode.cn/problems/combination-sum/) | 中等 | TODO | — | — | 待定 |
| 22 | [括号生成](https://leetcode.cn/problems/generate-parentheses/) | 中等 | TODO | — | — | 待定 |
| 79 | [单词搜索](https://leetcode.cn/problems/word-search/) | 中等 | TODO | — | — | 待定 |
| 131 | [分割回文串](https://leetcode.cn/problems/palindrome-partitioning/) | 中等 | TODO | — | — | 待定 |
| 51 | [N皇后](https://leetcode.cn/problems/n-queens/) | 困难 | TODO | — | — | 待定 |

## 二分查找（A10）

| 题号 | 题目 | 难度 | 提交状态 | 独立程度 | 时间/空间复杂度 | 复习 |
|---:|---|---|---|---|---|---|
| 35 | [搜索插入位置](https://leetcode.cn/problems/search-insert-position/) | 简单 | TODO | — | — | 待定 |
| 74 | [搜索二维矩阵](https://leetcode.cn/problems/search-a-2d-matrix/) | 中等 | TODO | — | — | 待定 |
| 34 | [在排序数组中查找元素的第一个和最后一个位置](https://leetcode.cn/problems/find-first-and-last-position-of-element-in-sorted-array/) | 中等 | TODO | — | — | 待定 |
| 33 | [搜索旋转排序数组](https://leetcode.cn/problems/search-in-rotated-sorted-array/) | 中等 | TODO | — | — | 待定 |
| 153 | [寻找旋转排序数组中的最小值](https://leetcode.cn/problems/find-minimum-in-rotated-sorted-array/) | 中等 | TODO | — | — | 待定 |
| 4 | [寻找两个正序数组的中位数](https://leetcode.cn/problems/median-of-two-sorted-arrays/) | 困难 | TODO | — | — | 待定 |

## 栈（A08）

| 题号 | 题目 | 难度 | 提交状态 | 独立程度 | 时间/空间复杂度 | 复习 |
|---:|---|---|---|---|---|---|
| 20 | [有效的括号](https://leetcode.cn/problems/valid-parentheses/) | 简单 | TODO | — | — | 待定 |
| 155 | [最小栈](https://leetcode.cn/problems/min-stack/) | 中等 | TODO | — | — | 待定 |
| 394 | [字符串解码](https://leetcode.cn/problems/decode-string/) | 中等 | TODO | — | — | 待定 |
| 739 | [每日温度](https://leetcode.cn/problems/daily-temperatures/) | 中等 | TODO | — | — | 待定 |
| 84 | [柱状图中最大的矩形](https://leetcode.cn/problems/largest-rectangle-in-histogram/) | 困难 | TODO | — | — | 待定 |

## 堆（A12）

| 题号 | 题目 | 难度 | 提交状态 | 独立程度 | 时间/空间复杂度 | 复习 |
|---:|---|---|---|---|---|---|
| 215 | [数组中的第K个最大元素](https://leetcode.cn/problems/kth-largest-element-in-an-array/) | 中等 | TODO | — | — | 待定 |
| 347 | [前K个高频元素](https://leetcode.cn/problems/top-k-frequent-elements/) | 中等 | TODO | — | — | 待定 |
| 295 | [数据流的中位数](https://leetcode.cn/problems/find-median-from-data-stream/) | 困难 | TODO | — | — | 待定 |

## 贪心算法（A14）

| 题号 | 题目 | 难度 | 提交状态 | 独立程度 | 时间/空间复杂度 | 复习 |
|---:|---|---|---|---|---|---|
| 121 | [买卖股票的最佳时机](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock/) | 简单 | TODO | — | — | 待定 |
| 55 | [跳跃游戏](https://leetcode.cn/problems/jump-game/) | 中等 | TODO | — | — | 待定 |
| 45 | [跳跃游戏 II](https://leetcode.cn/problems/jump-game-ii/) | 中等 | TODO | — | — | 待定 |
| 763 | [划分字母区间](https://leetcode.cn/problems/partition-labels/) | 中等 | TODO | — | — | 待定 |

## 动态规划（A15）

| 题号 | 题目 | 难度 | 提交状态 | 独立程度 | 时间/空间复杂度 | 复习 |
|---:|---|---|---|---|---|---|
| 70 | [爬楼梯](https://leetcode.cn/problems/climbing-stairs/) | 简单 | TODO | — | — | 待定 |
| 118 | [杨辉三角](https://leetcode.cn/problems/pascals-triangle/) | 简单 | TODO | — | — | 待定 |
| 198 | [打家劫舍](https://leetcode.cn/problems/house-robber/) | 中等 | TODO | — | — | 待定 |
| 279 | [完全平方数](https://leetcode.cn/problems/perfect-squares/) | 中等 | TODO | — | — | 待定 |
| 322 | [零钱兑换](https://leetcode.cn/problems/coin-change/) | 中等 | TODO | — | — | 待定 |
| 139 | [单词拆分](https://leetcode.cn/problems/word-break/) | 中等 | TODO | — | — | 待定 |
| 300 | [最长递增子序列](https://leetcode.cn/problems/longest-increasing-subsequence/) | 中等 | TODO | — | — | 待定 |
| 152 | [乘积最大子数组](https://leetcode.cn/problems/maximum-product-subarray/) | 中等 | TODO | — | — | 待定 |
| 416 | [分割等和子集](https://leetcode.cn/problems/partition-equal-subset-sum/) | 中等 | TODO | — | — | 待定 |
| 32 | [最长有效括号](https://leetcode.cn/problems/longest-valid-parentheses/) | 困难 | TODO | — | — | 待定 |

## 多维动态规划（A15）

| 题号 | 题目 | 难度 | 提交状态 | 独立程度 | 时间/空间复杂度 | 复习 |
|---:|---|---|---|---|---|---|
| 62 | [不同路径](https://leetcode.cn/problems/unique-paths/) | 中等 | TODO | — | — | 待定 |
| 64 | [最小路径和](https://leetcode.cn/problems/minimum-path-sum/) | 中等 | TODO | — | — | 待定 |
| 5 | [最长回文子串](https://leetcode.cn/problems/longest-palindromic-substring/) | 中等 | TODO | — | — | 待定 |
| 1143 | [最长公共子序列](https://leetcode.cn/problems/longest-common-subsequence/) | 中等 | TODO | — | — | 待定 |
| 72 | [编辑距离](https://leetcode.cn/problems/edit-distance/) | 中等 | TODO | — | — | 待定 |

## 技巧（A18）

| 题号 | 题目 | 难度 | 提交状态 | 独立程度 | 时间/空间复杂度 | 复习 |
|---:|---|---|---|---|---|---|
| 136 | [只出现一次的数字](https://leetcode.cn/problems/single-number/) | 简单 | TODO | — | — | 待定 |
| 169 | [多数元素](https://leetcode.cn/problems/majority-element/) | 简单 | TODO | — | — | 待定 |
| 75 | [颜色分类](https://leetcode.cn/problems/sort-colors/) | 中等 | TODO | — | — | 待定 |
| 31 | [下一个排列](https://leetcode.cn/problems/next-permutation/) | 中等 | TODO | — | — | 待定 |
| 287 | [寻找重复数](https://leetcode.cn/problems/find-the-duplicate-number/) | 中等 | TODO | — | — | 待定 |

## 典型题与错题

仅在有复习价值时追加：题号、实际解法、错误原因、复杂度、复现要求及结果。

### 189. 轮转数组

- [x] 首轮算法实现与正式验收。
- [x] 平台 AC，695/695。
- [ ] 二刷独立复现及数组反转法优化。

首次采用逐次模拟法，时间复杂度 O(nk)，辅助空间 O(1)，本地测试通过但平台 TLE。

接受 L1 方向提示后独立实现辅助数组法，利用有效轮转次数及目标下标映射，将时间复杂度优化至 O(n)，辅助空间 O(n)，正式验收 CR6/6、TC10/10 全部通过。

核心知识：循环下标、取模运算、元素覆盖保护及时间空间权衡。

源码：[L0189_RotateArray.java](../src/com/learning/leetcode/array/L0189_RotateArray.java)

二刷重点：独立实现 O(n) 时间、O(1) 辅助空间的数组反转法。三刷按需学习环状替换法。

复习状态：需要。

### 73. 矩阵置零

- [x] 首轮算法实现与正式验收。
- [x] 平台 AC，215/215。
- [ ] 二刷常数辅助空间优化。

采用行列布尔标记数组，将原始状态判断与矩阵修改分离。时间复杂度 O(mn)，辅助空间 O(m+n)。

L1 方向提示后独立实现，未参考完整答案。正式验收 CR6/6、TC10/10 全部通过。

核心知识：行列定位、状态标记、原始状态保护及避免连锁修改。

源码：[L0073_SetMatrixZeroes.java](../src/com/learning/leetcode/matrix/L0073_SetMatrixZeroes.java)

二刷重点：利用矩阵第一行和第一列保存标记，实现 O(1) 辅助空间，并注意首行首列状态保护。

原有行列标记法满足首轮要求，不因未实现进阶解法而取消 AC。

复习状态：需要。

### 54. 螺旋矩阵

- [x] 首轮算法实现与正式验收。
- [x] 平台 AC，27/27。
- [ ] 二刷独立复现四边界收缩法。

使用四个边界变量维护尚未访问的区域，依次进行顺时针遍历并收缩边界。

时间复杂度 O(mn)，辅助空间按常规口径不计输出为 O(1)，返回集合需要 O(mn) 输出空间。

L1 方向提示后独立实现，未参考完整答案。正式验收 CR6/6、TC8/8 全部通过。

核心知识：边界维护、分层遍历、单行单列处理及避免重复访问。

源码：[L0054_SpiralMatrix.java](../src/com/learning/leetcode/matrix/L0054_SpiralMatrix.java)

二刷重点：不依赖提示独立复现边界更新及条件判断，不强制学习其他解法。

复习状态：需要。

### 48. 旋转图像

- [x] 首轮算法实现与正式验收。
- [x] 平台 AC，21/21。
- [x] 原地旋转针对性复验通过。
- [ ] 二刷独立复现转置与左右反转法。

首次采用辅助矩阵法，时间复杂度 O(n²)，辅助空间 O(n²)，旋转结果正确并获得平台 AC，但不满足题目禁止辅助矩阵的强制约束。

接受 L1 方向提示后，独立实现主对角线转置与每行左右反转相结合的原地算法。

最终验收解法时间复杂度 O(n²)，辅助空间 O(1)。针对性复验 CR6/6、TC6/6 全部通过。

首次平台 AC 已通过截图确认。最终原地算法的平台通过结果由学习者报告，尚未提供该次提交的独立截图。最终原地算法已通过源码审查及实际本地测试。

核心知识：二维下标映射、元素覆盖保护、主对角线转置、原地交换及题目强制约束。

源码：[L0048_RotateImage.java](../src/com/learning/leetcode/matrix/L0048_RotateImage.java)

二刷重点：独立复现转置与反转法。三刷按需学习分层循环交换法。

复习状态：需要。

## 统计规则

独立AC、提示AC、参考AC分别统计；参考后必须安排必要独立复现。

静态代码审查、本地运行测试和平台正式AC分别确认，不相互替代。

同一道题的首次提交、针对性复验、后续优化及多次平台AC不重复计数。

普通算法题采用精简代码审查及复杂度分析。正确、复杂度合理且满足强制约束的解法获得真实平台AC后即可结束首轮训练。

复习及进阶任务独立维护，不影响已经取得的AC状态。

不记录计划工时、实际工时及单题解题耗时，不以平台执行用时或击败比例作为首轮验收标准。

当前已确认AC：4/100。
