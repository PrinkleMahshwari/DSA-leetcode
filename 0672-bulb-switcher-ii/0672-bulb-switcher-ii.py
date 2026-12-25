class Solution:
    def flipLights(self, n: int, presses: int) -> int:
        n = min(n, 3)
        states = set()

        for mask in range(16):
            count = mask.bit_count()
            if count > presses or (presses - count) % 2 != 0: continue

            state = 0
            for i in range(n):
                on = True
                if (mask & 1) != 0: on = not on
                if (mask & 2) != 0 and (i + 1) % 2 == 0: on = not on
                if (mask & 4) != 0 and (i + 1) % 2 == 1: on = not on
                if (mask & 8) != 0 and (i + 1) % 3 == 1: on = not on
                if on: state |= (1 << i)

            states.add(state)

        return len(states)
