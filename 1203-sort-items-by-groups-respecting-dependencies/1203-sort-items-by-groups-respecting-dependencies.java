
import java.util.*;

class Solution {

    private int[] topologicalSort(
            List<Integer>[] graph,
            int[] indegree,
            int total
    ) {
        Queue<Integer> queue = new ArrayDeque<>();
        int[] order = new int[total];
        int index = 0;

        for (int i = 0; i < total; i++) {
            if (indegree[i] == 0)
                queue.offer(i);
        }

        while (!queue.isEmpty()) {
            int current = queue.poll();
            order[index++] = current;

            for (int next : graph[current]) {
                indegree[next]--;

                if (indegree[next] == 0)
                    queue.offer(next);
            }
        }

        if (index != total)
            return new int[0];

        return order;
    }

    public int[] sortItems(
            int n,
            int m,
            int[] group,
            List<List<Integer>> beforeItems
    ) {

        // Step 1: Assign unique groups to ungrouped items
        int groupCount = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1)
                group[i] = groupCount++;
        }

        // Step 2: Create item and group graphs
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[groupCount];

        for (int i = 0; i < n; i++)
            itemGraph[i] = new ArrayList<>();

        for (int i = 0; i < groupCount; i++)
            groupGraph[i] = new ArrayList<>();

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groupCount];

        for (int i = 0; i < n; i++) {

            for (int before : beforeItems.get(i)) {

                // Item dependency: before -> i
                itemGraph[before].add(i);
                itemIndegree[i]++;

                // Group dependency, only if groups differ
                int beforeGroup = group[before];
                int currentGroup = group[i];

                if (beforeGroup != currentGroup) {
                    groupGraph[beforeGroup].add(currentGroup);
                    groupIndegree[currentGroup]++;
                }
            }
        }

        // Step 3: Topologically sort groups
        int[] groupOrder = topologicalSort(
                groupGraph,
                groupIndegree,
                groupCount
        );

        if (groupOrder.length == 0)
            return new int[0];

        // Step 4: Topologically sort all items
        int[] itemOrder = topologicalSort(
                itemGraph,
                itemIndegree,
                n
        );

        if (itemOrder.length == 0)
            return new int[0];

        // Step 5: Collect items according to their groups
        List<Integer>[] itemsInGroup = new ArrayList[groupCount];

        for (int i = 0; i < groupCount; i++)
            itemsInGroup[i] = new ArrayList<>();

        for (int item : itemOrder)
            itemsInGroup[group[item]].add(item);

        // Step 6: Build the final answer using group order
        int[] result = new int[n];
        int index = 0;

        for (int currentGroup : groupOrder) {
            for (int item : itemsInGroup[currentGroup])
                result[index++] = item;
        }

        return result;
    }
}
