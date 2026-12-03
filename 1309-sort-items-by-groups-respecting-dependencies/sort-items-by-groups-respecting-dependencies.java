import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Assign unique group IDs to ungrouped items (-1)
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }

        // Initialize graphs and in-degree arrays
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupInDegree = new int[groupId];
        for (int i = 0; i < groupId; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // Build item and group dependency graphs
        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemInDegree[curr]++;

                if (group[prev] != group[curr]) {
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupInDegree[group[curr]]++;
                }
            }
        }

        // Topological sort on both items and groups
        List<Integer> sortedItems = topologicalSort(itemGraph, itemInDegree);
        List<Integer> sortedGroups = topologicalSort(groupGraph, groupInDegree);

        if (sortedItems.isEmpty() || sortedGroups.isEmpty()) {
            return new int[0];
        }

        // Map sorted items to their respective groups
        Map<Integer, List<Integer>> orderedGroups = new HashMap<>();
        for (int item : sortedItems) {
            orderedGroups.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        // Assemble the final result following the sorted group order
        int[] result = new int[n];
        int idx = 0;
        for (int grp : sortedGroups) {
            List<Integer> items = orderedGroups.getOrDefault(grp, Collections.emptyList());
            for (int item : items) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topologicalSort(List<List<Integer>> graph, int[] inDegree) {
        List<Integer> visited = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < inDegree.length; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            visited.add(curr);

            for (int next : graph.get(curr)) {
                inDegree[next]--;
                if (inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return visited.size() == graph.size() ? visited : new ArrayList<>();
    }
}
