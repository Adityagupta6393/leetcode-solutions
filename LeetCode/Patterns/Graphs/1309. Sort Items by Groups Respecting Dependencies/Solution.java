class Solution {
    public ArrayList<Integer> topoSort(int V, List<List<Integer>> edges) {
        int[] indegree = new int[V];

        for (int i = 0; i < V; i++) {
            for (int neighbor : edges.get(i)) {
                indegree[neighbor]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < V; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        while (!q.isEmpty()) {

            int node = q.poll();

            ans.add(node);

            for (int neighbor : edges.get(node)) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    q.add(neighbor);
                }
            }
        }

        return ans;
    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {
                if (group[prev] == group[i]) {
                    itemGraph.get(prev).add(i);
                } else {
                    groupGraph.get(group[prev]).add(group[i]);
                }
            }
        }

        List<Integer> itemOrder = topoSort(n, itemGraph);
        List<Integer> groupOrder = topoSort(m, groupGraph);

        if (itemOrder.size() != n || groupOrder.size() != m) {
            return new int[0];
        }

        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            groupItems.get(group[item]).add(item);
        }

        List<Integer> ans = new ArrayList<>();

        for (int g : groupOrder) {
            ans.addAll(groupItems.get(g));
        }

        int[] res = new int[n];

        for (int i = 0; i < n; i++) {
            res[i] = ans.get(i);
        }

        return res;
    }
}