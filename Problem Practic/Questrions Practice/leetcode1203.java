
class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Step 2: Create graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Step 3: Build graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {

                    // Same group: item dependency
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;

                } else {

                    // Different groups: group dependency
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Topological sort groups
        List<Integer> sortedGroups =
            topoSort(groupGraph, groupIndegree, m);

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        // Step 5: Topological sort items
        List<Integer> sortedItems =
            topoSort(itemGraph, itemIndegree, n);

        if (sortedItems.size() != n) {
            return new int[0];
        }

        // Step 6: Group items together
        List<List<Integer>> groupedItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupedItems.add(new ArrayList<>());
        }

        for (int item : sortedItems) {
            groupedItems.get(group[item]).add(item);
        }

        // Step 7: Build final answer
        int[] ans = new int[n];
        int index = 0;

        for (int g : sortedGroups) {

            for (int item : groupedItems.get(g)) {
                ans[index++] = item;
            }
        }

        return ans;
    }

    // Kahn's Algorithm
    private List<Integer> topoSort(
        List<List<Integer>> graph,
        int[] indegree,
        int size
    ) {

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!q.isEmpty()) {

            int node = q.poll();
            result.add(node);

            for (int neighbor : graph.get(node)) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    q.offer(neighbor);
                }
            }
        }

        return result;
    }
}
