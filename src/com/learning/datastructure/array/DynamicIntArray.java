package com.learning.datastructure.array;

import java.util.Arrays;

public class DynamicIntArray {
    // 成员变量
    private int[] data;
    private int size;

    // 构造方法
    public DynamicIntArray(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("IllegalArgumentException");
        } else {
            this.data = new int[initialCapacity];
            this.size = 0;
        }
    }

    // 获取有效元素数量
    public int size() {
        return this.size;
    }

    // 获取当前容量
    public int capacity() {
        return this.data.length;
    }

    // 判断是否为空
    public boolean isEmpty() {
        return this.size == 0;
    }

    // 按下标访问
    public int get(int index) {
        if (index < 0 || index >= this.size) {
            throw new IndexOutOfBoundsException("IndexOutOfBoundsException");
        }

        return this.data[index];
    }

    // 按下标修改
    public void set(int index, int value) {
        if (index < 0 || index >= this.size) {
            throw new IndexOutOfBoundsException("IndexOutOfBoundsException");
        }

        this.data[index] = value;
    }

    // 按值查找
    public int indexOf(int target) {
        for (int i = 0; i < this.size; i++) {
            if (this.data[i] ==  target) {
                return i;
            }
        }

        return -1;
    }

    // 尾部追加
    public void add(int value) {
        if (this.size == this.data.length) {
            this.grow();
        }

        this.data[this.size] = value;
        this.size++;
    }

    // 指定位置插入
    public void insert(int index, int value) {
        if (index < 0 || index > this.size) {
            throw new IndexOutOfBoundsException("IndexOutOfBoundsException");
        }

        if (this.size == this.data.length) {
            this.grow();
        }

        for (int i = this.size; i > index; i--) {
            this.data[i] = this.data[i - 1];
        }

        this.data[index] = value;
        this.size++;
    }

    // 删除元素
    public int removeAt(int index) {
        int value = this.get(index);

        for (int i = index; i < this.size - 1; i++) {
            this.data[i] = this.data[i + 1];
        }

        this.data[this.size - 1] = 0;

        this.size--;

        return value;
    }

    // 倍增扩容
    private void grow() {
        if (this.data.length == 0) {
            this.data = new int[1];
        } else {
            int[] newData = new int[this.data.length * 2];

            for (int i = 0; i < this.size; i++) {
                newData[i] = this.data[i];
            }

            this.data = newData;
        }
    }

    // 测试辅助函数
    private static String formatElements(DynamicIntArray array) {
        int[] elements = new int[array.size()];

        for (int i = 0; i < array.size(); i++) {
            elements[i] = array.get(i);
        }

        return Arrays.toString(elements);
    }

    public static void main(String[] args) {
        // ==================== 构造与基础状态测试 ====================

        // TC01：正数初始容量
        DynamicIntArray array1 = new DynamicIntArray(4);

        System.out.printf(
                "TC01: size=%d, capacity=%d, empty=%b%n",
                array1.size(), array1.capacity(), array1.isEmpty()
        );

        // TC02：零初始容量
        DynamicIntArray array2 = new DynamicIntArray(0);

        System.out.printf(
                "TC02: size=%d, capacity=%d, empty=%b%n",
                array2.size(), array2.capacity(), array2.isEmpty()
        );

        // TC03：负数初始容量
        try {
            new DynamicIntArray(-1);

            System.out.println("TC03: FAIL - no exception");
        } catch (IllegalArgumentException e) {
            System.out.println("TC03: IllegalArgumentException");
        }

        // ==================== 追加与扩容测试 ====================

        // TC04：容量充足时追加
        DynamicIntArray array4 = new DynamicIntArray(4);

        array4.add(10);
        array4.add(20);
        array4.add(30);

        System.out.printf(
                "TC04: data=%s, size=%d, capacity=%d, empty=%b%n",
                formatElements(array4),
                array4.size(),
                array4.capacity(),
                array4.isEmpty()
        );

        // TC05：容量不足时自动扩容
        DynamicIntArray array5 = new DynamicIntArray(2);

        array5.add(10);
        array5.add(20);
        array5.add(30);

        System.out.printf(
                "TC05: data=%s, size=%d, capacity=%d%n",
                formatElements(array5),
                array5.size(),
                array5.capacity()
        );

        // TC06：零容量自动扩容
        DynamicIntArray array6 = new DynamicIntArray(0);

        array6.add(7);

        System.out.printf(
                "TC06: data=%s, size=%d, capacity=%d%n",
                formatElements(array6),
                array6.size(),
                array6.capacity()
        );

        // TC07：连续多次扩容
        DynamicIntArray array7 = new DynamicIntArray(1);

        for (int i = 1; i <= 9; i++) {
            array7.add(i);
        }

        System.out.printf(
                "TC07: data=%s, size=%d, capacity=%d%n",
                formatElements(array7),
                array7.size(),
                array7.capacity()
        );

        // ==================== 查询与修改测试 ====================

        // TC08：合法下标访问
        DynamicIntArray array8 = new DynamicIntArray(4);

        array8.add(10);
        array8.add(20);
        array8.add(30);

        System.out.printf(
                "TC08: value=%d%n",
                array8.get(1)
        );

        // TC09：非法下标访问
        DynamicIntArray array9 = new DynamicIntArray(4);

        array9.add(10);
        array9.add(20);

        try {
            array9.get(2);

            System.out.println("TC09: FAIL - no exception");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("TC09: IndexOutOfBoundsException");
        }

        // TC10：合法修改为 0
        DynamicIntArray array10 = new DynamicIntArray(4);

        array10.add(10);
        array10.add(20);
        array10.add(30);

        array10.set(1, 0);

        System.out.printf(
                "TC10: data=%s, size=%d, capacity=%d%n",
                formatElements(array10),
                array10.size(),
                array10.capacity()
        );

        // TC11：非法下标修改
        DynamicIntArray array11 = new DynamicIntArray(4);

        array11.add(10);
        array11.add(20);

        try {
            array11.set(-1, 99);

            System.out.println("TC11: FAIL - no exception");
        } catch (IndexOutOfBoundsException e) {
            System.out.printf(
                    "TC11: IndexOutOfBoundsException, data=%s, size=%d, capacity=%d%n",
                    formatElements(array11),
                    array11.size(),
                    array11.capacity()
            );
        }

        // TC12：重复元素、有效零元素及不存在的元素
        DynamicIntArray array12 = new DynamicIntArray(6);

        array12.add(10);
        array12.add(20);
        array12.add(20);
        array12.add(0);

        System.out.printf(
                "TC12: index20=%d, index0=%d, index99=%d%n",
                array12.indexOf(20),
                array12.indexOf(0),
                array12.indexOf(99)
        );

        // ==================== 插入测试 ====================

        // TC13：容量充足时中间插入
        DynamicIntArray array13 = new DynamicIntArray(4);

        array13.add(10);
        array13.add(20);
        array13.add(30);

        array13.insert(1, 99);

        System.out.printf(
                "TC13: data=%s, size=%d, capacity=%d%n",
                formatElements(array13),
                array13.size(),
                array13.capacity()
        );

        // TC14：满容量时扩容并插入
        DynamicIntArray array14 = new DynamicIntArray(3);

        array14.add(10);
        array14.add(20);
        array14.add(30);

        array14.insert(1, 99);

        System.out.printf(
                "TC14: data=%s, size=%d, capacity=%d%n",
                formatElements(array14),
                array14.size(),
                array14.capacity()
        );

        // TC15：头部插入
        DynamicIntArray array15 = new DynamicIntArray(4);

        array15.add(10);
        array15.add(20);

        array15.insert(0, 5);

        System.out.printf(
                "TC15: data=%s, size=%d, capacity=%d%n",
                formatElements(array15),
                array15.size(),
                array15.capacity()
        );

        // TC16：满容量情况下的非法插入
        DynamicIntArray array16 = new DynamicIntArray(2);

        array16.add(10);
        array16.add(20);

        try {
            array16.insert(3, 99);

            System.out.println("TC16: FAIL - no exception");
        } catch (IndexOutOfBoundsException e) {
            System.out.printf(
                    "TC16: IndexOutOfBoundsException, data=%s, size=%d, capacity=%d%n",
                    formatElements(array16),
                    array16.size(),
                    array16.capacity()
            );
        }

        // ==================== 删除测试 ====================

        // TC17：中间删除
        DynamicIntArray array17 = new DynamicIntArray(4);

        array17.add(10);
        array17.add(20);
        array17.add(30);
        array17.add(40);

        System.out.printf(
                "TC17: removed=%d, data=%s, size=%d, capacity=%d%n",
                array17.removeAt(1),
                formatElements(array17),
                array17.size(),
                array17.capacity()
        );

        // TC18：删除唯一有效元素
        DynamicIntArray array18 = new DynamicIntArray(2);

        array18.add(7);

        System.out.printf(
                "TC18: removed=%d, data=%s, size=%d, capacity=%d, empty=%b%n",
                array18.removeAt(0),
                formatElements(array18),
                array18.size(),
                array18.capacity(),
                array18.isEmpty()
        );

        // TC19：空动态数组删除
        DynamicIntArray array19 = new DynamicIntArray(4);

        try {
            array19.removeAt(0);

            System.out.println("TC19: FAIL - no exception");
        } catch (IndexOutOfBoundsException e) {
            System.out.printf(
                    "TC19: IndexOutOfBoundsException, data=%s, size=%d, capacity=%d%n",
                    formatElements(array19),
                    array19.size(),
                    array19.capacity()
            );
        }

        // ==================== 综合操作测试 ====================

        // TC20：连续执行追加、扩容、插入、删除和修改
        DynamicIntArray array20 = new DynamicIntArray(2);

        array20.add(10);
        array20.add(20);
        array20.add(30);

        array20.insert(1, 99);

        int removed = array20.removeAt(2);

        array20.set(0, 5);

        array20.add(40);
        array20.add(50);

        System.out.printf(
                "TC20: removed=%d, data=%s, size=%d, capacity=%d, get2=%d, index99=%d, empty=%b%n",
                removed,
                formatElements(array20),
                array20.size(),
                array20.capacity(),
                array20.get(2),
                array20.indexOf(99),
                array20.isEmpty()
        );
    }
}
