class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Stack<Integer>> map = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {
            map.computeIfAbsent(p[0], k -> new Stack<>()).push(p[1]);
            degree.put(p[0], degree.getOrDefault(p[0], 0) + 1);
            degree.put(p[1], degree.getOrDefault(p[1], 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        List<int[]> ans = new ArrayList<>();
        Stack<Integer> st = new Stack<>();
        st.push(start);

        while (!st.isEmpty()) {
            int node = st.peek();

            if (map.containsKey(node) && !map.get(node).isEmpty()) {
                st.push(map.get(node).pop());
            } else {
                ans.add(new int[]{st.pop(), -1});
            }
        }

        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = ans.get(ans.size() - 1 - i)[0];
            result[i][1] = ans.get(ans.size() - 2 - i)[0];
        }

        return result;
    }
}