
class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> list = new ArrayList<>();

        int m = land.length;
        int n = land[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    int r = i;
                    int c = j;

                    // Find bottom-right row
                    while (r < m && land[r][j] == 1) {
                        r++;
                    }

                    // Find bottom-right column
                    while (c < n && land[i][c] == 1) {
                        c++;
                    }

                    // Store coordinates
                    list.add(new int[]{i, j, r - 1, c - 1});

                    // Mark this farmland as visited
                    for (int x = i; x < r; x++) {
                        for (int y = j; y < c; y++) {
                            land[x][y] = 0;
                        }
                    }
                }
            }
        }

        return list.toArray(new int[list.size()][]);
    }
}
