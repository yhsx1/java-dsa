package com.learning.algorithm.complexity;

public class ComplexityCases {
    // 顺序查找比较次数
    public static long searchComparisons(int[] nums, int target) {
        long count = 0;

        for (int num : nums) {
            count++;

            if (num == target) {
                return count;
            }
        }

        return count;
    }

    // 倍增扩容成本模拟
    public static long doublingAppendOperations(int n) {
        int size = 0;
        int capacity = 1;
        long count = 0;

        for (int i = 0; i < n; i++) {
            if (size == capacity) {
                count += size;
                capacity *= 2;
            }

            count++;
            size++;
        }

        return count;
    }

    // 固定增量扩容成本模拟
    public static long fixedAppendOperations(int n) {
        int size = 0;
        int capacity = 1;
        long count = 0;

        for (int i = 0; i < n; i++) {
            if (size == capacity) {
                count += size;
                capacity++;
            }

            count++;
            size++;
        }

        return count;
    }

    public static void main(String[] args) {
        // 顺序查找测试
        int[] nums = {18, 7, 23, 5, 12, 30, 9, 16};
        int[] targets = {18, 5, 16, 100};

        for (int target : targets) {
            long count = searchComparisons(nums, target);

            System.out.printf("target=%d, comparisons=%d%n", target, count);
        }

        int[] empty = {};
        int[] duplicates = {10, 20, 20, 40};
        System.out.printf("empty comparisons=%d%n", searchComparisons(empty, 10));
        System.out.printf("duplicate comparisons=%d%n", searchComparisons(duplicates, 20));

        // 扩容成本测试
        int[] testSizes = {0, 1, 2, 3, 5, 8, 16, 100, 1000};

        for (int testSize : testSizes) {
            long doubling = doublingAppendOperations(testSize);
            long fixed = fixedAppendOperations(testSize);
            double doublingAvg = 0f;
            double fixedAvg = 0f;

            if (testSize != 0) {
                doublingAvg = (double) doubling / testSize;
                fixedAvg = (double) fixed / testSize;
            }

            System.out.printf("n=%d, doubling=%d, fixed=%d, doublingAvg=%.3f, fixedAvg=%.3f%n", testSize, doubling, fixed, doublingAvg, fixedAvg);
        }
    }
}