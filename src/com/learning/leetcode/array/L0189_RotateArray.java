package com.learning.leetcode.array;

import java.util.Arrays;

public class L0189_RotateArray {
    public void rotate(int[] nums, int k) {
        // 消除无效轮转
        k %= nums.length;

        if (k != 0) {
            // 构造辅助数组
            int[] auxiliary = new int[nums.length];

            for (int i = 0; i < nums.length; i++) {
                auxiliary[i] = nums[i];
            }

            // 元素互换
            for (int i = 0; i < nums.length; i++) {
                // 计算目标位置
                int target = (i + k) % nums.length;

                // 将元素插入到目标位置
                nums[target] = auxiliary[i];
            }
        }
    }

    private static boolean test(String testId, int[] nums, int k, int[] expected) {
        L0189_RotateArray solution = new L0189_RotateArray();

        try {
            solution.rotate(nums, k);

            boolean passed = Arrays.equals(nums, expected);

            System.out.printf(
                    "%s: %s, actual=%s, expected=%s%n",
                    testId,
                    passed ? "PASS" : "FAIL",
                    Arrays.toString(nums),
                    Arrays.toString(expected)
            );

            return passed;

        } catch (Exception e) {
            System.out.printf(
                    "%s: FAIL, exception=%s%n",
                    testId,
                    e.getClass().getSimpleName()
            );

            return false;
        }
    }

    public static void main(String[] args) {
        int passed = 0;

        // TC01：官方示例一
        if (test("TC01",
                new int[]{1, 2, 3, 4, 5, 6, 7},
                3,
                new int[]{5, 6, 7, 1, 2, 3, 4})) {
            passed++;
        }

        // TC02：官方示例二
        if (test("TC02",
                new int[]{-1, -100, 3, 99},
                2,
                new int[]{3, 99, -1, -100})) {
            passed++;
        }

        // TC03：不移动
        if (test("TC03",
                new int[]{1, 2, 3, 4},
                0,
                new int[]{1, 2, 3, 4})) {
            passed++;
        }

        // TC04：恰好移动一圈
        if (test("TC04",
                new int[]{1, 2, 3, 4},
                4,
                new int[]{1, 2, 3, 4})) {
            passed++;
        }

        // TC05：移动次数大于数组长度
        if (test("TC05",
                new int[]{1, 2, 3, 4, 5},
                7,
                new int[]{4, 5, 1, 2, 3})) {
            passed++;
        }

        // TC06：只有一个元素
        if (test("TC06",
                new int[]{7},
                100,
                new int[]{7})) {
            passed++;
        }

        // TC07：包含重复元素
        if (test("TC07",
                new int[]{1, 2, 1, 2},
                1,
                new int[]{2, 1, 2, 1})) {
            passed++;
        }

        // TC08：整数极值
        if (test("TC08",
                new int[]{
                        Integer.MIN_VALUE,
                        0,
                        Integer.MAX_VALUE
                },
                1,
                new int[]{
                        Integer.MAX_VALUE,
                        Integer.MIN_VALUE,
                        0
                })) {
            passed++;
        }

        // TC09：长度和移动次数存在公因数
        if (test("TC09",
                new int[]{1, 2, 3, 4, 5, 6},
                4,
                new int[]{3, 4, 5, 6, 1, 2})) {
            passed++;
        }

        // TC10：最大移动次数
        if (test("TC10",
                new int[]{1, 2},
                100000,
                new int[]{1, 2})) {
            passed++;
        }

        // 汇总测试结果
        System.out.println("--------------------");
        System.out.printf("Total: %d/10 PASS%n", passed);
    }
}
