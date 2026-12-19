package org.mycode.BFS;

import java.util.LinkedList;
import java.util.Queue;

public class NumIslands {

    private final static int[][] direction = {{0,1},{0,-1},{1,0},{-1,0}};

    public int numIslandsBFS(char[][] grid){
        if (grid == null || grid.length == 0){
            return 0;
        }

        int m = grid.length;
        int n = grid[0].length;
        boolean[][] isVisited = new boolean[m][n];
        Queue<int[]> queue = new LinkedList<>();
        int count = 0;

        for (int i = 0;i < m;i++){
            for (int j = 0;j < n;j++){
                if (grid[i][j] == '1' && !isVisited[i][j]){
                    queue.offer(new int[]{i,j});
                    isVisited[i][j] = true;
                    count++;

                    while (!queue.isEmpty()){
                        int[] pos = queue.poll();
                        for (int[] direction:direction){
                            //判断出队元素的周围
                            int x = pos[0] + direction[0];
                            int y = pos[1] + direction[1];
                            if (x < 0 || x >= m || y < 0 || y >= n ||isVisited[x][y] || grid[x][y] == '0'){
                                continue;
                            }

                            queue.offer(new int[]{x,y});
                            isVisited[x][y] = true;
                        }
                    }
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        System.out.println("test");

        NumIslands solution = new NumIslands();

        // 测试1：一个岛屿
        char[][] grid1 = {
                {'1', '1', '0'},
                {'1', '1', '0'},
                {'1', '0', '0'}
        };

        // 测试2：三个岛屿
        char[][] grid2 = {
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}
        };

        // 测试3：全部是水
        char[][] grid3 = {
                {'0', '0'},
                {'0', '0'}
        };

        // 测试4：全部是陆地
        char[][] grid4 = {
                {'1', '1'},
                {'1', '1'}
        };

        // 测试5：对角线相连
        char[][] grid5 = {
                {'1', '0'},
                {'0', '1'}
        };

        // 测试6：单个陆地
        char[][] grid6 = {
                {'1'}
        };

        System.out.println("测试1：" + solution.numIslandsBFS(grid1) + "，预期：1");
        System.out.println("测试2：" + solution.numIslandsBFS(grid2) + "，预期：3");
        System.out.println("测试3：" + solution.numIslandsBFS(grid3) + "，预期：0");
        System.out.println("测试4：" + solution.numIslandsBFS(grid4) + "，预期：1");
        System.out.println("测试5：" + solution.numIslandsBFS(grid5) + "，预期：2");
        System.out.println("测试6：" + solution.numIslandsBFS(grid6) + "，预期：1");
    }



}
