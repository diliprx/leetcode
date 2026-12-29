class Solution {
    public int[][] floodFill(int[][] a, int sr, int sc, int co) {
        int og=a[sr][sc];
        if(og!=co){
            dfs(a,sr,sc,co,og);
        }
        return a;
    }
    public void dfs(int a[][],int sr, int sc, int co,int og){
        if(sr>=a.length || sc>=a[0].length || sc<0 || sr<0 || a[sr][sc]!=og){
            return;
        }
        a[sr][sc]=co;
        dfs(a,sr+1,sc,co,og);
        dfs(a,sr-1,sc,co,og);
        dfs(a,sr,sc+1,co,og);
        dfs(a,sr,sc-1,co,og);
    }
}