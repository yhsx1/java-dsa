package com.learning.datastructure.array;

import java.util.Arrays;

public class ArrayOperations {
    // 按值查找
    public static int indexOf(int[] data, int size, int target) {
        for (int i = 0; i < size; i++) {
            if (data[i] == target) {
                return i;
            }
        }

        return -1;
    }

    // 按下标修改
    public static boolean setAt(int[] data, int size, int index, int value) {
        if (index >= 0 && index < size) {
            data[index] = value;
            return true;
        }

        return false;
    }

    // 插入元素
    public static int insert(int[] data, int size, int index, int value) {
        if (index >= 0 && index <= size && size < data.length) {
            for (int i = size; i > index; i--) {
                data[i] = data[i - 1];
            }

            data[index] = value;

            return size + 1;
        }

        return size;
    }

    // 删除元素
    public static int removeAt(int[] data, int size, int index) {
        if (index >= 0 && index < size) {
            for (int i = index; i < size - 1; i++) {
                data[i] = data[i + 1];
            }

            data[size - 1] = 0;

            return size - 1;
        }

        return size;
    }

    public static void main(String[] args) {
        // 按值查找测试
        int[] array1 = {10, 20, 20, 0};
        int[] array2 = {10, 20, 0, 0};
        int[] array3 = {0, 0, 0, 0};

        System.out.printf("TC01: index=%d%n", indexOf(array1, 3, 20));
        System.out.printf("TC02: index=%d%n", indexOf(array2, 2, 0));
        System.out.printf("TC03: index=%d%n", indexOf(array3, 0, 0));

        // 按下标修改测试
        int[] array4 = {10, 20, 30, 0};
        int[] array5 = {10, 20, 0, 0};

        System.out.printf("TC04: success=%b, data=%s%n", setAt(array4, 3, 1, 0), Arrays.toString(array4));
        System.out.printf("TC05: success=%b, data=%s%n", setAt(array5, 2, 2, 99), Arrays.toString(array5));

        // 插入测试
        int[] array6 = {10, 20, 30, 0};
        int[] array7 = {0, 0, 0, 0};
        int[] array8 = {10, 20, 0, 0};
        int[] array9 = {10, 20, 30, 40};
        int[] array10 = {10, 20, 0, 0};
        int[] array11 = {10, 20, 0, 0};

        System.out.printf("TC06: size=%d, data=%s%n", insert(array6, 3, 1, 99), Arrays.toString(array6));
        System.out.printf("TC07: size=%d, data=%s%n", insert(array7, 0, 0, 7), Arrays.toString(array7));
        System.out.printf("TC08: size=%d, data=%s%n", insert(array8, 2, 2, 0), Arrays.toString(array8));
        System.out.printf("TC09: size=%d, data=%s%n", insert(array9, 4, 2, 99), Arrays.toString(array9));
        System.out.printf("TC10: size=%d, data=%s%n", insert(array10, 2, -1, 99), Arrays.toString(array10));
        System.out.printf("TC11: size=%d, data=%s%n", insert(array11, 2, 3, 99), Arrays.toString(array11));

        // 删除测试
        int[] array12 = {10, 20, 30, 40};
        int[] array13 = {10, 20, 30, 0};
        int[] array14 = {10, 0, 0, 0};
        int[] array15 = {0, 0, 0, 0};

        System.out.printf("TC12: size=%d, data=%s%n", removeAt(array12, 4, 1), Arrays.toString(array12));
        System.out.printf("TC13: size=%d, data=%s%n", removeAt(array13, 3, 2), Arrays.toString(array13));
        System.out.printf("TC14: size=%d, data=%s%n", removeAt(array14, 1, 0), Arrays.toString(array14));
        System.out.printf("TC15: size=%d, data=%s%n", removeAt(array15, 0, 0), Arrays.toString(array15));
    }
}
