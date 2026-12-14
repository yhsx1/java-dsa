package com.learning.algorithm.complexity;

public class ComplexityAnalysis {
    // 顺序循环计数
    public static long sequentialOperations(int n) {
        long count = 0;

        for (int i = 0; i < n; i++) {
            count++;
        }

        for (int j = 0; j < 2 * n; j++) {
            count++;
        }

        return count;
    }

    // 递减三角形循环计数
    public static long triangularOperations(int n) {
        long count = 0;

        for (int i = n; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                count++;
            }
        }

        return count;
    }

    // 对数循环计数
    public static long logarithmicOperations(int n) {
        long count = 0;

        int i = n;
        while (i > 1) {
            count++;
            i /= 2;
        }

        return count;
    }

    // 线性对数循环计数
    public static long linearLogOperations(int n) {
        long count = 0;

        for (int i = 0; i < n; i++) {
            int j = 1;
            while (j < n) {
                count++;
                j *= 2;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] testSizes = {0, 1, 2, 5, 10, 16, 100, 1000};

        for (int testSize : testSizes) {
            long sequential = sequentialOperations(testSize);
            long triangular = triangularOperations(testSize);
            long logarithmic = logarithmicOperations(testSize);
            long linearLog = linearLogOperations(testSize);

            System.out.printf("n=%d, sequential=%d, triangular=%d, logarithmic=%d, linearLog=%d%n", testSize, sequential, triangular, logarithmic, linearLog);
        }
    }
}
