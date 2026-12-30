
class Solution {

    public boolean dfs(
        int node,
        int dest,
        ArrayList<ArrayList<Integer>> graph,
        boolean[] visited
    ) {
        if(node == dest) {
            return true;
        }

        visited[node] = true;

        for(int neighbour : graph.get(node)) {
            if(!visited[neighbour]) {
                if(dfs(neighbour, dest, graph, visited)) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean validPath(int n, int[][] edges,
                             int source, int destination) {

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for(int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        boolean[] visited = new boolean[n];

        return dfs(source, destination, graph, visited);
    }
}
