package com.learning.javacore.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListDemo {
    // 筛选达到阈值的告警次数
    public static ArrayList<Integer> collectAtLeast(int[] counts, int threshold) {
        ArrayList<Integer> result = new ArrayList<>();

        for (int count : counts) {
            if (count >= threshold) {
                result.add(count);
            }
        }

        return result;
    }

    // 按值删除第一条告警记录
    public static boolean removeFirstByValue(ArrayList<Integer> counts, int target) {
        if (!counts.isEmpty()) {
            return counts.remove(Integer.valueOf(target));
        }

        return false;
    }

    // 替换第一个匹配的设备名称
    public static boolean replaceFirst(ArrayList<String> devices, String oldName, String newName) {
        if (devices.contains(oldName)) {
            int index = devices.indexOf(oldName);
            devices.set(index, newName);

            return true;
        }

        return false;
    }

    public static void main(String[] args) {

        // ==================== 数据筛选测试 ====================

        // TC01：普通筛选、边界值及重复元素
        int[] counts1 = {3, 8, 1, 9, 8};

        System.out.printf(
                "TC01: result=%s, original=%s%n",
                collectAtLeast(counts1, 8),
                Arrays.toString(counts1)
        );

        // TC02：零值及全部元素满足条件
        int[] counts2 = {0, 3, 0, 5};

        System.out.printf(
                "TC02: result=%s, original=%s%n",
                collectAtLeast(counts2, 0),
                Arrays.toString(counts2)
        );

        // TC03：空数组
        int[] counts3 = {};

        System.out.printf(
                "TC03: result=%s, original=%s%n",
                collectAtLeast(counts3, 5),
                Arrays.toString(counts3)
        );

        // TC04：没有满足条件的元素
        int[] counts4 = {1, 2, 3};

        System.out.printf(
                "TC04: result=%s, original=%s%n",
                collectAtLeast(counts4, 10),
                Arrays.toString(counts4)
        );


        // ==================== 按值删除测试 ====================

        // TC05：按值删除第一次匹配的重复元素
        ArrayList<Integer> counts5 =
                new ArrayList<>(List.of(1, 9, 1, 7));

        System.out.printf(
                "TC05: success=%b, data=%s%n",
                removeFirstByValue(counts5, 1),
                counts5
        );

        // TC06：目标值不存在，但目标值恰好是合法下标
        ArrayList<Integer> counts6 =
                new ArrayList<>(List.of(10, 20, 30));

        System.out.printf(
                "TC06: success=%b, data=%s%n",
                removeFirstByValue(counts6, 2),
                counts6
        );

        // TC07：空集合删除
        ArrayList<Integer> counts7 = new ArrayList<>();

        System.out.printf(
                "TC07: success=%b, data=%s%n",
                removeFirstByValue(counts7, 1),
                counts7
        );


        // ==================== 设备名称替换测试 ====================

        // TC08：替换第一个内容匹配的重复字符串
        ArrayList<String> devices8 =
                new ArrayList<>(List.of("A", "B", "B"));

        String oldName8 = new String("B");

        System.out.printf(
                "TC08: success=%b, data=%s%n",
                replaceFirst(devices8, oldName8, "X"),
                devices8
        );

        // TC09：设备名称不存在
        ArrayList<String> devices9 =
                new ArrayList<>(List.of("A", "B", "C"));

        System.out.printf(
                "TC09: success=%b, data=%s%n",
                replaceFirst(devices9, "D", "X"),
                devices9
        );

        // TC10：空集合替换
        ArrayList<String> devices10 = new ArrayList<>();

        System.out.printf(
                "TC10: success=%b, data=%s%n",
                replaceFirst(devices10, "A", "X"),
                devices10
        );
    }
}
