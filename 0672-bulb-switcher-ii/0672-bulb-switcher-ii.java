import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {
        Set<Integer> set = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {

            int bits = Integer.bitCount(mask);

            if (bits % 2 != presses % 2 || bits > presses)
                continue;

            int state = 0;

            for (int i = 0; i < Math.min(n, 6); i++) {
                int bulb = 1;

                if ((mask & 1) != 0) bulb ^= 1;
                if ((mask & 2) != 0 && (i + 1) % 2 == 0) bulb ^= 1;
                if ((mask & 4) != 0 && (i + 1) % 2 == 1) bulb ^= 1;
                if ((mask & 8) != 0 && i % 3 == 0) bulb ^= 1;

                if (bulb == 1)
                    state |= (1 << i);
            }

            set.add(state);
        }

        return set.size();
    }
}
