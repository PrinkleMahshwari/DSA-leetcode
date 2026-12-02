
/**
 * @param {string} s
 * @param {number[][]} pairs
 * @return {string}
 */
var smallestStringWithSwaps = function(s, pairs) {
    const n = s.length;
    const parent = Array.from({ length: n }, (_, i) => i);
    const size = new Int32Array(n).fill(1);

    const find = (x) => {
        if (parent[x] !== x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    };

    const union = (x, y) => {
        let rootX = find(x);
        let rootY = find(y);
        if (rootX === rootY) return;

        if (size[rootX] < size[rootY]) {
            const temp = rootX;
            rootX = rootY;
            rootY = temp;
        }
        parent[rootY] = rootX;
        size[rootX] += size[rootY];
    };

    for (const [a, b] of pairs) {
        union(a, b);
    }

    // Group characters by connected component
    const groups = new Map();
    for (let i = 0; i < n; i++) {
        const root = find(i);
        if (!groups.has(root)) groups.set(root, []);
        groups.get(root).push(s[i]);
    }

    // Sort in reverse order so .pop() retrieves the smallest character in O(1)
    for (const chars of groups.values()) {
        chars.sort((a, b) => (a > b ? -1 : a < b ? 1 : 0));
    }

    const result = new Array(n);
    for (let i = 0; i < n; i++) {
        const root = find(i);
        result[i] = groups.get(root).pop();
    }

    return result.join('');
};
