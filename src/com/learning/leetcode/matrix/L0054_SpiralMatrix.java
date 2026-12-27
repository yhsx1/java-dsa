package com.learning.leetcode.matrix;

import java.util.ArrayList;
import java.util.List;

public class L0054_SpiralMatrix {
    public List<Integer> spiralOrder(int[][] matrix) {
        // 矩阵行数和列数
        int rows = matrix.length;
        int cols = matrix[0].length;

        // 存储螺旋读取结果
        List<Integer> result = new ArrayList<>();

        // 每轮行列起始索引位置
        int startRow = 0;
        int endRow = rows - 1;
        int startCol = 0;
        int endCol = cols - 1;

        // 螺旋读取矩阵元素
        while (startRow <= endRow && startCol <= endCol) {
            // 读取剩余矩阵第一行
            for (int c = startCol; c <= endCol; c++) {
                result.add(matrix[startRow][c]);
            }
            startRow++;

            // 读取剩余矩阵最后一列
            for (int r = startRow; r <= endRow; r++) {
                result.add(matrix[r][endCol]);
            }
            endCol--;

            // 读取剩余矩阵最后一行
            if (startRow <= endRow) {
                for (int c = endCol; c >= startCol; c--) {
                    result.add(matrix[endRow][c]);
                }
                endRow--;
            }

            // 读取剩余矩阵第一列
            if (startCol <= endCol){
                for (int r = endRow; r >= startRow; r--) {
                    result.add(matrix[r][startCol]);
                }
                startCol++;
            }
        }

        // 返回结果
        return result;
    }

    private static int test(String testId, int[][] matrix, List<Integer> expected) {
        L0054_SpiralMatrix solution = new L0054_SpiralMatrix();

        try {
            List<Integer> actual = solution.spiralOrder(matrix);

            boolean passed = expected.equals(actual);

            System.out.printf(
                    "%s: %s, actual=%s, expected=%s%n",
                    testId,
                    passed ? "PASS" : "FAIL",
                    actual,
                    expected
            );

            return passed ? 1 : 0;

        } catch (Exception e) {
            System.out.printf(
                    "%s: FAIL, exception=%s%n",
                    testId,
                    e.getClass().getSimpleName()
            );

            return 0;
        }
    }

    public static void main(String[] args) {
        int passed = 0;

        // TC01：官方示例一
        passed += test(
                "TC01",
                new int[][]{
                        {1, 2, 3},
                        {4, 5, 6},
                        {7, 8, 9}
                },
                List.of(1, 2, 3, 6, 9, 8, 7, 4, 5)
        );

        // TC02：官方示例二
        passed += test(
                "TC02",
                new int[][]{
                        {1, 2, 3, 4},
                        {5, 6, 7, 8},
                        {9, 10, 11, 12}
                },
                List.of(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7)
        );

        // TC03：单行矩阵
        passed += test(
                "TC03",
                new int[][]{
                        {1, 2, 3, 4}
                },
                List.of(1, 2, 3, 4)
        );

        // TC04：单列矩阵
        passed += test(
                "TC04",
                new int[][]{
                        {1},
                        {2},
                        {3},
                        {4}
                },
                List.of(1, 2, 3, 4)
        );

        // TC05：单元素矩阵
        passed += test(
                "TC05",
                new int[][]{
                        {7}
                },
                List.of(7)
        );

        // TC06：2×2 矩阵
        passed += test(
                "TC06",
                new int[][]{
                        {1, 2},
                        {3, 4}
                },
                List.of(1, 2, 4, 3)
        );

        // TC07：行数大于列数
        passed += test(
                "TC07",
                new int[][]{
                        {1, 2},
                        {3, 4},
                        {5, 6},
                        {7, 8}
                },
                List.of(1, 2, 4, 6, 8, 7, 5, 3)
        );

        // TC08：重复值及负数
        passed += test(
                "TC08",
                new int[][]{
                        {0, -1, 0},
                        {2, 2, -3}
                },
                List.of(0, -1, 0, -3, 2, 2)
        );

        System.out.println("--------------------");
        System.out.printf("Total: %d/8 PASS%n", passed);
    }
}
