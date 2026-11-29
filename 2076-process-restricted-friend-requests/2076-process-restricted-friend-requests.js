/**
 * @param {number} n
 * @param {number[][]} restrictions
 * @param {number[][]} requests
 * @return {boolean[]}
 */
var friendRequests = function(n, restrictions, requests) {
    const parent = Array.from({ length: n }, (_, i) => i);

    const find = (x) => {
        if (parent[x] !== x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    };

    const union = (x, y) => {
        const rootX = find(x);
        const rootY = find(y);
        if (rootX !== rootY) {
            parent[rootY] = rootX;
        }
    };

    const result = new Array(requests.length).fill(false);

    for (let i = 0; i < requests.length; i++) {
        const [u, v] = requests[i];
        const rootU = find(u);
        const rootV = find(v);

        if (rootU === rootV) {
            result[i] = true;
            continue;
        }

        let valid = true;
        for (const [x, y] of restrictions) {
            const rootX = find(x);
            const rootY = find(y);

            if ((rootX === rootU && rootY === rootV) ||
                (rootX === rootV && rootY === rootU)) {
                valid = false;
                break;
            }
        }

        if (valid) {
            union(rootU, rootV);
            result[i] = true;
        }
    }

    return result;
};
