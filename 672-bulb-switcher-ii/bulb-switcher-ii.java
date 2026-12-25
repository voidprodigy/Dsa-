
class Solution {
    public int flipLights(int n, int presses) {
        Set<Integer> set = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            if (count > presses || (presses - count) % 2 != 0)
                continue;

            int state = 0;

            for (int i = 0; i < Math.min(n, 6); i++) {
                boolean on = true;

                if ((mask & 1) != 0) on = !on;
                if ((mask & 2) != 0 && (i + 1) % 2 == 0) on = !on;
                if ((mask & 4) != 0 && (i + 1) % 2 == 1) on = !on;
                if ((mask & 8) != 0 && (i + 1) % 3 == 1) on = !on;

                if (on) state |= (1 << i);
            }

            set.add(state);
        }

        return set.size();
    }
}
