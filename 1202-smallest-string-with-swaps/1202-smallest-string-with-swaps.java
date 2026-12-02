class Solution {
    private int[] parent, size;

    private int find (int x) {
        if (parent[x] != x) parent[x] = find (parent[x]);

        return parent[x]; 
    }

    private void union (int x, int y) {
        int rootX = find (x), rootY = find (y);

        if (rootX == rootY) return;

        // union by size
        if (size[rootX] < size[rootY]) {
            int temp = rootX; 
            rootX = rootY; 
            rootY = temp;
        }

        parent[rootY] = rootX;
        size[rootX] += size[rootY];

    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length ();

        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i; size[i] = 1;
        }    

        // connect indices that can be swapped
        for (List<Integer> pair : pairs) {
            int a = pair.get (0), b = pair.get (1);
            union (a, b);
        }

        // store characters in a min-heap for each component
        HashMap<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find (i);
            map.putIfAbsent (root, new PriorityQueue<>());
            map.get (root).offer (s.charAt(i));
        }

        // build the lexicographically smallest string
        StringBuilder result = new StringBuilder ();
        for (int i = 0; i < n; i++) {
            int root = find (i);
            char smallest = map.get (root).poll ();
            result.append (smallest);
        }

        return result.toString ();
    }
}