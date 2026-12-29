class Solution {
    class Cell {
        int x;
        int y;
        boolean fresh;
        Cell(int x, int y, boolean fresh) {
            this.x = x;
            this.y = y;
            this.fresh = fresh;
        }
    }
    
    public int orangesRotting(int[][] grid) {
        int n = grid[0].length;
        int m = grid.length;
        Cell [][] cells = new Cell [m][n];
        Queue<Cell> q = new ArrayDeque<>();
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 2) {
                    cells[i][j] = new Cell(i,j,false);
                    q.offer(cells[i][j]);
                } else if(grid[i][j] == 1) {
                    cells[i][j] = new Cell(i,j,true);
                } else {
                    cells[i][j] = new Cell(i,j,false);
                }
            }
        }
        int time = 0;
        while(q.peek() != null) {
            int size = q.size();
            for(int a = 0; a < size; a++) {
                Cell cur = q.peek();
                int i = cur.x;
                int j = cur.y;
                q.poll();
                if(i != 0 && cells[i-1][j].fresh) {
                    q.offer(cells[i-1][j]);
                    cells[i-1][j].fresh = false;
                } 
                if(j != 0 && cells[i][j-1].fresh) {
                    q.offer(cells[i][j-1]);
                    cells[i][j-1].fresh = false;
                }
                if(j != n-1 && cells[i][j+1].fresh) {
                    q.offer(cells[i][j+1]);
                    cells[i][j+1].fresh = false;
                }
                if(i != m-1 && cells[i+1][j].fresh) {
                    q.offer(cells[i+1][j]);
                    cells[i+1][j].fresh = false;
                }
                
            }
            if(q.peek() != null) {
                time++;
            }
        }
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(cells[i][j].fresh) return -1;       
            }
        }
        return time;
    }
}