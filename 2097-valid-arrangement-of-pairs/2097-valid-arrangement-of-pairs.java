class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;

        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        // build graph and calculate degree difference
        for (int[] pair : pairs) {
            int u = pair[0], v = pair[1];

            graph.computeIfAbsent (u, k -> new ArrayDeque<>()).addLast (v);
            degree.put (u, degree.getOrDefault (u, 0) + 1);
            degree.put (v, degree.getOrDefault (v, 0) - 1);
        }

        // find Eulerian path starting vertex
        int start = pairs[0][0];
        for (int vertex : degree.keySet ()) {
            if (degree.get (vertex) == 1) {
                start = vertex;
                break;
            }
        }

        // Hierhozler's Algorithm
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();
        stack.addLast (start);

        while (!stack.isEmpty ()) {
            int current = stack.peekLast ();
            Deque<Integer> neighbors = graph.get (current);

            if (neighbors != null && !neighbors.isEmpty ()) {
                int next = neighbors.removeLast ();
                stack.addLast (next);
            } else {
                // safe removal after checking stack is non-empty
                int vertext = stack.removeLast ();
                path.add (vertext);
            }
        }

        // reverse the Eulerian's  path
        Collections.reverse (path);

        // every edge produces one or more vertex than edges
        if (path.size () != n + 1) return new int[0][0];

        // Convert vertices into directed edges
        int[][] result = new int[n][2];
        for (int i = 0; i < n; i++) {
            result[i][0] = path.get (i);
            result[i][1] = path.get (i + 1);
        }

        return result;
    }
}