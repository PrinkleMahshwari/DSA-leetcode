var minDeletion = function(s, k) {
    const freq = new Int32Array(26);
    for (let i = 0; i < s.length; i++) freq[s.charCodeAt(i) - 97]++;

    let distinct = 0;
    for (const count of freq) if (count > 0) distinct++;
    if (distinct <= k) return 0;

    const counts = new Int32Array(distinct);
    let idx = 0;
    for (const count of freq) if (count > 0) counts[idx++] = count;

    counts.sort();

    let deletions = 0;
    const remove = distinct - k;
    for (let i = 0; i < remove; i++) deletions += counts[i];

    return deletions;
};
