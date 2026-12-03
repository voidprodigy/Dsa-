
import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = m++;
        }

        List<List<Integer>> ig = new ArrayList<>();
        List<List<Integer>> gg = new ArrayList<>();

        for (int i = 0; i < n; i++) ig.add(new ArrayList<>());
        for (int i = 0; i < m; i++) gg.add(new ArrayList<>());

        int[] ii = new int[n], gi = new int[m];

        for (int i = 0; i < n; i++) {
            for (int p : beforeItems.get(i)) {
                ig.get(p).add(i);
                ii[i]++;

                if (group[p] != group[i]) {
                    gg.get(group[p]).add(group[i]);
                    gi[group[i]]++;
                }
            }
        }

        List<Integer> items = topo(ig, ii);
        List<Integer> groups = topo(gg, gi);

        if (items.size() != n || groups.size() != m) return new int[0];

        List<List<Integer>> list = new ArrayList<>();
        for (int i = 0; i < m; i++) list.add(new ArrayList<>());

        for (int x : items) list.get(group[x]).add(x);

        int[] ans = new int[n];
        int k = 0;

        for (int g : groups) {
            for (int x : list.get(g)) ans[k++] = x;
        }

        return ans;
    }

    private List<Integer> topo(List<List<Integer>> graph, int[] indegree) {
        Queue<Integer> q = new LinkedList<>();
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++)
            if (indegree[i] == 0) q.offer(i);

        while (!q.isEmpty()) {
            int x = q.poll();
            ans.add(x);

            for (int y : graph.get(x)) {
                if (--indegree[y] == 0) q.offer(y);
            }
        }

        return ans;
    }
}
