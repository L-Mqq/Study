package org.mycode.BFS;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class ReplaceSurroundOBFS {

    private final static int[][] direction = {{0,1},{0,-1},{1,0},{-1,0}};

    public char[][] replaceSurroundOBFS(char[][] grid){
        if (grid == null || grid.length == 0){
            return null;
        }

        int m = grid.length;
        int n = grid[0].length;
        boolean[][] isVisited = new boolean[m][n];
        Queue<int[]> queue = new LinkedList<>();

        for (int i = 0;i < m;i++){
            for (int j = 0;j < n;j++){
                if (i == 0 || i == m -1 || j == 0 || j == n -1){
                    if (grid[i][j] == 'O' && !isVisited[i][j]){
                        queue.offer(new int[]{i,j});
                        isVisited[i][j] = true;

                        while (!queue.isEmpty()){

                            int[] pos = queue.poll();
                            for (int[] direction:direction){
                                //判断出队元素的周围
                                int x = pos[0] + direction[0];
                                int y = pos[1] + direction[1];
                                if (x < 0 || x >= m || y < 0 || y >= n ||isVisited[x][y] || grid[x][y] == 'X'){
                                    continue;
                                }

                                queue.offer(new int[]{x,y});
                                isVisited[x][y] = true;
                            }

                        }
                    }
                }
            }
        }

        for (int i = 0;i < m;i++){
            for (int j = 0;j < n;j++){
                if (grid[i][j] == 'O' && !isVisited[i][j]){
                    grid[i][j] = 'X';
                }
            }
        }




        return grid;

    }

    public static void main(String[] args) {
        System.out.println("BFS");

        ReplaceSurroundOBFS solution = new ReplaceSurroundOBFS();

        // 测试1：题目示例
        char[][] board1 = {
                {'X', 'X', 'X', 'X'},
                {'X', 'O', 'O', 'X'},
                {'X', 'X', 'O', 'X'},
                {'X', 'O', 'X', 'X'}
        };

        // 测试2：内部 O 全部被包围
        char[][] board2 = {
                {'X', 'X', 'X', 'X'},
                {'X', 'O', 'O', 'X'},
                {'X', 'X', 'X', 'X'}
        };

        // 测试3：全部是 O
        char[][] board3 = {
                {'O', 'O', 'O'},
                {'O', 'O', 'O'},
                {'O', 'O', 'O'}
        };

        // 测试4：内部 O 与边界 O 连通
        char[][] board4 = {
                {'X', 'O', 'X', 'X'},
                {'X', 'O', 'O', 'X'},
                {'X', 'X', 'O', 'X'},
                {'X', 'X', 'X', 'X'}
        };

        // 测试5：只有一个 O
        char[][] board5 = {
                {'O'}
        };

        solution.replaceSurroundOBFS(board1);
        solution.replaceSurroundOBFS(board2);
        solution.replaceSurroundOBFS(board3);
        solution.replaceSurroundOBFS(board4);
        solution.replaceSurroundOBFS(board5);

        System.out.println("测试1：" + Arrays.deepToString(board1));
        System.out.println("预期：[[X, X, X, X], [X, X, X, X], [X, X, X, X], [X, O, X, X]]");

        System.out.println("测试2：" + Arrays.deepToString(board2));
        System.out.println("预期：[[X, X, X, X], [X, X, X, X], [X, X, X, X]]");

        System.out.println("测试3：" + Arrays.deepToString(board3));
        System.out.println("预期：[[O, O, O], [O, O, O], [O, O, O]]");

        System.out.println("测试4：" + Arrays.deepToString(board4));
        System.out.println("预期：[[X, O, X, X], [X, O, O, X], [X, X, O, X], [X, X, X, X]]");

        System.out.println("测试5：" + Arrays.deepToString(board5));
        System.out.println("预期：[[O]]");
    }
}
