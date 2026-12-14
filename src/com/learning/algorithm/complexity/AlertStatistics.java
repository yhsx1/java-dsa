package com.learning.algorithm.complexity;

import java.util.Arrays;

public class AlertStatistics {
    // 直接区间查询
    public static long rangeSumDirect(int[] alerts, int left, int right) {
        long sum = 0;

        for (int i = left; i <= right; i++) {
            sum += alerts[i];
        }

        return sum;
    }

    // 构建累积告警数组
    public static long[] buildPrefixSums(int[] alerts) {
        long[] prefixSums = new long[alerts.length + 1];

        for (int i = 1; i < prefixSums.length; i++) {
            prefixSums[i] = prefixSums[i - 1] + alerts[i - 1];
        }

        return prefixSums;
    }

    // 快速区间查询
    public static long rangeSumFast(long[] prefix, int left, int right) {
        return prefix[right + 1] - prefix[left];
    }

    // 连续区间查询
    public static boolean hasTargetRange(int[] alerts, long target) {
        for (int start = 0; start < alerts.length; start++) {
            long sum = 0;

            for (int end = start; end < alerts.length; end++) {
                sum += alerts[end];

                if (sum == target) {
                    return true;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {
        int[] alerts = {3, 1, 4, 2, 5, 2};
        System.out.printf("alerts=%s%n", Arrays.toString(alerts));

        // 构建累积数组
        long[] prefixSums = buildPrefixSums(alerts);
        System.out.printf("prefix=%s%n", Arrays.toString(prefixSums));

        // 批量区间查询
        int[][] queries = {
                {0, 2},
                {1, 4},
                {2, 5},
                {3, 3},
                {0, 5},
                {5, 5}
        };

        for (int[] query : queries) {
            int left = query[0];
            int right = query[1];

            long rangeSumDirect = rangeSumDirect(alerts, left, right);
            long rangeSumFast = rangeSumFast(prefixSums, left, right);
            System.out.printf("left=%d, right=%d, direct=%d, fast=%d%n", left, right, rangeSumDirect, rangeSumFast);
        }

        // 边界与整数溢出测试
        int[] empty = {};
        int[] single = {7};
        int[] large = {Integer.MAX_VALUE, Integer.MAX_VALUE, 1};

        long[] prefixSumsEmpty = buildPrefixSums(empty);
        System.out.printf("empty prefix=%s%n", Arrays.toString(prefixSumsEmpty));

        long[] prefixSumsSingle = buildPrefixSums(single);
        long rangeSumDirectSingle = rangeSumDirect(single, 0, 0);
        long rangeSumFastSingle = rangeSumFast(prefixSumsSingle, 0, 0);
        System.out.printf("single prefix=%s%n", Arrays.toString(prefixSumsSingle));
        System.out.printf("single: direct=%d, fast=%d%n", rangeSumDirectSingle, rangeSumFastSingle);

        long[] prefixSumsLarge = buildPrefixSums(large);
        long rangeSumDirectLarge = rangeSumDirect(large, 0, 2);
        long rangeSumFastLarge = rangeSumFast(prefixSumsLarge, 0, 2);
        System.out.printf("large prefix=%s%n", Arrays.toString(prefixSumsLarge));
        System.out.printf("large: direct=%d, fast=%d%n", rangeSumDirectLarge, rangeSumFastLarge);

        // 连续区间检查
        int[] rangeAlerts = {2, 1, 4, 3};
        long[] targets = {2, 7, 10, 11, 0};

        for (long target : targets) {
            boolean exists = hasTargetRange(rangeAlerts, target);
            System.out.printf("target=%d, exists=%b%n", target, exists);
        }

        int[] zero = {0, 0};
        boolean zeroExists = hasTargetRange(zero, 0);
        boolean emptyExists = hasTargetRange(empty, 0);
        boolean singleExists = hasTargetRange(single, 7);
        boolean largeExists = hasTargetRange(large, 4294967295L);
        System.out.printf("zero array: target=0, exists=%b%n", zeroExists);
        System.out.printf("empty array: target=0, exists=%b%n", emptyExists);
        System.out.printf("single array: target=7, exists=%b%n", singleExists);
        System.out.printf("large array: target=4294967295, exists=%b%n", largeExists);

        System.out.printf("final alerts=%s%n", Arrays.toString(alerts));
    }
}