var flipLights = function(n, presses) {
    n = Math.min(n, 3);
    const states = new Set();

    for (let mask = 0; mask < 16; mask++) {
        let count = 0;
        for (let b = mask; b > 0; b &= b - 1) count++;

        if (count > presses || (presses - count) % 2 !== 0) continue;

        let state = 0;
        for (let i = 0; i < n; i++) {
            let on = true;
            if ((mask & 1) !== 0) on = !on;
            if ((mask & 2) !== 0 && (i + 1) % 2 === 0) on = !on;
            if ((mask & 4) !== 0 && (i + 1) % 2 === 1) on = !on;
            if ((mask & 8) !== 0 && (i + 1) % 3 === 1) on = !on;
            if (on) state |= (1 << i);
        }

        states.add(state);
    }

    return states.size;
};
