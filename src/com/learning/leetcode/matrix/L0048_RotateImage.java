package com.learning.leetcode.matrix;

import java.util.Arrays;

public class L0048_RotateImage {
    public void rotate(int[][] matrix) {
        // 获取矩阵行数和列数
        int rows = matrix.length;
        int cols = matrix[0].length;

        // 创建临时变量
        int temp;

        // 矩阵旋转（顺时针 90 度） = 矩阵转置（沿主对角线） + 矩阵左右反转
        // 矩阵转置（沿主对角线）
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < row; col++) {
                temp = matrix[row][col];
                matrix[row][col] = matrix[col][row];
                matrix[col][row] = temp;
            }
        }

        // 矩阵左右反转
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols / 2; col++) {
                temp = matrix[row][col];
                matrix[row][col] = matrix[row][cols - 1 - col];
                matrix[row][cols - 1 - col] = temp;
            }
        }
    }

    private static int test(
            String testId,
            int[][] matrix,
            int[][] expected) {

        L0048_RotateImage solution = new L0048_RotateImage();

        try {
            solution.rotate(matrix);

            boolean passed = Arrays.deepEquals(matrix, expected);

            System.out.printf(
                    "%s: %s, actual=%s, expected=%s%n",
                    testId,
                    passed ? "PASS" : "FAIL",
                    Arrays.deepToString(matrix),
                    Arrays.deepToString(expected)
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
                new int[][]{
                        {7, 4, 1},
                        {8, 5, 2},
                        {9, 6, 3}
                }
        );

        // TC02：官方示例二
        passed += test(
                "TC02",
                new int[][]{
                        {5, 1, 9, 11},
                        {2, 4, 8, 10},
                        {13, 3, 6, 7},
                        {15, 14, 12, 16}
                },
                new int[][]{
                        {15, 13, 2, 5},
                        {14, 3, 4, 1},
                        {12, 6, 8, 9},
                        {16, 7, 10, 11}
                }
        );

        // TC03：单元素矩阵
        passed += test(
                "TC03",
                new int[][]{
                        {7}
                },
                new int[][]{
                        {7}
                }
        );

        // TC04：2×2 矩阵
        passed += test(
                "TC04",
                new int[][]{
                        {1, 2},
                        {3, 4}
                },
                new int[][]{
                        {3, 1},
                        {4, 2}
                }
        );

        // TC05：零、负数及重复元素
        passed += test(
                "TC05",
                new int[][]{
                        {0, -1, 0},
                        {2, 2, -3},
                        {-1, 0, 2}
                },
                new int[][]{
                        {-1, 2, 0},
                        {0, 2, -1},
                        {2, -3, 0}
                }
        );

        // TC06：5×5 多层矩阵
        passed += test(
                "TC06",
                new int[][]{
                        {1, 2, 3, 4, 5},
                        {6, 7, 8, 9, 10},
                        {11, 12, 13, 14, 15},
                        {16, 17, 18, 19, 20},
                        {21, 22, 23, 24, 25}
                },
                new int[][]{
                        {21, 16, 11, 6, 1},
                        {22, 17, 12, 7, 2},
                        {23, 18, 13, 8, 3},
                        {24, 19, 14, 9, 4},
                        {25, 20, 15, 10, 5}
                }
        );

        System.out.println("--------------------");
        System.out.printf("Total: %d/6 PASS%n", passed);
    }
}
