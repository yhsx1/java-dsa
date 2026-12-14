package com.learning.algorithm.complexity;

public class ComplexityDemo {
    // 常数复杂度
    public static long constantOperations(int n) {
        long count = 0;

        count++;

        return count;
    }

    // 线性复杂度
    public static long linearOperations(int n) {
        long count = 0;

        for (int i = 0; i < n; i++) {
            count++;
        }

        return count;
    }

    // 平方复杂度
    public static long quadraticOperations(int n) {
        long count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] testSizes = new int[] {0, 1, 10, 100, 1000};

        for (int testSize : testSizes) {
            long constant = constantOperations(testSize);
            long linear = linearOperations(testSize);
            long quadratic = quadraticOperations(testSize);

            System.out.printf("n=%d, constant=%d, linear=%d, quadratic=%d%n", testSize, constant, linear, quadratic);
        }
    }
}
