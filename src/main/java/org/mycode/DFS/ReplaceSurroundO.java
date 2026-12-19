package org.mycode.DFS;

import java.util.Arrays;

public class ReplaceSurroundO {


    //时间复杂度 O(mn)
    //空间复杂度 O(mn)
    public char[][] replaceSurroundO(char[][] grid){
        if(grid == null || grid.length == 0){
            return null;
        }

        int m = grid.length;
        int n = grid[0].length;
        boolean[][] isVisited = new boolean[m][n];

        //遍历外围 标记与外面相连的 O
        for (int i =0;i < m;i++){
            for (int j = 0;j < n;j++){
                if (i == 0 || i == m-1 || j == 0 || j == n-1 ){
                    if (grid[i][j] == 'O'){
                        dfs(i,j,m,n,grid,isVisited);
                    }
                }
            }
        }

        //对没有被标记的 0进行修改
        for (int i =0;i < m;i++){
            for (int j = 0;j < n;j++){
                if (grid[i][j] == 'O' && !isVisited[i][j]){
                    grid[i][j] = 'X';
                }
            }
        }

        return grid;
    }

    private final static int[][] direction = {{0,1},{0,-1},{1,0},{-1,0}};

    private void dfs(int i,int j,int m,int n,char[][] grid,boolean[][] isVisited){
        if (i < 0 || i >= m || j < 0 || j >= n || grid[i][j] == 'X' || isVisited[i][j]){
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
        System.out.println("replace surround O");

        ReplaceSurroundO solution = new ReplaceSurroundO();

        // 测试1：题目示例
        char[][] board1 = {
                {'X', 'X', 'X', 'X'},
                {'X', 'O', 'O', 'X'},
                {'X', 'X', 'O', 'X'},
                {'X', 'O', 'X', 'X'}
        };

        // 测试2：全部被包围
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

        // 测试4：只有边界 O
        char[][] board4 = {
                {'O', 'X', 'X'},
                {'X', 'X', 'X'},
                {'X', 'X', 'O'}
        };

        solution.replaceSurroundO(board1);
        solution.replaceSurroundO(board2);
        solution.replaceSurroundO(board3);
        solution.replaceSurroundO(board4);

        System.out.println("测试1：" + Arrays.deepToString(board1));
        System.out.println("预期：[[X, X, X, X], [X, X, X, X], [X, X, X, X], [X, O, X, X]]");

        System.out.println("测试2：" + Arrays.deepToString(board2));
        System.out.println("预期：[[X, X, X, X], [X, X, X, X], [X, X, X, X]]");

        System.out.println("测试3：" + Arrays.deepToString(board3));
        System.out.println("预期：[[O, O, O], [O, O, O], [O, O, O]]");

        System.out.println("测试4：" + Arrays.deepToString(board4));
        System.out.println("预期：[[O, X, X], [X, X, X], [X, X, O]]");
    }
}
