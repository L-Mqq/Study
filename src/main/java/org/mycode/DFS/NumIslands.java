package org.mycode.DFS;

public class NumIslands {

    //时间复杂度 O(mn)
    //空间复杂度 O(mn)
    public int numIslands(char[][] grid){
        if (grid == null || grid.length == 0){
            return 0;
        }

        int m = grid.length;  //行
        int n = grid[0].length;  //列
        int count = 0;
        boolean[][] isVisited = new boolean[m][n];

        for (int i = 0;i < m;i++){
            for (int j = 0;j < n;j++){
               if (grid[i][j] == '1' && !isVisited[i][j]){
                //不能在主函数进行标记 不然无法继续进行扩散
                   dfs(i,j,m,n,grid,isVisited);
                   count++;
               }

            }
        }
        return count;
    }


    private final static int[][] direction = {{0,1},{0,-1},{1,0},{-1,0}};

    private void dfs(int i,int j,int m,int n,char[][] grid,boolean[][] isVisited){
        if (i < 0 || i >= m || j < 0 || j >= n || isVisited[i][j] || grid[i][j] == '0'){
            return;
        }

        isVisited[i][j] = true;

        for (int[] direction:direction){
            int k = i + direction[0];
            int l = j + direction[1];
            dfs(k,l,m,n,grid,isVisited);
        }
    }

    public static void main(String[] args) {
        System.out.println("numsIslands");

        NumIslands solution = new NumIslands();

        // 测试1：题目示例1
        char[][] grid1 = {
                {'1', '1', '0'},
                {'1', '1', '0'},
                {'1', '0', '1'}
        };

        // 测试2：题目示例2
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

        // 测试5：只有对角线相连
        char[][] grid5 = {
                {'1', '0'},
                {'0', '1'}
        };

        // 测试6：一行陆地
        char[][] grid6 = {
                {'1', '1', '0', '1', '1'}
        };

        // 执行测试
        System.out.println("测试1：" + solution.numIslands(grid1) + "，预期：2");
        System.out.println("测试2：" + solution.numIslands(grid2) + "，预期：3");
        System.out.println("测试3：" + solution.numIslands(grid3) + "，预期：0");
        System.out.println("测试4：" + solution.numIslands(grid4) + "，预期：1");
        System.out.println("测试5：" + solution.numIslands(grid5) + "，预期：2");
        System.out.println("测试6：" + solution.numIslands(grid6) + "，预期：2");
    }
}
