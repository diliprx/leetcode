class Solution {

    public int findCircleNum(int[][] a) {

        int c = 0;
        boolean[] visited = new boolean[a.length];

        for (int i = 0; i < a.length; i++) {

            if (!visited[i]) {
                c++;
                dfs(a, visited, i);
            }
        }

        return c;
    }

    public void dfs(int[][] a, boolean[] visited, int i) {

        visited[i] = true;

        for (int j = 0; j < a.length; j++) {

            if (a[i][j] == 1 && !visited[j]) {
                dfs(a, visited, j);
            }
        }
    }
}