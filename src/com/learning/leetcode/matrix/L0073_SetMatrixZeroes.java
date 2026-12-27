package com.learning.leetcode.matrix;

import java.util.Arrays;

public class L0073_SetMatrixZeroes {
    public void setZeroes(int[][] matrix) {
        // 获取矩阵行数和列数
        int rows = matrix.length;
        int cols = matrix[0].length;

        // 行列修改标记
        boolean[] rowFlags = new boolean[rows];
        boolean[] colFlags = new boolean[cols];

        // 判断哪些行列需要修改
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c <cols; c++) {
                if (matrix[r][c] == 0) {
                    rowFlags[r] = true;
                    colFlags[c] = true;
                }
            }
        }

        // 矩阵修改
        for (int r = 0; r < rows; r++) {
            if (rowFlags[r]) {
                for (int c = 0; c < cols; c++) {
                    matrix[r][c] = 0;
                }
            }
        }

        for (int c = 0; c < cols; c++) {
            if (colFlags[c]) {
                for (int r = 0; r < rows; r++) {
                    matrix[r][c] = 0;
                }
            }
        }
    }

    private static int test(String testId, int[][] matrix, int[][] expected) {
        L0073_SetMatrixZeroes solution = new L0073_SetMatrixZeroes();

        try {
            solution.setZeroes(matrix);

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
                        {1, 1, 1},
                        {1, 0, 1},
                        {1, 1, 1}
                },
                new int[][]{
                        {1, 0, 1},
                        {0, 0, 0},
                        {1, 0, 1}
                }
        );

        // TC02：官方示例二
        passed += test(
                "TC02",
                new int[][]{
                        {0, 1, 2, 0},
                        {3, 4, 5, 2},
                        {1, 3, 1, 5}
                },
                new int[][]{
                        {0, 0, 0, 0},
                        {0, 4, 5, 0},
                        {0, 3, 1, 0}
                }
        );

        // TC03：不包含零
        passed += test(
                "TC03",
                new int[][]{
                        {1, 2, 3},
                        {4, 5, 6}
                },
                new int[][]{
                        {1, 2, 3},
                        {4, 5, 6}
                }
        );

        // TC04：全部为零
        passed += test(
                "TC04",
                new int[][]{
                        {0, 0},
                        {0, 0}
                },
                new int[][]{
                        {0, 0},
                        {0, 0}
                }
        );

        // TC05：第一行包含零
        passed += test(
                "TC05",
                new int[][]{
                        {1, 0, 3},
                        {4, 5, 6}
                },
                new int[][]{
                        {0, 0, 0},
                        {4, 0, 6}
                }
        );

        // TC06：第一列包含零
        passed += test(
                "TC06",
                new int[][]{
                        {1, 2},
                        {0, 4},
                        {5, 6}
                },
                new int[][]{
                        {0, 2},
                        {0, 0},
                        {0, 6}
                }
        );

        // TC07：单行矩阵
        passed += test(
                "TC07",
                new int[][]{
                        {1, 0, 3}
                },
                new int[][]{
                        {0, 0, 0}
                }
        );

        // TC08：单列矩阵
        passed += test(
                "TC08",
                new int[][]{
                        {1},
                        {0},
                        {3}
                },
                new int[][]{
                        {0},
                        {0},
                        {0}
                }
        );

        // TC09：单元素矩阵
        passed += test(
                "TC09",
                new int[][]{
                        {7}
                },
                new int[][]{
                        {7}
                }
        );

        // TC10：整数极值
        passed += test(
                "TC10",
                new int[][]{
                        {Integer.MIN_VALUE, 0},
                        {Integer.MAX_VALUE, -1}
                },
                new int[][]{
                        {0, 0},
                        {Integer.MAX_VALUE, 0}
                }
        );

        // 汇总测试结果
        System.out.println("--------------------");
        System.out.printf("Total: %d/10 PASS%n", passed);
    }
}
