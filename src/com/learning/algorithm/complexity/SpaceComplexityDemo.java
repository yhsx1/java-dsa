package com.learning.algorithm.complexity;
import java.util.Arrays;

public class SpaceComplexityDemo {
    // 原地反转数组
    public static void reverseInPlace(int[] nums) {
        int pre = 0;
        int post = nums.length - 1;

        while (pre < post) {
            int temp = nums[pre];
            nums[pre] = nums[post];
            nums[post] = temp;
            pre++;
            post--;
        }
    }

    // 创建反转后的新数组
    public static int[] reverseWithCopy(int[] nums) {
        int[] reversed = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            reversed[i] = nums[nums.length - i - 1];
        }

        return reversed;
    }

    // 迭代统计十进制数字位数
    public static int countDigitsIterative(int n) {
        int count = 1;

        while (n >= 10) {
            n /= 10;
            count++;
        }

        return count;
    }

    // 递归统计十进制数字位数
    public static int countDigitsRecursive(int n) {
        if (n < 10) {
            return 1;
        }

        return 1 + countDigitsRecursive(n / 10);
    }

    public static void main(String[] args) {
        // 数组反转测试
        int[] empty = {};
        int[] single = {7};
        int[] odd = {1, 2, 3, 4, 5};
        int[] even = {1, 2, 3, 4};
        int[] repeated = {2, -1, 2, 0};

        int[] reversedEmpty = reverseWithCopy(empty);
        System.out.printf("empty: original=%s, copy=%s, sameReference=%b%n", Arrays.toString(empty), Arrays.toString(reversedEmpty), empty == reversedEmpty);
        reverseInPlace(empty);
        System.out.printf("empty: inPlace=%s%n", Arrays.toString(empty));

        int[] reversedSingle = reverseWithCopy(single);
        System.out.printf("single: original=%s, copy=%s, sameReference=%b%n", Arrays.toString(single), Arrays.toString(reversedSingle), single == reversedSingle);
        reverseInPlace(single);
        System.out.printf("single: inPlace=%s%n", Arrays.toString(single));

        int[] reversedOdd = reverseWithCopy(odd);
        System.out.printf("odd: original=%s, copy=%s, sameReference=%b%n", Arrays.toString(odd), Arrays.toString(reversedOdd), odd == reversedOdd);
        reverseInPlace(odd);
        System.out.printf("odd: inPlace=%s%n", Arrays.toString(odd));

        int[] reversedEven = reverseWithCopy(even);
        System.out.printf("even: original=%s, copy=%s, sameReference=%b%n", Arrays.toString(even), Arrays.toString(reversedEven), even == reversedEven);
        reverseInPlace(even);
        System.out.printf("even: inPlace=%s%n", Arrays.toString(even));

        int[] reversedRepeated = reverseWithCopy(repeated);
        System.out.printf("repeated: original=%s, copy=%s, sameReference=%b%n", Arrays.toString(repeated), Arrays.toString(reversedRepeated), repeated == reversedRepeated);
        reverseInPlace(repeated);
        System.out.printf("repeated: inPlace=%s%n", Arrays.toString(repeated));

        // 数字位数测试
        int[] testNumbers = {0, 7, 10, 99, 100, 1234, 1000000, Integer.MAX_VALUE};
        for (int testNumber : testNumbers) {
            int countDigitsIterative = countDigitsIterative(testNumber);
            int countDigitsRecursive = countDigitsRecursive(testNumber);
            System.out.printf("n=%d, iterative=%d, recursive=%d%n", testNumber, countDigitsIterative, countDigitsRecursive);
        }
    }
}
