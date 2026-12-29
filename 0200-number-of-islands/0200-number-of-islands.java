import java.util.*;
class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length; 
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                if (grid[i][j] == '0') visited[i][j] = true;

        Deque<Integer> q = new ArrayDeque<>();
        int count = 0;
        for (int a = 0; a < n; a++) {
            for (int b = 0; b < m; b++) {
                if (visited[a][b]) continue;
                visited[a][b] = true;
                q.offerLast(a * m + b);
                while (!q.isEmpty()) {
                    int cur = q.pollFirst();
                    int i = cur / m;
                    int j = cur % m;
                    if (i != n-1 && !visited[i+1][j]) {
                        visited[i+1][j] = true;
                        q.offerLast((i+1) * m + j);
                    }
                    if (i != 0 && !visited[i-1][j]) {
                        visited[i-1][j] = true;
                        q.offerLast((i-1) * m + j);
                    }
                    if (j != m-1 && !visited[i][j+1]) {
                        visited[i][j+1] = true;
                        q.offerLast(i * m + (j+1));
                    }
                    if (j != 0 && !visited[i][j-1]) {
                        visited[i][j-1] = true;
                        q.offerLast(i * m + (j-1));
                    }
                }
                count++;
            }
        }
        return count;
    }
}